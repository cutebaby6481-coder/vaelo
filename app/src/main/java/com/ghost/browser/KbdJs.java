package com.ghost.browser;

/* Page script: tells the app when a text box gets or loses focus (runs before the spoof script). */
final class KbdJs {
    static final String JS = "(function(){try{var B=window.GhostBridge;if(!B||!B.kbd)return;"
            + "function ty(e){if(!e||!e.tagName)return '';var t=e.tagName;if(t==='TEXTAREA')return 'text';"
            + "if(t==='INPUT'){var y=(e.type||'text').toLowerCase();if(/^(button|submit|reset|checkbox|radio|file|image|range|color|hidden|date|time|datetime-local|month|week)$/.test(y))return '';return y}"
            + "if(e.isContentEditable)return 'rich';return ''}"
            + "function info(e){var y=ty(e),m=(e.inputMode||'').toLowerCase();if(y==='text'||y==='rich'){if(m==='numeric'||m==='decimal'||m==='tel')y='number';else if(m==='email')y='email';else if(m==='url')y='url'}return y}"
            + "addEventListener('focusin',function(ev){var e=ev.target;if(!ty(e))return;B.kbd(1,info(e),e.getAttribute('enterkeyhint')||'',e.getAttribute('autocapitalize')||'')},true);"
            + "addEventListener('focusout',function(){setTimeout(function(){var a=document.activeElement;while(a&&a.shadowRoot&&a.shadowRoot.activeElement)a=a.shadowRoot.activeElement;if(!ty(a))B.kbd(0,'','','')},90)},true)"
            + "}catch(e){}})()";

    private KbdJs() {
    }
}
