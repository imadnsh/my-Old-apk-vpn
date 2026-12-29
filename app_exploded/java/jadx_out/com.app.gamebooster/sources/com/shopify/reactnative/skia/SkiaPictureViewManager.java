package com.shopify.reactnative.skia;

import android.view.View;
import p000.DV1;
import p000.EV1;
import p000.InterfaceC13680wB1;
import p000.S92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class SkiaPictureViewManager extends SkiaBaseViewManager<SkiaPictureView> implements EV1 {
    protected DV1 mDelegate = new DV1(this);

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "SkiaPictureView";
    }

    @Override // p000.EV1
    public void setColorSpace(SkiaPictureView skiaPictureView, String str) {
    }

    @Override // p000.EV1
    @InterfaceC13680wB1(name = "debug")
    public /* bridge */ /* synthetic */ void setDebug(View view, boolean z) {
        super.setDebug((SkiaPictureViewManager) view, z);
    }

    @Override // p000.EV1
    @InterfaceC13680wB1(name = "highBitDepth")
    public /* bridge */ /* synthetic */ void setHighBitDepth(View view, boolean z) {
        super.setHighBitDepth((SkiaPictureViewManager) view, z);
    }

    @Override // p000.EV1
    @InterfaceC13680wB1(name = "opaque")
    public /* bridge */ /* synthetic */ void setOpaque(View view, boolean z) {
        super.setOpaque((SkiaPictureViewManager) view, z);
    }

    @Override // p000.EV1
    @InterfaceC13680wB1(name = "pointerEvents")
    public /* bridge */ /* synthetic */ void setPointerEvents(View view, String str) {
        super.setPointerEvents((SkiaPictureViewManager) view, str);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public DV1 getDelegate() {
        return this.mDelegate;
    }

    @Override // p000.EV1
    public void setAndroidWarmup(SkiaPictureView skiaPictureView, boolean z) {
        skiaPictureView.setAndroidWarmup(z);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    public SkiaPictureView createViewInstance(S92 s92) {
        return new SkiaPictureView(s92);
    }
}
