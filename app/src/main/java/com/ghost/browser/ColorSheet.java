package com.ghost.browser;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import java.util.Locale;
import org.json.JSONObject;

/* The glass sheet that replaces the native input[type=color] picker: a swatch grid plus custom RGB sliders. */
final class ColorSheet {
    private ColorSheet() {
    }

    private static final int[] SWATCHES = {
        0xFFFF3B30, 0xFFFF9500, 0xFFFFCC00, 0xFF34C759, 0xFF00C7BE, 0xFF30B0C7,
        0xFF007AFF, 0xFF5856D6, 0xFFAF52DE, 0xFFFF2D55, 0xFF8E8E93, 0xFF000000,
        0xFFFFFFFF, 0xFFA2845E, 0xFF32ADE6, 0xFF63E6BE,
    };

    static void show(final MainActivity act, String json) {
        final Ios ios = act.getIos();
        JSONObject o;
        try {
            o = new JSONObject(json);
        } catch (Exception e) {
            return;
        }
        String value = o.optString("value", "#000000");
        int start;
        try {
            start = Color.parseColor(value);
        } catch (Exception e) {
            start = Color.BLACK;
        }
        final int[] rgb = {Color.red(start), Color.green(start), Color.blue(start)};
        final SheetHandle h = ios.sheetFit(act, "Color", 0.6f);
        LinearLayout col = new LinearLayout(act);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(act.dp(14), act.dp(4), act.dp(14), act.dp(18));

        // preview + hex
        LinearLayout prevRow = new LinearLayout(act);
        prevRow.setOrientation(LinearLayout.HORIZONTAL);
        prevRow.setGravity(Gravity.CENTER_VERTICAL);
        final View preview = new View(act);
        GradientDrawable pbg = new GradientDrawable();
        pbg.setShape(GradientDrawable.OVAL);
        pbg.setColor(start);
        pbg.setStroke(ios.hairPx(), ios.dark ? 0x33FFFFFF : 0x22000000);
        preview.setBackground(pbg);
        prevRow.addView(preview, new LinearLayout.LayoutParams(act.dp(40), act.dp(40)));
        final TextView hex = ios.text(String.format(Locale.US, "#%02X%02X%02X", rgb[0], rgb[1], rgb[2]), 15.5f, ios.getTEXT(), true);
        LinearLayout.LayoutParams hlp = new LinearLayout.LayoutParams(-2, -2);
        hlp.leftMargin = act.dp(12);
        prevRow.addView(hex, hlp);
        col.addView(prevRow, new LinearLayout.LayoutParams(-1, -2));

        // swatch grid
        LinearLayout grid = ios.card();
        grid.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams glp = new LinearLayout.LayoutParams(-1, -2);
        glp.topMargin = act.dp(16);
        int cols = 6;
        for (int i = 0; i < SWATCHES.length; i += cols) {
            LinearLayout row = new LinearLayout(act);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(act.dp(8), act.dp(8), act.dp(8), act.dp(8));
            for (int k = 0; k < cols; k++) {
                int idx = i + k;
                LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(0, act.dp(38), 1.0f);
                if (idx >= SWATCHES.length) {
                    row.addView(new View(act), clp);
                    continue;
                }
                final int c = SWATCHES[idx];
                View sw = new View(act);
                GradientDrawable sb = new GradientDrawable();
                sb.setShape(GradientDrawable.OVAL);
                sb.setColor(c);
                sb.setStroke(ios.hairPx(), c == Color.WHITE ? (ios.dark ? 0x40FFFFFF : 0x30000000) : 0x00000000);
                sw.setBackground(sb);
                sw.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String hexOut = String.format(Locale.US, "#%02X%02X%02X", Color.red(c), Color.green(c), Color.blue(c));
                        act.getWeb().evaluateJavascript("window.__ghostColorSet && window.__ghostColorSet(" + org.json.JSONObject.quote(hexOut) + ")", null);
                        h.getClose().invoke();
                    }
                });
                FrameLayout wrap = new FrameLayout(act);
                FrameLayout.LayoutParams ip = new FrameLayout.LayoutParams(act.dp(32), act.dp(32), Gravity.CENTER);
                wrap.addView(sw, ip);
                row.addView(wrap, clp);
            }
            grid.addView(row, new LinearLayout.LayoutParams(-1, -2));
        }
        col.addView(grid, glp);

        // custom sliders
        TextView customLabel = ios.text("Custom", 12.5f, ios.getGRAY(), true);
        LinearLayout.LayoutParams cllp = new LinearLayout.LayoutParams(-1, -2);
        cllp.topMargin = act.dp(18);
        cllp.leftMargin = act.dp(4);
        col.addView(customLabel, cllp);
        LinearLayout sliders = ios.card();
        sliders.setOrientation(LinearLayout.VERTICAL);
        sliders.setPadding(act.dp(14), act.dp(10), act.dp(14), act.dp(10));
        String[] names = {"R", "G", "B"};
        int[] tints = {0xFFFF3B30, 0xFF34C759, 0xFF007AFF};
        for (int ci = 0; ci < 3; ci++) {
            final int chan = ci;
            LinearLayout row = new LinearLayout(act);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(0, act.dp(8), 0, act.dp(8));
            TextView nm = ios.text(names[ci], 13.0f, ios.getGRAY(), true);
            row.addView(nm, new LinearLayout.LayoutParams(act.dp(18), -2));
            SeekBar sb = new SeekBar(act);
            sb.setMax(255);
            sb.setProgress(rgb[ci]);
            sb.getProgressDrawable().setTint(tints[ci]);
            sb.getThumb().setTint(tints[ci]);
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(0, -2, 1.0f);
            slp.leftMargin = act.dp(8);
            slp.rightMargin = act.dp(8);
            row.addView(sb, slp);
            final TextView val = ios.text(String.valueOf(rgb[ci]), 12.5f, ios.getTEXT(), false);
            row.addView(val, new LinearLayout.LayoutParams(act.dp(32), -2));
            sb.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
                @Override
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    rgb[chan] = progress;
                    val.setText(String.valueOf(progress));
                    int cc = Color.rgb(rgb[0], rgb[1], rgb[2]);
                    ((GradientDrawable) preview.getBackground()).setColor(cc);
                    hex.setText(String.format(Locale.US, "#%02X%02X%02X", rgb[0], rgb[1], rgb[2]));
                }

                @Override
                public void onStartTrackingTouch(SeekBar seekBar) {
                }

                @Override
                public void onStopTrackingTouch(SeekBar seekBar) {
                }
            });
            sliders.addView(row, new LinearLayout.LayoutParams(-1, -2));
        }
        LinearLayout.LayoutParams sllp = new LinearLayout.LayoutParams(-1, -2);
        sllp.topMargin = act.dp(8);
        col.addView(sliders, sllp);

        h.getBody().addView(col);
        h.getDialog().setOnDismissListener(new android.content.DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(android.content.DialogInterface d) {
                String hexOut = String.format(Locale.US, "#%02X%02X%02X", rgb[0], rgb[1], rgb[2]);
                act.getWeb().evaluateJavascript("window.__ghostColorSet && window.__ghostColorSet(" + org.json.JSONObject.quote(hexOut) + ")", null);
            }
        });
        h.getDialog().show();
    }
}
