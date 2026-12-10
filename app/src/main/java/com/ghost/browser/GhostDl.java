package com.ghost.browser;

import android.util.Base64;
import android.webkit.JavascriptInterface;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* Receives blob: downloads from the page in small pieces and saves them. */
public final class GhostDl {
    private final MainActivity act;
    private final ConcurrentHashMap<String, Boolean> pending = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, FileOutputStream> sinks = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, String[]> meta = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, File> files = new ConcurrentHashMap<>();

    public GhostDl(MainActivity act) {
        this.act = act;
    }

    public final String expect() {
        String id = UUID.randomUUID().toString();
        this.pending.put(id, true);
        return id;
    }

    @JavascriptInterface
    public final void begin(String id, String name, String mime, String total) {
        if (this.pending.get(id) == null) {
            return;
        }
        try {
            File f = new File(this.act.getCacheDir(), "blob-" + id + ".part");
            this.files.put(id, f);
            this.sinks.put(id, new FileOutputStream(f));
            this.meta.put(id, new String[]{name, mime});
            this.act.toast("Downloading...");
        } catch (Exception e) {
            this.pending.remove(id);
            this.act.toast("Download failed: could not start");
        }
    }

    @JavascriptInterface
    public final void chunk(String id, String b64) {
        FileOutputStream o = this.sinks.get(id);
        if (o == null) {
            return;
        }
        try {
            o.write(Base64.decode(b64, 0));
        } catch (Exception e) {
            fail(id, "write");
        }
    }

    @JavascriptInterface
    public final void end(final String id) {
        FileOutputStream o = this.sinks.remove(id);
        final File f = this.files.remove(id);
        final String[] m = this.meta.remove(id);
        this.pending.remove(id);
        if (o == null || f == null || m == null) {
            return;
        }
        try {
            o.close();
        } catch (Exception e) {
            // ignore
        }
        new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    Dl.Saved s = Dl.finish(GhostDl.this.act, f, null, null, m[1], m[0]);
                    Dl.notifyDone(GhostDl.this.act, (int) (System.nanoTime() & 0x3FFFFFFF), s);
                    GhostDl.this.act.toast("Downloaded: " + s.shown);
                } catch (Throwable t) {
                    GhostDl.this.act.toast("Download failed: " + (t.getMessage() == null ? "could not save" : t.getMessage()));
                }
            }
        }).start();
    }

    @JavascriptInterface
    public final void fail(String id, String msg) {
        if (this.pending.remove(id) == null) {
            return;
        }
        FileOutputStream o = this.sinks.remove(id);
        File f = this.files.remove(id);
        this.meta.remove(id);
        try {
            if (o != null) {
                o.close();
            }
        } catch (Exception e) {
            // ignore
        }
        if (f != null) {
            f.delete();
        }
        this.act.toast("Download failed: " + msg);
    }
}
