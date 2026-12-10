package com.ghost.browser;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.IBinder;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/* Runs downloads in the background with a live progress notification, resume and retry. */
public final class DownloadService extends Service {
    static final String A_ADD = "com.ghost.browser.DL_ADD";
    static final String A_CANCEL = "com.ghost.browser.DL_CANCEL";
    private static final int FG_ID = 4000;
    private static final ExecutorService POOL = Executors.newFixedThreadPool(3);
    private static final ConcurrentHashMap<Integer, Job> JOBS = new ConcurrentHashMap<>();
    private static final AtomicInteger NEXT = new AtomicInteger(5000);
    private NotificationManager nm;

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public void onCreate() {
        super.onCreate();
        this.nm = (NotificationManager) getSystemService("notification");
        Dl.channels(this);
    }

    private Notification summary() {
        int n = Math.max(1, JOBS.size());
        return new Notification.Builder(this, Dl.CH_PROGRESS)
                .setSmallIcon(R.drawable.ic_stat_ghost)
                .setContentTitle("Vaelo downloads")
                .setContentText(n + (n == 1 ? " file downloading" : " files downloading"))
                .setContentIntent(Dl.openApp(this))
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .build();
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent == null) {
            stopSelf();
            return START_NOT_STICKY;
        }
        String action = intent.getAction();
        if (A_CANCEL.equals(action)) {
            Job j = JOBS.get(intent.getIntExtra("id", -1));
            if (j != null) {
                j.cancel = true;
            }
            if (JOBS.isEmpty()) {
                stopSelf();
            }
            return START_NOT_STICKY;
        }
        if (A_ADD.equals(action)) {
            Job j = new Job(NEXT.incrementAndGet(), intent);
            JOBS.put(j.id, j);
            if (Build.VERSION.SDK_INT >= 29) {
                startForeground(FG_ID, summary(), ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC);
            } else {
                startForeground(FG_ID, summary());
            }
            POOL.execute(j);
        }
        return START_NOT_STICKY;
    }

    private void jobEnded(Job j) {
        JOBS.remove(j.id);
        if (JOBS.isEmpty()) {
            stopForeground(true);
            stopSelf();
        } else {
            this.nm.notify(FG_ID, summary());
        }
    }

    private static final class Cancelled extends IOException {
        Cancelled() {
            super("Cancelled");
        }
    }

    private final class Job implements Runnable {
        final int id;
        final String url;
        final String ua;
        final String ref;
        final String cd0;
        final String mime0;
        final String hint;
        volatile boolean cancel;

        Job(int id, Intent i) {
            this.id = id;
            this.url = i.getStringExtra("url");
            this.ua = i.getStringExtra("ua");
            this.ref = i.getStringExtra("ref");
            this.cd0 = i.getStringExtra("cd");
            this.mime0 = i.getStringExtra("mime");
            this.hint = i.getStringExtra("hint");
        }

        private Intent retryIntent() {
            Intent r = new Intent(DownloadService.this, DownloadService.class);
            r.setAction(A_ADD);
            r.putExtra("url", this.url);
            r.putExtra("ua", this.ua);
            r.putExtra("ref", this.ref);
            r.putExtra("cd", this.cd0);
            r.putExtra("mime", this.mime0);
            r.putExtra("hint", this.hint);
            return r;
        }

        private void progress(String title, long got, long total, long speed) {
            try {
                Intent c = new Intent(DownloadService.this, DownloadService.class);
                c.setAction(A_CANCEL);
                c.putExtra("id", this.id);
                PendingIntent cancelPi = PendingIntent.getService(DownloadService.this, this.id, c, PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
                Notification.Builder b = new Notification.Builder(DownloadService.this, Dl.CH_PROGRESS)
                        .setSmallIcon(R.drawable.ic_stat_ghost)
                        .setContentTitle(title)
                        .setContentIntent(Dl.openApp(DownloadService.this))
                        .setOngoing(true)
                        .setOnlyAlertOnce(true)
                        .setCategory(Notification.CATEGORY_PROGRESS)
                        .addAction(new Notification.Action.Builder(android.graphics.drawable.Icon.createWithResource(DownloadService.this, R.drawable.ic_stat_ghost), "Cancel", cancelPi).build());
                if (total > 0) {
                    int pct = (int) Math.min(100, (got * 100) / total);
                    b.setProgress(100, pct, false);
                    String t = pct + "% | " + Dl.size(got) + " of " + Dl.size(total);
                    b.setContentText(t);
                    String sub = speed > 0 ? Dl.size(speed) + "/s" : "";
                    if (speed > 0) {
                        sub += " | " + Dl.eta((total - got) / speed);
                    }
                    b.setSubText(sub);
                } else {
                    b.setProgress(0, 0, true);
                    b.setContentText(Dl.size(got) + (speed > 0 ? " | " + Dl.size(speed) + "/s" : ""));
                }
                DownloadService.this.nm.notify(this.id, b.build());
            } catch (Throwable t) {
                // notification is optional
            }
        }

        @Override
        public void run() {
            String shownName = Dl.cleanName(this.hint != null && !this.hint.isEmpty() ? this.hint : (Dl.urlName(this.url) == null ? "download" : Dl.urlName(this.url)));
            File tmp = new File(getCacheDir(), "dl-" + this.id + ".part");
            tmp.delete();
            try {
                long got = 0;
                long total = -1;
                String mime = this.mime0;
                String cd = this.cd0;
                boolean ranges = false;
                int attempt = 0;
                long lastTick = 0;
                long lastBytes = 0;
                long speed = 0;
                progress(shownName, 0, -1, 0);
                while (true) {
                    try {
                        HttpURLConnection c = Dl.open(this.url, this.ua, this.ref, got, 25000);
                        int code = c.getResponseCode();
                        if (got > 0 && code != 206) {
                            got = 0;
                            tmp.delete();
                        }
                        if (code >= 400) {
                            c.disconnect();
                            throw new IOException(code == 403 ? "The site refused the download (403)" : code == 404 ? "File not found (404)" : "Server error " + code);
                        }
                        String ct = c.getContentType();
                        if (ct != null && !ct.isEmpty()) {
                            mime = ct;
                        }
                        String hcd = c.getHeaderField("Content-Disposition");
                        if (hcd != null && !hcd.isEmpty()) {
                            cd = hcd;
                        }
                        String nm0 = Dl.cdName(cd);
                        if (nm0 != null && !nm0.isEmpty()) {
                            shownName = Dl.cleanName(nm0);
                        }
                        if (code == 206) {
                            String cr = c.getHeaderField("Content-Range");
                            if (cr != null && cr.contains("/")) {
                                try {
                                    total = Long.parseLong(cr.substring(cr.indexOf('/') + 1).trim());
                                } catch (Exception e) {
                                    total = -1;
                                }
                            }
                        } else {
                            total = c.getContentLengthLong();
                        }
                        ranges = code == 206 || "bytes".equalsIgnoreCase(c.getHeaderField("Accept-Ranges"));
                        try (InputStream in = c.getInputStream(); FileOutputStream out = new FileOutputStream(tmp, got > 0)) {
                            byte[] buf = new byte[65536];
                            int n;
                            while ((n = in.read(buf)) > 0) {
                                if (this.cancel) {
                                    throw new Cancelled();
                                }
                                out.write(buf, 0, n);
                                got += n;
                                long now = System.currentTimeMillis();
                                if (now - lastTick >= 600) {
                                    if (lastTick > 0) {
                                        long inst = ((got - lastBytes) * 1000) / Math.max(1, now - lastTick);
                                        speed = speed == 0 ? inst : (speed * 6 + inst * 4) / 10;
                                    }
                                    lastTick = now;
                                    lastBytes = got;
                                    progress(shownName, got, total, speed);
                                }
                            }
                        }
                        c.disconnect();
                        if (total > 0 && got < total) {
                            throw new IOException("Connection closed early");
                        }
                        break;
                    } catch (Cancelled e) {
                        throw e;
                    } catch (IOException e) {
                        attempt++;
                        if (attempt > 4 || (got > 0 && !ranges)) {
                            throw e;
                        }
                        try {
                            Thread.sleep(1500L * attempt);
                        } catch (InterruptedException ie) {
                            throw new Cancelled();
                        }
                    }
                }
                Dl.Saved s = Dl.finish(DownloadService.this, tmp, this.url, cd, mime, this.hint);
                DownloadService.this.nm.cancel(this.id);
                Dl.notifyDone(DownloadService.this, this.id, s);
            } catch (Cancelled e) {
                tmp.delete();
                DownloadService.this.nm.cancel(this.id);
            } catch (Throwable e) {
                tmp.delete();
                String why = e.getMessage() == null ? "Network error" : e.getMessage();
                DownloadService.this.nm.cancel(this.id);
                Dl.notifyFail(DownloadService.this, this.id, shownName, why, retryIntent());
            } finally {
                jobEnded(this);
            }
        }
    }
}
