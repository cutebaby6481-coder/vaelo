package com.ghost.browser;

/* Page script: long-press on an image or video reports it to the app (runs before the spoof script). */
final class MediaJs {
    static final String JS = "(function(){try{if(location.hostname==='appassets.androidplatform.net')return;var B=window.GhostBridge;if(!B||!B.media)return;"
            + "function abs(u){try{return new URL(u,document.baseURI).href}catch(e){return u}}"
            + "function bg(el){try{var b=getComputedStyle(el).backgroundImage;var m=/url\\([\"']?(.*?)[\"']?\\)/.exec(b);return m?m[1]:''}catch(e){return ''}}"
            + "function pick(x,y){var st=document.elementsFromPoint(x,y);for(var i=0;i<st.length;i++){var e=st[i],t=e.tagName;"
            + "if(t==='VIDEO'){var s=e.currentSrc||e.src||'';if(!s){var so=e.querySelector('source');s=so?so.src:''}return{type:'video',url:s?abs(s):'',poster:e.poster?abs(e.poster):''}}"
            + "if(t==='IMG'){var u=e.currentSrc||e.src;if(u)return{type:'image',url:abs(u)}}"
            + "if(t==='A'&&/\\.(mp4|webm|mkv|mov|m4v)(\\?|$)/i.test(e.href||''))return{type:'video',url:e.href,poster:''};"
            + "var b=bg(e);if(b&&b!=='none'&&e.getBoundingClientRect().width>40)return{type:'image',url:abs(b)}}return null}"
            + "addEventListener('contextmenu',function(ev){try{var r=pick(ev.clientX,ev.clientY);if(!r)return;r.page=location.href;r.title=document.title||'';"
            + "ev.preventDefault();ev.stopImmediatePropagation();B.media(JSON.stringify(r))}catch(e){}},true)}catch(e){}})()";

    private MediaJs() {
    }
}
