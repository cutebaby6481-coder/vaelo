package com.ghost.browser;

/* Page script: replaces the native <select> dropdown with a call into the app (runs before the spoof script). */
final class SelectJs {
    static final String JS = "(function(){try{if(location.hostname==='appassets.androidplatform.net')return;var B=window.GhostBridge;if(!B||!B.openSelect)return;"
            + "var active=null;"
            + "function opts(sel){var g=[],cur=null;for(var i=0;i<sel.children.length;i++){var n=sel.children[i];"
            + "if(n.tagName==='OPTGROUP'){var items=[];for(var j=0;j<n.children.length;j++){var o=n.children[j];if(o.tagName!=='OPTION')continue;var idx=o.index;items.push({i:idx,t:o.text,d:!!o.disabled,s:!!o.selected});if(o.selected)cur=idx}g.push({g:n.label||'',items:items})}"
            + "else if(n.tagName==='OPTION'){var idx=n.index;g.push({g:null,items:[{i:idx,t:n.text,d:!!n.disabled,s:!!n.selected}]});if(n.selected)cur=idx}}return{groups:g,cur:cur,multiple:!!sel.multiple}}"
            + "function openFor(sel){active=sel;var d=opts(sel);B.openSelect(JSON.stringify(d))}"
            + "function block(e){if(e.target&&e.target.tagName==='SELECT'&&!e.target.disabled){e.preventDefault();e.stopPropagation();if(e.type==='mousedown'||e.type==='pointerdown')openFor(e.target)}}"
            + "document.addEventListener('pointerdown',block,true);document.addEventListener('mousedown',block,true);document.addEventListener('click',block,true);"
            + "document.addEventListener('keydown',function(e){if(e.target&&e.target.tagName==='SELECT'&&(e.key==='Enter'||e.key===' ')){e.preventDefault();e.stopPropagation();openFor(e.target)}},true);"
            + "window.__ghostSelectPick=function(idx,isMulti,toggle){if(!active)return;if(isMulti){if(toggle){var o=active.options[idx];if(o)o.selected=!o.selected}}else{active.selectedIndex=idx}"
            + "active.dispatchEvent(new Event('input',{bubbles:true}));active.dispatchEvent(new Event('change',{bubbles:true}));if(!isMulti)active=null};"
            + "window.__ghostSelectClose=function(){active=null}"
            + "}catch(e){}})()";

    private SelectJs() {
    }
}
