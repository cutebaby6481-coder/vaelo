package com.ghost.browser;

import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.NumberPicker;
import java.util.Calendar;
import java.util.Locale;
import org.json.JSONObject;

/* The spinning-wheel sheet that replaces the native date / time / datetime-local picker. */
final class DateTimePicker {
    private DateTimePicker() {
    }

    private static final String[] MONTHS = {"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};

    private static int daysInMonth(int year, int month1to12) {
        Calendar c = Calendar.getInstance();
        c.clear();
        c.set(year, month1to12 - 1, 1);
        return c.getActualMaximum(Calendar.DAY_OF_MONTH);
    }

    static void show(final MainActivity act, String json) {
        final Ios ios = act.getIos();
        JSONObject o;
        try {
            o = new JSONObject(json);
        } catch (Exception e) {
            return;
        }
        final String type = o.optString("type", "date");
        String value = o.optString("value", "");
        Calendar now = Calendar.getInstance();
        int y = now.get(Calendar.YEAR), mo = now.get(Calendar.MONTH) + 1, da = now.get(Calendar.DAY_OF_MONTH);
        int hh = now.get(Calendar.HOUR_OF_DAY), mi = 0;
        try {
            if (type.equals("date") && value.length() >= 10) {
                y = Integer.parseInt(value.substring(0, 4));
                mo = Integer.parseInt(value.substring(5, 7));
                da = Integer.parseInt(value.substring(8, 10));
            } else if (type.equals("time") && value.length() >= 5) {
                hh = Integer.parseInt(value.substring(0, 2));
                mi = Integer.parseInt(value.substring(3, 5));
            } else if (type.equals("datetime-local") && value.length() >= 16) {
                y = Integer.parseInt(value.substring(0, 4));
                mo = Integer.parseInt(value.substring(5, 7));
                da = Integer.parseInt(value.substring(8, 10));
                hh = Integer.parseInt(value.substring(11, 13));
                mi = Integer.parseInt(value.substring(14, 16));
            }
        } catch (Exception e) {
            // use "now"
        }
        boolean withDate = !type.equals("time");
        boolean withTime = !type.equals("date");

        float frac = (withDate && withTime) ? 0.56f : 0.4f;
        final SheetHandle h = ios.sheetFit(act, type.equals("time") ? "Time" : type.equals("date") ? "Date" : "Date & time", frac);
        LinearLayout outer = new LinearLayout(act);
        outer.setOrientation(LinearLayout.VERTICAL);
        outer.setPadding(act.dp(8), act.dp(4), act.dp(8), act.dp(18));

        final NumberPicker mp = withDate ? new NumberPicker(act) : null;
        final NumberPicker dp = withDate ? new NumberPicker(act) : null;
        final NumberPicker yp = withDate ? new NumberPicker(act) : null;
        final NumberPicker hp = withTime ? new NumberPicker(act) : null;
        final NumberPicker mip = withTime ? new NumberPicker(act) : null;
        final NumberPicker ap = withTime ? new NumberPicker(act) : null;

        if (withDate) {
            LinearLayout row = new LinearLayout(act);
            row.setOrientation(LinearLayout.HORIZONTAL);
            mp.setMinValue(1);
            mp.setMaxValue(12);
            mp.setDisplayedValues(MONTHS);
            mp.setValue(mo);
            mp.setWrapSelectorWheel(true);
            ios.styleWheel(mp);
            row.addView(mp, new LinearLayout.LayoutParams(0, act.dp(170), 1.6f));

            dp.setMinValue(1);
            dp.setMaxValue(daysInMonth(y, mo));
            dp.setValue(Math.min(da, dp.getMaxValue()));
            dp.setWrapSelectorWheel(true);
            ios.styleWheel(dp);
            row.addView(dp, new LinearLayout.LayoutParams(0, act.dp(170), 1.0f));

            int yStart = y - 100;
            yp.setMinValue(yStart);
            yp.setMaxValue(y + 15);
            yp.setValue(y);
            yp.setWrapSelectorWheel(false);
            ios.styleWheel(yp);
            row.addView(yp, new LinearLayout.LayoutParams(0, act.dp(170), 1.2f));

            mp.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
                @Override
                public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                    int days = daysInMonth(yp.getValue(), newVal);
                    dp.setMaxValue(days);
                    if (dp.getValue() > days) {
                        dp.setValue(days);
                    }
                }
            });
            yp.setOnValueChangedListener(new NumberPicker.OnValueChangeListener() {
                @Override
                public void onValueChange(NumberPicker picker, int oldVal, int newVal) {
                    int days = daysInMonth(newVal, mp.getValue());
                    dp.setMaxValue(days);
                    if (dp.getValue() > days) {
                        dp.setValue(days);
                    }
                }
            });
            outer.addView(row, new LinearLayout.LayoutParams(-1, -2));
        }
        if (withTime) {
            LinearLayout row = new LinearLayout(act);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_HORIZONTAL);
            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(-1, -2);
            if (withDate) {
                rlp.topMargin = act.dp(8);
            }
            boolean pm = hh >= 12;
            int h12 = hh % 12;
            if (h12 == 0) {
                h12 = 12;
            }
            hp.setMinValue(1);
            hp.setMaxValue(12);
            hp.setValue(h12);
            hp.setWrapSelectorWheel(true);
            ios.styleWheel(hp);
            row.addView(hp, new LinearLayout.LayoutParams(0, act.dp(170), 1.0f));

            String[] mm = new String[60];
            for (int i = 0; i < 60; i++) {
                mm[i] = String.format(Locale.US, "%02d", i);
            }
            mip.setMinValue(0);
            mip.setMaxValue(59);
            mip.setDisplayedValues(mm);
            mip.setValue(mi);
            mip.setWrapSelectorWheel(true);
            ios.styleWheel(mip);
            row.addView(mip, new LinearLayout.LayoutParams(0, act.dp(170), 1.0f));

            ap.setMinValue(0);
            ap.setMaxValue(1);
            ap.setDisplayedValues(new String[]{"AM", "PM"});
            ap.setValue(pm ? 1 : 0);
            ap.setWrapSelectorWheel(false);
            ios.styleWheel(ap);
            row.addView(ap, new LinearLayout.LayoutParams(0, act.dp(170), 1.0f));
            outer.addView(row, rlp);
        }
        h.getBody().addView(outer);
        h.getDialog().setOnDismissListener(new android.content.DialogInterface.OnDismissListener() {
            @Override
            public void onDismiss(android.content.DialogInterface d) {
                String out;
                if (type.equals("date")) {
                    out = String.format(Locale.US, "%04d-%02d-%02d", yp.getValue(), mp.getValue(), dp.getValue());
                } else if (type.equals("time")) {
                    int h24 = hp.getValue() % 12 + (ap.getValue() == 1 ? 12 : 0);
                    out = String.format(Locale.US, "%02d:%02d", h24, mip.getValue());
                } else {
                    int h24 = hp.getValue() % 12 + (ap.getValue() == 1 ? 12 : 0);
                    out = String.format(Locale.US, "%04d-%02d-%02dT%02d:%02d", yp.getValue(), mp.getValue(), dp.getValue(), h24, mip.getValue());
                }
                act.getWeb().evaluateJavascript("window.__ghostDtSet && window.__ghostDtSet(" + org.json.JSONObject.quote(out) + ")", null);
            }
        });
        h.getDialog().show();
    }
}
