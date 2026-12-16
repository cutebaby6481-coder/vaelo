package com.ghost.browser;

/* Page script: intercepts input[type=color] so the app can show its own color picker. */
final class ColorJs {
    static final String JS = "(function(){try{if(location.hostname==='appassets.androidplatform.net')return;var B=window.GhostBridge;if(!B||!B.openColor)return;var active=null;"
            + "function isOne(e){return e&&e.tagName==='INPUT'&&(e.type||'').toLowerCase()==='color'}"
            + "function open(e){active=e;B.openColor(JSON.stringify({value:e.value||'#000000'}))}"
            + "function block(e){if(!isOne(e.target)||e.target.disabled)return;e.preventDefault();e.stopPropagation();if(e.type==='mousedown'||e.type==='pointerdown')open(e.target)}"
            + "document.addEventListener('pointerdown',block,true);document.addEventListener('mousedown',block,true);document.addEventListener('click',block,true);document.addEventListener('focus',function(e){if(isOne(e.target))e.target.blur()},true);"
            + "window.__ghostColorSet=function(v){if(!active)return;var ds=Object.getOwnPropertyDescriptor(Object.getPrototypeOf(active),'value');if(ds&&ds.set)ds.set.call(active,v);else active.value=v;active.dispatchEvent(new Event('input',{bubbles:true}));active.dispatchEvent(new Event('change',{bubbles:true}));active=null};"
            + "window.__ghostColorClose=function(){active=null}"
            + "}catch(e){}})()";

    private ColorJs() {
    }
}
