package com.shopify.reactnative.skia;

import com.facebook.react.views.view.ReactViewManager;
import p000.C13916xh1;
import p000.CV1;
import p000.EnumC9441Op1;
import p000.InterfaceC13680wB1;
import p000.TC1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class SkiaBaseViewManager<T extends CV1> extends ReactViewManager {
    @InterfaceC13680wB1(name = "debug")
    public void setDebug(T t, boolean z) {
        t.setDebugMode(z);
    }

    @InterfaceC13680wB1(name = "highBitDepth")
    public void setHighBitDepth(T t, boolean z) {
        t.setHighBitDepth(z);
    }

    @InterfaceC13680wB1(name = "opaque")
    public void setOpaque(T t, boolean z) {
        t.setOpaque(z);
    }

    @InterfaceC13680wB1(name = "pointerEvents")
    public void setPointerEvents(T t, String str) {
        EnumC9441Op1.f11158a.getClass();
        t.setPointerEvents(C13916xh1.m35825g(str));
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(TC1 tc1) {
        super.onDropViewInstance(tc1);
        CV1 cv1 = (CV1) tc1;
        cv1.getClass();
        if (RNSkiaModule.isModuleValid()) {
            cv1.unregisterView();
        }
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setNativeId(TC1 tc1, String str) {
        super.setNativeId((SkiaBaseViewManager<T>) tc1, str);
        ((CV1) tc1).registerView(Integer.parseInt(str));
    }
}
