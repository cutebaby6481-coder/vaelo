package com.ghost.browser;

/* Page script: intercepts date, time and datetime-local inputs so the app can show its own picker. */
final class DateTimeJs {
    static final String JS = "(function(){try{if(location.hostname==='appassets.androidplatform.net')return;var B=window.GhostBridge;if(!B||!B.openDateTime)return;"
            + "var TY={date:1,time:1,'datetime-local':1};var active=null;"
            + "function isOne(e){return e&&e.tagName==='INPUT'&&TY[(e.type||'').toLowerCase()]}"
            + "function open(e){active=e;B.openDateTime(JSON.stringify({type:e.type.toLowerCase(),value:e.value||'',min:e.min||'',max:e.max||''}))}"
            + "function block(e){if(!isOne(e.target)||e.target.disabled||e.target.readOnly)return;e.preventDefault();e.stopPropagation();if(e.type==='mousedown'||e.type==='pointerdown')open(e.target)}"
            + "document.addEventListener('pointerdown',block,true);document.addEventListener('mousedown',block,true);document.addEventListener('click',block,true);document.addEventListener('focus',function(e){if(isOne(e.target))e.target.blur()},true);"
            + "document.addEventListener('keydown',function(e){if(isOne(e.target)&&(e.key==='Enter'||e.key===' ')){e.preventDefault();e.stopPropagation();open(e.target)}},true);"
            + "window.__ghostDtSet=function(v){if(!active)return;var ds=Object.getOwnPropertyDescriptor(Object.getPrototypeOf(active),'value');if(ds&&ds.set)ds.set.call(active,v);else active.value=v;active.dispatchEvent(new Event('input',{bubbles:true}));active.dispatchEvent(new Event('change',{bubbles:true}));active=null};"
            + "window.__ghostDtClose=function(){active=null}"
            + "}catch(e){}})()";

    private DateTimeJs() {
    }
}
