package com.ghost.browser;

import android.app.Dialog;
import android.view.Gravity;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* The glass bottom sheet that replaces a web page's native <select> dropdown. */
final class SelectSheet {
    private SelectSheet() {
    }

    static void show(final MainActivity act, String json) {
        final Ios ios = act.getIos();
        JSONObject o;
        try {
            o = new JSONObject(json);
        } catch (Exception e) {
            return;
        }
        final boolean multi = o.optBoolean("multiple", false);
        int cur = o.optInt("cur", -1);
        JSONArray groups = o.optJSONArray("groups");
        final SheetHandle h = ios.sheetFit(act, multi ? "Select options" : "Select", 0.72f);
        LinearLayout col = new LinearLayout(act);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(act.dp(10), act.dp(4), act.dp(10), act.dp(10));

        final Runnable[] rebuildRef = new Runnable[1];
        rebuildRef[0] = new Runnable() {
            @Override
            public void run() {
            }
        };

        if (groups != null) {
            boolean anyGroupLabel = false;
            for (int gi = 0; gi < groups.length(); gi++) {
                JSONObject g = groups.optJSONObject(gi);
                if (g != null && g.optString("g", null) != null) {
                    anyGroupLabel = true;
                }
            }
            LinearLayout card = ios.card();
            for (int gi = 0; gi < groups.length(); gi++) {
                JSONObject g = groups.optJSONObject(gi);
                if (g == null) {
                    continue;
                }
                String label = g.optString("g", null);
                if (label != null && !label.isEmpty()) {
                    TextView lt = ios.text(label, 12.5f, ios.getGRAY(), true);
                    LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(-1, -2);
                    llp.topMargin = act.dp(gi == 0 ? 6 : 14);
                    llp.leftMargin = act.dp(6);
                    llp.bottomMargin = act.dp(2);
                    card.addView(lt, llp);
                }
                JSONArray items = g.optJSONArray("items");
                if (items == null) {
                    continue;
                }
                for (int ii = 0; ii < items.length(); ii++) {
                    JSONObject it = items.optJSONObject(ii);
                    if (it == null) {
                        continue;
                    }
                    final int idx = it.optInt("i");
                    String text = it.optString("t", "");
                    boolean disabled = it.optBoolean("d", false);
                    boolean selected = it.optBoolean("s", false);
                    LinearLayout row = new LinearLayout(act);
                    row.setOrientation(LinearLayout.HORIZONTAL);
                    row.setGravity(Gravity.CENTER_VERTICAL);
                    row.setPadding(act.dp(10), act.dp(12), act.dp(10), act.dp(12));
                    TextView tv = ios.text(text.isEmpty() ? " " : text, 15.5f, disabled ? ios.getGRAY() : ios.getTEXT(), false);
                    row.addView(tv, new LinearLayout.LayoutParams(0, -2, 1.0f));
                    TextView check = ios.text("\u2713", 15.0f, ios.getBLUE(), true);
                    check.setVisibility(selected ? View.VISIBLE : View.INVISIBLE);
                    check.setId(0x7f0e0001 + idx);
                    row.addView(check);
                    if (!disabled) {
                        row.setAlpha(1.0f);
                        row.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View v) {
                                WebView w = act.getWeb();
                                w.evaluateJavascript("window.__ghostSelectPick && window.__ghostSelectPick(" + idx + "," + multi + "," + true + ")", null);
                                if (multi) {
                                    check.setVisibility(check.getVisibility() == View.VISIBLE ? View.INVISIBLE : View.VISIBLE);
                                } else {
                                    h.getClose().invoke();
                                }
                            }
                        });
                    } else {
                        row.setAlpha(0.45f);
                    }
                    card.addView(row, new LinearLayout.LayoutParams(-1, -2));
                }
            }
            col.addView(card, new LinearLayout.LayoutParams(-1, -2));
        }
        if (multi) {
            TextView done = ios.bigButton("Done", ios.getBLUE(), -1, new Function0<Unit>() {
                @Override
                public Unit invoke() {
                    h.getClose().invoke();
                    return Unit.INSTANCE;
                }
            });
            LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(-1, -2);
            dlp.topMargin = act.dp(14);
            col.addView(done, dlp);
        }
        h.getBody().addView(col);
        h.getDialog().setOnDismissListener(new android.content.DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(android.content.DialogInterface d) {
                act.getWeb().evaluateJavascript("window.__ghostSelectClose && window.__ghostSelectClose()", null);
            }
        });
        h.getDialog().show();
    }
}
