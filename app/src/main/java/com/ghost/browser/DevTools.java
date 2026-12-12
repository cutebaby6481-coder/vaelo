package com.ghost.browser;

import android.content.DialogInterface;
import android.content.pm.PackageInfo;
import android.graphics.Typeface;
import android.net.Uri;
import android.view.View;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.webkit.WebViewCompat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import org.json.JSONTokener;

/* compiled from: DevTools.kt */
/* loaded from: classes3.dex */
public final class DevTools {
    final int MATCH;
    final int WRAP;
    final MainActivity act;
    SheetHandle handle;
    final String storageJs;
    int tab;
    final Ios ui;

    public DevTools(MainActivity act, Ios ui) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(ui, "ui");
        this.act = act;
        this.ui = ui;
        this.MATCH = -1;
        this.WRAP = -2;
        this.storageJs = "(function(){try{var o={l:{},s:{}};for(var i=0;i<localStorage.length;i++){var k=localStorage.key(i);o.l[k]=localStorage.getItem(k)}for(var j=0;j<sessionStorage.length;j++){var q=sessionStorage.key(j);o.s[q]=sessionStorage.getItem(q)}return JSON.stringify(o)}catch(e){return JSON.stringify({err:String(e)})}})()";
    }

    public final void open() {
        SheetHandle old = this.handle;
        if (old != null) {
            try {
                old.getDialog().dismiss();
            } catch (Exception e) {
            }
        }
        final SheetHandle h = this.ui.sheet(this.act, "DevTools", 0.92f);
        this.handle = h;
        h.getDialog().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.ghost.browser.DevTools$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                DevTools.open$lambda$0(DevTools.this, h, dialogInterface);
            }
        });
        LinearLayout seg = this.ui.segmented(KX.listOf(new String[]{"Console", "Network", "Cookies", "Storage", "Info"}), this.tab, new Function1<Integer, Unit>() { // from class: com.ghost.browser.DevTools$open$seg$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                invoke(num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(int i) {
                DevTools.this.tab = i;
                DevTools.this.render();
            }
        });
        h.getHeader().addView(seg);
        h.getDialog().show();
        render();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void open$lambda$0(DevTools this$0, SheetHandle h, DialogInterface it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(h, "$h");
        if (this$0.handle == h) {
            this$0.handle = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void render() {
        SheetHandle h = this.handle;
        if (h == null) {
        }
        h.getBody().removeAllViews();
        switch (this.tab) {
            case 0:
                consoleTab(h.getBody());
                break;
            case 1:
                networkTab(h.getBody());
                break;
            case 2:
                cookiesTab(h.getBody());
                break;
            case 3:
                storageTab(h.getBody());
                break;
            default:
                infoTab(h.getBody());
                break;
        }
    }

    static /* synthetic */ void addPadded$default(DevTools devTools, LinearLayout linearLayout, View view, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 12;
        }
        devTools.addPadded(linearLayout, view, i);
    }

    final void addPadded(LinearLayout parent, View v, int topDp) {
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(this.MATCH, this.WRAP);
        lp.leftMargin = this.ui.dp(14);
        lp.rightMargin = this.ui.dp(14);
        lp.topMargin = this.ui.dp(topDp);
        parent.addView(v, lp);
    }

    final TextView mono(String t, int color) {
        TextView v = Ios.text$default(this.ui, t, 12.0f, color, false, 8, null);
        v.setTypeface(Typeface.MONOSPACE);
        v.setTextIsSelectable(true);
        v.setPadding(this.ui.dp(14), this.ui.dp(8), this.ui.dp(14), this.ui.dp(8));
        return v;
    }

    /* renamed from: short, reason: not valid java name */
    final String m39short(String s, int n) {
        if (s.length() <= n) {
            return s;
        }
        String substring = s.substring(0, n);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring + "...";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String unwrap(String r) {
        if (r == null || Intrinsics.areEqual(r, "null")) {
            return "";
        }
        try {
            Object v = new JSONTokener(r).nextValue();
            return v instanceof String ? (String) v : r;
        } catch (Exception e) {
            return r;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    final void consoleTab(LinearLayout b) {
        int col;
        b.addView(this.ui.header("Run JavaScript (on this page)"));
        LinearLayout c0 = this.ui.card();
        EditText et = new EditText(this.act);
        this.act.kb.bind(et);
        et.setHint("e.g. document.title");
        et.setTextColor(this.ui.getTEXT());
        et.setHintTextColor(this.ui.getGRAY());
        et.setTextSize(14.0f);
        et.setTypeface(Typeface.MONOSPACE);
        et.setBackground(null);
        et.setMinLines(2);
        et.setGravity(48);
        et.setInputType(655361);
        et.setPadding(this.ui.dp(14), this.ui.dp(12), this.ui.dp(14), this.ui.dp(12));
        Ios.add$default(this.ui, c0, et, 0, 4, null);
        this.ui.addCard(b, c0);
        addPadded$default(this, b, this.ui.bigButton("Run", this.ui.getBLUE(), -1, new DevTools$consoleTab$1(et, this)), 0, 4, null);
        b.addView(this.ui.header("Console (newest first)"));
        List<ConLine> items = ConsoleLog.INSTANCE.all();
        if (items.isEmpty()) {
            b.addView(this.ui.footer("Nothing yet. The page's console.log and errors will appear here."));
            return;
        }
        LinearLayout c = this.ui.card();
        for (ConLine ln : items) {
            String level = ln.getLevel();
            switch (level.hashCode()) {
                case -1881097187:
                    if (level.equals("RESULT")) {
                        col = this.ui.getGREEN();
                        break;
                    }
                    col = this.ui.getTEXT();
                    break;
                case 66247144:
                    if (level.equals("ERROR")) {
                        col = this.ui.getRED();
                        break;
                    }
                    col = this.ui.getTEXT();
                    break;
                case 69820330:
                    if (level.equals("INPUT")) {
                        col = this.ui.getBLUE();
                        break;
                    }
                    col = this.ui.getTEXT();
                    break;
                case 1842428796:
                    if (level.equals("WARNING")) {
                        col = this.ui.getORANGE();
                        break;
                    }
                    col = this.ui.getTEXT();
                    break;
                default:
                    col = this.ui.getTEXT();
                    break;
            }
            Ios.add$default(this.ui, c, mono(m39short(ln.getText(), 1500), col), 0, 4, null);
        }
        this.ui.addCard(b, c);
        addPadded(b, this.ui.bigButton("Clear Console", 452942418, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.DevTools$consoleTab$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ConsoleLog.INSTANCE.clear();
                DevTools.this.render();
            }
        }), 16);
    }

    final void networkTab(LinearLayout b) {
        Uri u;
        String url;
        String str;
        final List<NetEntry> items = NetLog.INSTANCE.all();
        Iterator<NetEntry> it = items.iterator();
        int blocked = 0;
        while (it.hasNext()) {
            if (it.next().getBlocked()) {
                blocked++;
            }
        }
        b.addView(this.ui.header("Requests (newest first)"));
        b.addView(this.ui.footer("Showing " + Math.min(items.size(), 150) + " | Total " + items.size() + " | Blocked " + blocked));
        if (items.isEmpty()) {
            b.addView(this.ui.footer("No requests yet."));
            return;
        }
        SimpleDateFormat tf = new SimpleDateFormat("HH:mm:ss", Locale.US);
        LinearLayout c = this.ui.card();
        for (final NetEntry e : CollectionsKt.take(items, 150)) {
            try {
                u = Uri.parse(e.getUrl());
            } catch (Exception e2) {
                u = null;
            }
            if (u == null || (url = u.getHost()) == null) {
                url = e.getUrl();
            }
            if (u == null || (str = u.getPath()) == null) {
                str = "";
            }
            String title = url + str;
            String sub = tf.format(new Date(e.getTime())) + "  " + e.getMethod() + (e.getMain() ? "  | page" : "") + (e.getTag().length() > 0 ? "  | " + e.getTag() : "");
            RowView r = this.ui.row(null, 0, m39short(title, 60), sub, e.getBlocked() ? "Blocked" : null, false, e.getBlocked() ? this.ui.getRED() : this.ui.getTEXT(), new Function0<Unit>() { // from class: com.ghost.browser.DevTools$networkTab$r$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DevTools.this.netDetail(e);
                }
            });
            TextView value = r.getValue();
            if (value != null) {
                value.setTextColor(this.ui.getRED());
            }
            Ios.add$default(this.ui, c, r.getView(), 0, 4, null);
        }
        this.ui.addCard(b, c);
        addPadded(b, this.ui.bigButton("Share list", this.ui.getBLUE(), -1, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$networkTab$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                String netText;
                Export export = Export.INSTANCE;
                mainActivity = DevTools.this.act;
                netText = DevTools.this.netText(items);
                export.share(mainActivity, "Vaelo network", netText);
            }
        }), 16);
        addPadded(b, this.ui.bigButton("Save to file (Download)", 439593205, this.ui.getBLUE(), new Function0<Unit>() { // from class: com.ghost.browser.DevTools$networkTab$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                String netText;
                Export export = Export.INSTANCE;
                mainActivity = DevTools.this.act;
                netText = DevTools.this.netText(items);
                export.save(mainActivity, "vaelo-network", netText);
            }
        }), 10);
        addPadded(b, this.ui.bigButton("Clear Network", 452942418, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.DevTools$networkTab$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NetLog.INSTANCE.clear();
                DevTools.this.render();
            }
        }), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String netText(List<NetEntry> items) {
        SimpleDateFormat tf = new SimpleDateFormat("HH:mm:ss", Locale.US);
        StringBuilder sb = new StringBuilder();
        for (NetEntry e : CollectionsKt.reversed(items)) {
            sb.append(tf.format(new Date(e.getTime()))).append("  ").append(e.getMethod()).append("  ").append(e.getUrl());
            if (e.getTag().length() > 0) {
                sb.append("  [").append(e.getTag()).append("]");
            }
            if (e.getBlocked()) {
                sb.append("  BLOCKED");
            }
            sb.append("\n");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        return sb2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void netDetail(final NetEntry e) {
        StringBuilder sb = new StringBuilder();
        sb.append(e.getMethod()).append("  ").append(e.getUrl()).append("\n\n");
        if (e.getTag().length() > 0) {
            sb.append("Type: ").append(e.getTag()).append("\n");
        }
        sb.append(e.getBlocked() ? "Result: blocked\n" : "Result: allowed\n");
        sb.append("\nRequest headers:\n");
        for (Map.Entry<String, String> entry : e.getHeaders().entrySet()) {
            String k = entry.getKey();
            String v = entry.getValue();
            sb.append(k).append(": ").append(v).append("\n");
        }
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
        TextView t = mono(sb2, this.ui.getTEXT());
        this.ui.alert(this.act, "Request", null, t, KX.listOf(new AlertBtn[]{new AlertBtn("Copy URL", 1, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$netDetail$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                Export export = Export.INSTANCE;
                mainActivity = DevTools.this.act;
                export.copy(mainActivity, e.getUrl());
            }
        }), new AlertBtn("Close", 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$netDetail$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        })}), true);
    }

    final String currentUrl() {
        String u = this.act.getWeb().getUrl();
        if (u == null) {
            return null;
        }
        if (KX.startsWith$default(u, "http://", false, 2, (Object) null) || KX.startsWith$default(u, "https://", false, 2, (Object) null)) {
            return u;
        }
        return null;
    }

    final void cookiesTab(LinearLayout b) {
        final String url = currentUrl();
        if (url == null) {
            b.addView(this.ui.footer("This page has no cookies (only http/https sites have cookies)."));
            return;
        }
        final CookieManager cm = CookieManager.getInstance();
        String raw = cm.getCookie(url);
        if (raw == null) {
            raw = "";
        }
        Iterable $this$map$iv = KX.split$default((CharSequence) raw, new String[]{";"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv.add(StringsKt.trim((CharSequence) it).toString());
        }
        Iterable $this$filter$iv = (List) destination$iv$iv;
        Collection destination$iv$iv2 = new ArrayList();
        for (Object element$iv$iv : $this$filter$iv) {
            String it2 = (String) element$iv$iv;
            String raw2 = raw;
            if (KX.contains$default((CharSequence) it2, (CharSequence) "=", false, 2, (Object) null)) {
                destination$iv$iv2.add(element$iv$iv);
            }
            raw = raw2;
        }
        final List<String> list = (List) destination$iv$iv2;
        b.addView(this.ui.header("Cookies | " + m39short(url, 50)));
        if (list.isEmpty()) {
            b.addView(this.ui.footer("This site has no cookies."));
            return;
        }
        LinearLayout c = this.ui.card();
        for (String kv : list) {
            final String name = KX.substringBefore$default(kv, "=", (String) null, 2, (Object) null);
            final String value = KX.substringAfter$default(kv, "=", (String) null, 2, (Object) null);
            RowView r = Ios.row$default(this.ui, null, 0, name, m39short(value, 80), null, true, 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$cookiesTab$r$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DevTools.this.cookieEdit(url, name, value);
                }
            }, 64, null);
            Ios.add$default(this.ui, c, r.getView(), 0, 4, null);
        }
        this.ui.addCard(b, c);
        b.addView(this.ui.footer("Cookies on a different Path or Domain may sometimes remain."));
        addPadded(b, this.ui.bigButton("Clear all cookies for this site", 452942418, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.DevTools$cookiesTab$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                for (String kv2 : list) {
                    cm.setCookie(url, KX.substringBefore$default(kv2, "=", (String) null, 2, (Object) null) + "=; Max-Age=0; Path=/");
                }
                cm.flush();
                mainActivity = DevTools.this.act;
                mainActivity.toast("Cookies cleared");
                DevTools.this.render();
            }
        }), 12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cookieEdit(final String url, final String name, String value) {
        LinearLayout box = new LinearLayout(this.act);
        box.setOrientation(1);
        box.setPadding(0, 0, 0, this.ui.dp(8));
        final EditText et = new EditText(this.act);
        this.act.kb.bind(et);
        et.setText(value);
        et.setTextSize(14.0f);
        et.setTextColor(this.ui.getTEXT());
        et.setBackground(this.ui.rounded(this.ui.getDark() ? 352321535 : 252321340, 11));
        et.setPadding(this.ui.dp(12), this.ui.dp(11), this.ui.dp(12), this.ui.dp(11));
        box.addView(et);
        final CookieManager cm = CookieManager.getInstance();
        this.ui.alert(this.act, name, "Change the value or delete the cookie", box, KX.listOf(new AlertBtn[]{new AlertBtn("Save", 1, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$cookieEdit$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                cm.setCookie(url, name + "=" + ((Object) et.getText()) + "; Path=/");
                cm.flush();
                DevTools.this.render();
            }
        }), new AlertBtn("Delete", 2, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$cookieEdit$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                cm.setCookie(url, name + "=; Max-Age=0; Path=/");
                cm.flush();
                DevTools.this.render();
            }
        }), new AlertBtn("Cancel", 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$cookieEdit$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        })}), true);
    }

    final void storageTab(LinearLayout b) {
        if (currentUrl() == null) {
            String url = this.act.getWeb().getUrl();
            boolean z = false;
            if (url != null && KX.startsWith$default(url, "https://appassets", false, 2, (Object) null)) {
                z = true;
            }
            if (!z) {
                b.addView(this.ui.footer("This page has no Storage."));
                return;
            }
        }
        b.addView(this.ui.footer("Loading..."));
        final SheetHandle myHandle = this.handle;
        this.act.getWeb().evaluateJavascript(this.storageJs, new ValueCallback() { // from class: com.ghost.browser.DevTools$$ExternalSyntheticLambda0
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                DevTools.storageTab$lambda$3(DevTools.this, myHandle, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void storageTab$lambda$3(DevTools this$0, SheetHandle $myHandle, String r) {
        JSONObject o;
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.handle == null || this$0.handle != $myHandle || this$0.tab != 3) {
            return;
        }
        SheetHandle sheetHandle = this$0.handle;
        Intrinsics.checkNotNull(sheetHandle);
        LinearLayout body = sheetHandle.getBody();
        body.removeAllViews();
        try {
            o = new JSONObject(this$0.unwrap(r));
        } catch (Exception e) {
            o = null;
        }
        if (o == null || o.has("err")) {
            Ios ios = this$0.ui;
            if (o != null) {
                str = ": " + o.optString("err");
            } else {
                str = "";
            }
            body.addView(ios.footer("Could not read Storage" + str));
            return;
        }
        this$0.storageSection(body, "localStorage", "localStorage", o.optJSONObject("l"));
        this$0.storageSection(body, "sessionStorage", "sessionStorage", o.optJSONObject("s"));
    }

    final void storageSection(LinearLayout body, String title, final String store, JSONObject obj) {
        body.addView(this.ui.header(title));
        if (obj == null || obj.length() == 0) {
            body.addView(this.ui.footer("Empty"));
            return;
        }
        LinearLayout c = this.ui.card();
        Iterator<String> keys = obj.keys();
        Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
        List<String> keys2 = SequencesKt.toList(SequencesKt.asSequence(keys));
        for (final String k : keys2) {
            final String v = obj.optString(k);
            Ios ios = this.ui;
            Intrinsics.checkNotNull(k);
            String m39short = m39short(k, 40);
            Intrinsics.checkNotNull(v);
            RowView r = Ios.row$default(ios, null, 0, m39short, m39short(v, 90), null, true, 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$storageSection$r$1
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DevTools devTools = DevTools.this;
                    String str = store;
                    String k2 = k;
                    Intrinsics.checkNotNullExpressionValue(k2, "$k");
                    String v2 = v;
                    Intrinsics.checkNotNullExpressionValue(v2, "$v");
                    devTools.storageEdit(str, k2, v2);
                }
            }, 64, null);
            Ios.add$default(this.ui, c, r.getView(), 0, 4, null);
        }
        this.ui.addCard(body, c);
        addPadded(body, this.ui.bigButton("Clear " + title, 452942418, this.ui.getRED(), new Function0<Unit>() { // from class: com.ghost.browser.DevTools$storageSection$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                MainActivity mainActivity2;
                mainActivity = DevTools.this.act;
                mainActivity.getWeb().evaluateJavascript("try{" + store + ".clear()}catch(e){}", null);
                mainActivity2 = DevTools.this.act;
                mainActivity2.toast("Cleared");
                DevTools.this.render();
            }
        }), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void storageEdit(final String store, final String key, String value) {
        LinearLayout box = new LinearLayout(this.act);
        box.setOrientation(1);
        box.setPadding(0, 0, 0, this.ui.dp(8));
        final EditText et = new EditText(this.act);
        this.act.kb.bind(et);
        et.setText(value);
        et.setTextSize(14.0f);
        et.setTextColor(this.ui.getTEXT());
        et.setBackground(this.ui.rounded(this.ui.getDark() ? 352321535 : 252321340, 11));
        et.setPadding(this.ui.dp(12), this.ui.dp(11), this.ui.dp(12), this.ui.dp(11));
        box.addView(et);
        this.ui.alert(this.act, key, "Change the value or delete", box, KX.listOf(new AlertBtn[]{new AlertBtn("Save", 1, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$storageEdit$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                mainActivity = DevTools.this.act;
                mainActivity.getWeb().evaluateJavascript("try{" + store + ".setItem(" + JSONObject.quote(key) + "," + JSONObject.quote(et.getText().toString()) + ")}catch(e){}", null);
                DevTools.this.render();
            }
        }), new AlertBtn("Delete", 2, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$storageEdit$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                mainActivity = DevTools.this.act;
                mainActivity.getWeb().evaluateJavascript("try{" + store + ".removeItem(" + JSONObject.quote(key) + ")}catch(e){}", null);
                DevTools.this.render();
            }
        }), new AlertBtn("Cancel", 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$storageEdit$3
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }
        })}), true);
    }

    final void infoTab(LinearLayout b) {
        String wv;
        String str;
        b.addView(this.ui.header("Page"));
        LinearLayout c1 = this.ui.card();
        Ios ios = this.ui;
        Ios ios2 = this.ui;
        String url = this.act.getWeb().getUrl();
        if (url == null) {
            url = "-";
        }
        final boolean onHome = url.startsWith(this.act.homeOrigin);
        final String fullUrl = url;
        Ios.add$default(ios, c1, Ios.row$default(ios2, null, 0, "Address", onHome ? "Vaelo home page" : m39short(url, 120), null, false, 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$address$1
            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                if (onHome) {
                    DevTools.this.act.toast("This is the Vaelo home page");
                } else {
                    Export.INSTANCE.copy(DevTools.this.act, fullUrl);
                }
                return Unit.INSTANCE;
            }
        }, 64, null).getView(), 0, 4, null);
        Ios ios3 = this.ui;
        Ios ios4 = this.ui;
        String title = this.act.getWeb().getTitle();
        if (title == null) {
            title = "-";
        }
        Ios.add$default(ios3, c1, Ios.row$default(ios4, null, 0, "Title", m39short(title, 120), null, false, 0, null, 240, null).getView(), 0, 4, null);
        this.ui.addCard(b, c1);
        b.addView(this.ui.header("Browser"));
        LinearLayout c2 = this.ui.card();
        Ios ios5 = this.ui;
        Ios ios6 = this.ui;
        String userAgentString = this.act.getWeb().getSettings().getUserAgentString();
        if (userAgentString == null) {
            userAgentString = "-";
        }
        Ios.add$default(ios5, c2, Ios.row$default(ios6, null, 0, "User-Agent (current)", m39short(userAgentString, 200), null, false, 0, null, 240, null).getView(), 0, 4, null);
        try {
            PackageInfo currentWebViewPackage = WebViewCompat.getCurrentWebViewPackage(this.act);
            String str2 = currentWebViewPackage != null ? currentWebViewPackage.versionName : null;
            wv = str2 != null ? str2 : "-";
        } catch (Exception e) {
            wv = "-";
        }
        Ios.add$default(this.ui, c2, Ios.row$default(this.ui, null, 0, "WebView version", wv, null, false, 0, null, 240, null).getView(), 0, 4, null);
        Ios.add$default(this.ui, c2, Ios.row$default(this.ui, null, 0, "Active profile", this.act.getStore().getActive(), null, false, 0, null, 240, null).getView(), 0, 4, null);
        this.ui.addCard(b, c2);
        b.addView(this.ui.header("This session's stats"));
        LinearLayout c3 = this.ui.card();
        Ios.add$default(this.ui, c3, Ios.row$default(this.ui, null, 0, "Total requests", null, String.valueOf(Stats.INSTANCE.getReq().get()), false, 0, null, 224, null).getView(), 0, 4, null);
        Ios.add$default(this.ui, c3, Ios.row$default(this.ui, null, 0, "Blocked ads/trackers", null, String.valueOf(Stats.INSTANCE.getAds().get()), false, 0, null, 224, null).getView(), 0, 4, null);
        Ios.add$default(this.ui, c3, Ios.row$default(this.ui, null, 0, "Blocked IP lookups", null, String.valueOf(Stats.INSTANCE.getIp().get()), false, 0, null, 224, null).getView(), 0, 4, null);
        this.ui.addCard(b, c3);
        b.addView(this.ui.header("Blocklist"));
        LinearLayout c5 = this.ui.card();
        if (Blocker.INSTANCE.ready()) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String format = String.format(Locale.US, "%,d", Arrays.copyOf(new Object[]{Integer.valueOf(Blocker.INSTANCE.size())}, 1));
            Intrinsics.checkNotNullExpressionValue(format, "format(...)");
            str = format + " domains";
        } else {
            str = "loading";
        }
        String bl = str;
        Ios.add$default(this.ui, c5, Ios.row$default(this.ui, null, 0, "Ad & tracker domains", null, bl, false, 0, null, 224, null).getView(), 0, 4, null);
        this.ui.addCard(b, c5);
        b.addView(this.ui.header("Tools"));
        LinearLayout c4 = this.ui.card();
        this.ui.add(c4, Ios.row$default(this.ui, "copy", this.ui.getBLUE(), "Copy page HTML", null, null, false, 0, new DevTools$infoTab$1(this), 64, null).getView(), 58);
        this.ui.add(c4, Ios.row$default(this.ui, "download", this.ui.getPURPLE(), "Download page (ZIP)", null, null, false, 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$savePage$1
            @Override // kotlin.jvm.functions.Function0
            public Unit invoke() {
                SheetHandle sh = DevTools.this.handle;
                if (sh != null) {
                    sh.getClose().invoke();
                }
                PageSaver.start(DevTools.this.act);
                return Unit.INSTANCE;
            }
        }, 64, null).getView(), 58);
        this.ui.add(c4, Ios.row$default(this.ui, "refresh", this.ui.getGREEN(), "Reload page", null, null, false, 0, new Function0<Unit>() { // from class: com.ghost.browser.DevTools$infoTab$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                MainActivity mainActivity;
                SheetHandle sheetHandle;
                Function0<Unit> close;
                mainActivity = DevTools.this.act;
                mainActivity.getWeb().reload();
                sheetHandle = DevTools.this.handle;
                if (sheetHandle == null || (close = sheetHandle.getClose()) == null) {
                    return;
                }
                close.invoke();
            }
        }, 64, null).getView(), 58);
        this.ui.addCard(b, c4);
    }
}
