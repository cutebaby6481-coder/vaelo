package com.ghost.browser;

import android.content.Context;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* A small, phone-only record of every download Vaelo has made, so the Downloads page can list them without rescanning the folder. */
final class DownloadsStore {
    static final class Entry {
        String id = UUID.randomUUID().toString().substring(0, 12);
        String name = "";
        String shown = "";
        String mime = "";
        String uri = "";
        long size;
        long time = System.currentTimeMillis();
        String state = "done"; // done, failed
        String fail = "";
    }

    private DownloadsStore() {
    }

    private static File file(Context c) {
        return new File(c.getFilesDir(), "downloads.json");
    }

    static synchronized ArrayList<Entry> all(Context c) {
        ArrayList<Entry> out = new ArrayList<>();
        File f = file(c);
        if (!f.exists()) {
            return out;
        }
        try {
            byte[] b = new byte[(int) f.length()];
            try (FileInputStream in = new FileInputStream(f)) {
                in.read(b);
            }
            JSONArray a = new JSONArray(new String(b, "UTF-8"));
            for (int i = 0; i < a.length(); i++) {
                JSONObject j = a.optJSONObject(i);
                if (j == null) {
                    continue;
                }
                Entry e = new Entry();
                e.id = j.optString("id", e.id);
                e.name = j.optString("name", "");
                e.shown = j.optString("shown", "");
                e.mime = j.optString("mime", "");
                e.uri = j.optString("uri", "");
                e.size = j.optLong("size", 0);
                e.time = j.optLong("time", 0);
                e.state = j.optString("state", "done");
                e.fail = j.optString("fail", "");
                out.add(e);
            }
        } catch (Throwable t) {
            // start fresh if the file is unreadable
        }
        Collections.sort(out, new Comparator<Entry>() {
            @Override
            public int compare(Entry a, Entry b) {
                return Long.compare(b.time, a.time);
            }
        });
        return out;
    }

    private static synchronized void save(Context c, ArrayList<Entry> list) {
        try {
            JSONArray a = new JSONArray();
            int cap = Math.min(list.size(), 400);
            for (int i = 0; i < cap; i++) {
                Entry e = list.get(i);
                JSONObject j = new JSONObject();
                j.put("id", e.id);
                j.put("name", e.name);
                j.put("shown", e.shown);
                j.put("mime", e.mime);
                j.put("uri", e.uri);
                j.put("size", e.size);
                j.put("time", e.time);
                j.put("state", e.state);
                j.put("fail", e.fail);
                a.put(j);
            }
            try (FileOutputStream out = new FileOutputStream(file(c))) {
                out.write(a.toString().getBytes("UTF-8"));
            }
        } catch (Throwable t) {
            // best effort
        }
    }

    static String recordDone(Context c, Dl.Saved s) {
        Entry e = new Entry();
        e.name = s.name;
        e.shown = s.shown;
        e.mime = s.mime;
        e.uri = s.uri == null ? "" : s.uri.toString();
        e.size = s.size;
        e.state = "done";
        ArrayList<Entry> list = all(c);
        list.add(0, e);
        save(c, list);
        return e.id;
    }

    static void recordFail(Context c, String name, String why) {
        Entry e = new Entry();
        e.name = name == null ? "Download" : name;
        e.state = "failed";
        e.fail = why == null ? "" : why;
        ArrayList<Entry> list = all(c);
        list.add(0, e);
        save(c, list);
    }

    static void remove(Context c, String id) {
        ArrayList<Entry> list = all(c);
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).id.equals(id)) {
                list.remove(i);
                break;
            }
        }
        save(c, list);
    }

    static void clearAll(Context c) {
        save(c, new ArrayList<Entry>());
    }

    static long totalSize(ArrayList<Entry> list) {
        long t = 0;
        for (Entry e : list) {
            t += e.size;
        }
        return t;
    }
}
