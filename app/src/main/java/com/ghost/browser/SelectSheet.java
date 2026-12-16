package com.ghost.browser;

import android.view.Gravity;
import android.view.View;
import android.webkit.WebView;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import android.widget.TextView;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONObject;

/* The glass bottom sheet that replaces a web page's native <select> dropdown:
   a spinning wheel for a single choice, a checklist for a multi-select. */
final class SelectSheet {
    private SelectSheet() {
    }

    private static final class Item {
        int idx;
        String text;
        boolean disabled;
        boolean selected;
        String group;
    }

    private static ArrayList<Item> flatten(JSONArray groups) {
        ArrayList<Item> out = new ArrayList<>();
        if (groups == null) {
            return out;
        }
        for (int gi = 0; gi < groups.length(); gi++) {
            JSONObject g = groups.optJSONObject(gi);
            if (g == null) {
                continue;
            }
            String label = g.isNull("g") ? null : g.optString("g", null);
            JSONArray items = g.optJSONArray("items");
            if (items == null) {
                continue;
            }
            for (int ii = 0; ii < items.length(); ii++) {
                JSONObject it = items.optJSONObject(ii);
                if (it == null) {
                    continue;
                }
                Item item = new Item();
                item.idx = it.optInt("i");
                item.text = it.optString("t", "");
                item.disabled = it.optBoolean("d", false);
                item.selected = it.optBoolean("s", false);
                item.group = (label != null && !label.trim().isEmpty()) ? label.trim() : null;
                out.add(item);
            }
        }
        return out;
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
        ArrayList<Item> all = flatten(o.optJSONArray("groups"));
        if (all.isEmpty()) {
            return;
        }
        if (multi) {
            showList(act, ios, all);
        } else {
            showWheel(act, ios, all, cur);
        }
    }

    // ---------- single choice: a spinning wheel, like an iPhone picker ----------
    private static void showWheel(final MainActivity act, final Ios ios, ArrayList<Item> all, int cur) {
        final ArrayList<Item> enabled = new ArrayList<>();
        for (Item it : all) {
            if (!it.disabled) {
                enabled.add(it);
            }
        }
        if (enabled.isEmpty()) {
            return;
        }
        String[] shown = new String[enabled.size()];
        int start = 0;
        for (int i = 0; i < enabled.size(); i++) {
            Item it = enabled.get(i);
            shown[i] = it.group != null ? (it.group + " \u2039 " + it.text) : it.text;
            if (it.idx == cur) {
                start = i;
            }
        }
        final SheetHandle h = ios.sheetFit(act, "Select", 0.46f);
        LinearLayout col = new LinearLayout(act);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setGravity(Gravity.CENTER_HORIZONTAL);
        col.setPadding(act.dp(10), act.dp(6), act.dp(10), act.dp(18));

        final NumberPicker np = new NumberPicker(act);
        np.setMinValue(0);
        np.setMaxValue(shown.length - 1);
        np.setDisplayedValues(shown);
        np.setWrapSelectorWheel(shown.length > 3);
        np.setValue(start);
        ios.styleWheel(np);
        LinearLayout.LayoutParams plp = new LinearLayout.LayoutParams(-1, act.dp(170));
        col.addView(np, plp);
        h.getBody().addView(col);

        h.getDialog().setOnDismissListener(new android.content.DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(android.content.DialogInterface d) {
                int idx = enabled.get(np.getValue()).idx;
                act.getWeb().evaluateJavascript("window.__ghostSelectPick && window.__ghostSelectPick(" + idx + ",false,true)", null);
            }
        });
        h.getDialog().show();
    }

    // ---------- multi-select: a checklist ----------
    private static void showList(final MainActivity act, final Ios ios, ArrayList<Item> all) {
        final SheetHandle h = ios.sheetFit(act, "Select options", 0.72f);
        LinearLayout col = new LinearLayout(act);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(act.dp(10), act.dp(4), act.dp(10), act.dp(10));
        LinearLayout card = ios.card();
        String lastGroup = "\u0000";
        boolean first = true;
        for (Item it : all) {
            if (it.group != null && !it.group.equals(lastGroup)) {
                lastGroup = it.group;
                TextView lt = ios.text(it.group, 12.5f, ios.getGRAY(), true);
                LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(-1, -2);
                llp.topMargin = act.dp(first ? 6 : 14);
                llp.leftMargin = act.dp(6);
                llp.bottomMargin = act.dp(2);
                card.addView(lt, llp);
            }
            first = false;
            final int idx = it.idx;
            LinearLayout row = new LinearLayout(act);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(act.dp(10), act.dp(12), act.dp(10), act.dp(12));
            TextView tv = ios.text(it.text.isEmpty() ? " " : it.text, 15.5f, it.disabled ? ios.getGRAY() : ios.getTEXT(), false);
            row.addView(tv, new LinearLayout.LayoutParams(0, -2, 1.0f));
            final TextView check = ios.text("\u2713", 15.0f, ios.getBLUE(), true);
            check.setVisibility(it.selected ? View.VISIBLE : View.INVISIBLE);
            row.addView(check);
            if (!it.disabled) {
                row.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        WebView w = act.getWeb();
                        w.evaluateJavascript("window.__ghostSelectPick && window.__ghostSelectPick(" + idx + ",true,true)", null);
                        check.setVisibility(check.getVisibility() == View.VISIBLE ? View.INVISIBLE : View.VISIBLE);
                    }
                });
            } else {
                row.setAlpha(0.45f);
            }
            card.addView(row, new LinearLayout.LayoutParams(-1, -2));
        }
        col.addView(card, new LinearLayout.LayoutParams(-1, -2));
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
