package com.ghost.browser;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Intent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IpWatch.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R*\u0010\t\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b0\nj\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/ghost/browser/IpWatch;", "", "act", "Lcom/ghost/browser/MainActivity;", "store", "Lcom/ghost/browser/Store;", "(Lcom/ghost/browser/MainActivity;Lcom/ghost/browser/Store;)V", "channel", "", "last", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "nid", "", "report", "", "origin", "via", "blocked", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class IpWatch {
    private final MainActivity act;
    private final String channel;
    private final HashMap<String, Long> last;
    private int nid;
    private final Store store;

    public IpWatch(MainActivity act, Store store) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(store, "store");
        this.act = act;
        this.store = store;
        this.channel = "ip_alert";
        this.last = new HashMap<>();
        this.nid = 2000;
        Object systemService = this.act.getSystemService("notification");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager nm = (NotificationManager) systemService;
        NotificationChannel ch = new NotificationChannel(this.channel, "IP request alert", 4);
        ch.setDescription("Alerts you when a site tries to read your IP");
        nm.createNotificationChannel(ch);
    }

    public static /* synthetic */ void report$default(IpWatch ipWatch, String str, String str2, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        ipWatch.report(str, str2, z);
    }

    public final void report(String origin, String via, boolean blocked) {
        StringBuilder sb;
        String str;
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(via, "via");
        if (this.store.getIpAlert()) {
            String key = origin + "|" + via;
            long now = System.currentTimeMillis();
            synchronized (this) {
                Long t = this.last.get(key);
                if (t == null || now - t.longValue() >= 8000) {
                    this.last.put(key, Long.valueOf(now));
                    this.nid++;
                    int id = this.nid;
                    Unit unit = Unit.INSTANCE;
                    GhostLog.INSTANCE.add(new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date()) + "  " + origin + "\nRequested IP (" + via + ")" + (blocked ? " -> blocked" : ""));
                    try {
                        Intent i = new Intent(this.act, (Class<?>) MainActivity.class);
                        i.addFlags(537001984);
                        PendingIntent pi = PendingIntent.getActivity(this.act, 0, i, 201326592);
                        String text = origin + " -> " + via + (blocked ? "\nBlocked" : "");
                        Notification n = new Notification.Builder(this.act, this.channel).setSmallIcon(R.drawable.ic_stat_ghost).setContentTitle("A site is trying to read your IP").setContentText(text).setStyle(new Notification.BigTextStyle().bigText(text)).setContentIntent(pi).setAutoCancel(true).build();
                        Intrinsics.checkNotNullExpressionValue(n, "build(...)");
                        Object systemService = this.act.getSystemService("notification");
                        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                        NotificationManager nm = (NotificationManager) systemService;
                        nm.notify(id, n);
                    } catch (Exception e) {
                    }
                    MainActivity mainActivity = this.act;
                    if (blocked) {
                        sb = new StringBuilder();
                        str = "IP lookup blocked: ";
                    } else {
                        sb = new StringBuilder();
                        str = "IP was requested: ";
                    }
                    mainActivity.toast(sb.append(str).append(via).toString());
                }
            }
        }
    }
}
