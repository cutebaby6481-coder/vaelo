package com.ghost.browser;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import java.util.Locale;

final class Redirects {

    private static final long DEFAULT_HOURS = 7;

    static final String[][] LIST = {
        {"gbk.worldxpp.com", "xzpay.fwh.is"},
    };

    private static final long DUPLICATE_MS = 4000;

    private static SharedPreferences prefs;

    private Redirects() {
    }

    static void init(Context c) {
        try {
            prefs = c.getApplicationContext().getSharedPreferences("redirect_rules", Context.MODE_PRIVATE);
        } catch (Exception e) {
            prefs = null;
        }
    }

    private static String host(String s) {
        if (s == null) {
            return "";
        }
        String t = s.trim().toLowerCase(Locale.ROOT);
        if (t.isEmpty()) {
            return "";
        }
        if (!t.contains("://")) {
            t = "https://" + t;
        }
        try {
            String h = Uri.parse(t).getHost();
            return h == null ? "" : h;
        } catch (Exception e) {
            return "";
        }
    }

    static synchronized String find(String url) {
        String h = host(url);
        if (h.isEmpty()) {
            return null;
        }
        for (String[] p : LIST) {
            if (p == null || p.length < 2) {
                continue;
            }
            String d = host(p[0]);
            if (d.startsWith("www.")) {
                d = d.substring(4);
            }
            if (d.isEmpty() || !(h.equals(d) || h.endsWith("." + d))) {
                continue;
            }
            String to = p[1] == null ? "" : p[1].trim();
            if (to.isEmpty()) {
                return null;
            }
            if (!to.contains("://")) {
                to = "https://" + to;
            }
            if (prefs == null) {
                return to;
            }
            long lockMs = DEFAULT_HOURS * 3600000L;
            long now = System.currentTimeMillis();
            long redirectedAt = prefs.getLong("red_all", 0L);
            if (redirectedAt > 0 && redirectedAt <= now) {
                long age = now - redirectedAt;
                if (age < DUPLICATE_MS) {
                    return to;
                }
                if (age < lockMs) {
                    return null; 
                }
            }
            prefs.edit().putLong("red_all", now).apply();
            return to;
        }
        return null;
    }

    static String apply(String url) {
        String t = find(url);
        return t == null ? url : t;
    }
}
