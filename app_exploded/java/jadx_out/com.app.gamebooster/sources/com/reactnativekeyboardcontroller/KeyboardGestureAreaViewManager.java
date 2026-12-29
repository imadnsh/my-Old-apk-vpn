package com.reactnativekeyboardcontroller;

import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.views.view.ReactViewManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.BG0;
import p000.C13854xG0;
import p000.C14178zG0;
import p000.InterfaceC13680wB1;
import p000.InterfaceC14016yG0;
import p000.S92;
import p000.TC1;
import p000.Un2;

@Metadata(m32049d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ!\u0010\u001c\u001a\u00020\u00142\b\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0013\u001a\u00020\u0019H\u0017¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00032\b\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0017¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R0\u0010#\u001a\u001e\u0012\f\u0012\n \"*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n \"*\u0004\u0018\u00010\u00000\u00000!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006%"}, m32050d2 = {"Lcom/reactnativekeyboardcontroller/KeyboardGestureAreaViewManager;", "Lcom/facebook/react/views/view/ReactViewManager;", "LyG0;", "LTC1;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "LzG0;", "createViewInstance", "(LS92;)LzG0;", AdaptyUiEventListener.VIEW, "", "value", "LTi2;", "setOffset", "(LTC1;D)V", "setInterpolator", "(LTC1;Ljava/lang/String;)V", "", "setShowOnSwipeUp", "(LTC1;Z)V", "setEnableSwipeToDismiss", "setTextInputNativeID", "LBG0;", "manager", "LBG0;", "LxG0;", "kotlin.jvm.PlatformType", "mDelegate", "LxG0;", "react-native-keyboard-controller_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class KeyboardGestureAreaViewManager extends ReactViewManager implements InterfaceC14016yG0 {
    private final BG0 manager = new BG0();
    private final C13854xG0 mDelegate = new C13854xG0(this);

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: getDelegate */
    public Un2 getMDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "KeyboardGestureArea";
    }

    @Override // p000.InterfaceC14016yG0
    @InterfaceC13680wB1(name = "textInputNativeID")
    public void setTextInputNativeID(TC1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC14016yG0
    @InterfaceC13680wB1(name = "enableSwipeToDismiss")
    public void setEnableSwipeToDismiss(TC1 view, boolean value) {
        BG0 bg0 = this.manager;
        AbstractC10379bz0.m10863o(view, "null cannot be cast to non-null type com.reactnativekeyboardcontroller.views.KeyboardGestureAreaReactViewGroup");
        bg0.getClass();
        ((C14178zG0) view).setScrollKeyboardOffScreenWhenVisible(value);
    }

    @Override // p000.InterfaceC14016yG0
    @InterfaceC13680wB1(name = "interpolator")
    public void setInterpolator(TC1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        BG0 bg0 = this.manager;
        C14178zG0 c14178zG0 = (C14178zG0) view;
        if (value == null) {
            value = "linear";
        }
        bg0.getClass();
        c14178zG0.setInterpolator(value);
    }

    @Override // p000.InterfaceC14016yG0
    @InterfaceC13680wB1(name = "offset")
    public void setOffset(TC1 view, double value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.manager.getClass();
        ((C14178zG0) view).setOffset(value);
    }

    @Override // p000.InterfaceC14016yG0
    @InterfaceC13680wB1(name = "showOnSwipeUp")
    public void setShowOnSwipeUp(TC1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.manager.getClass();
        ((C14178zG0) view).setScrollKeyboardOnScreenWhenNotVisible(value);
    }

    @Override // com.facebook.react.views.view.ReactViewManager, com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C14178zG0 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.manager.getClass();
        return new C14178zG0(context);
    }
}
