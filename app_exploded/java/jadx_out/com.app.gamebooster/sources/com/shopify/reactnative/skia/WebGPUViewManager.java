package com.shopify.reactnative.skia;

import com.facebook.react.views.view.ReactViewManager;
import com.ironsource.C5126m4;
import p000.HV1;
import p000.IV1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.TC1;

@InterfaceC13840xA1(name = WebGPUViewManager.NAME)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class WebGPUViewManager extends ReactViewManager implements IV1 {
    public static final String NAME = "SkiaWebGPUView";
    protected HV1 mDelegate = new HV1(this);

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public HV1 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(TC1 tc1) {
        super.onDropViewInstance(tc1);
        ((WebGPUView) tc1).destroy();
    }

    @Override // p000.IV1
    @InterfaceC13680wB1(name = "contextId")
    public void setContextId(WebGPUView webGPUView, int i) {
        webGPUView.setContextId(i);
    }

    @Override // p000.IV1
    @InterfaceC13680wB1(name = C5126m4.i.f35950W)
    public void setTransparent(WebGPUView webGPUView, boolean z) {
        webGPUView.setTransparent(z);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public WebGPUView createViewInstance(S92 s92) {
        WebGPUView webGPUView = new WebGPUView(s92);
        webGPUView.f41252b = false;
        webGPUView.f41253c = null;
        return webGPUView;
    }
}
