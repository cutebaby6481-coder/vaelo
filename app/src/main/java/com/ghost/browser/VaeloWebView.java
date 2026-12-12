package com.ghost.browser;

import android.content.Context;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.WebView;

/* A WebView that does not open the phone keyboard while the Vaelo keyboard is in use. */
final class VaeloWebView extends WebView {
    VaeloWebView(Context ctx) {
        super(ctx);
    }

    private boolean useVaelo() {
        return Kb.enabled && !Kb.systemMode;
    }

    @Override
    public boolean onCheckIsTextEditor() {
        return !useVaelo() && super.onCheckIsTextEditor();
    }

    @Override
    public InputConnection onCreateInputConnection(EditorInfo outAttrs) {
        if (useVaelo()) {
            return null;
        }
        return super.onCreateInputConnection(outAttrs);
    }
}
