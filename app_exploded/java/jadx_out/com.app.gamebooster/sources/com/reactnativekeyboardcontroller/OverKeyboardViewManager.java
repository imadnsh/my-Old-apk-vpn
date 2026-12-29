package com.reactnativekeyboardcontroller;

import android.view.View;
import android.view.WindowManager;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C11398iC1;
import p000.C9317Mh1;
import p000.C9371Nh1;
import p000.C9425Oh1;
import p000.C9533Qh1;
import p000.C9587Rh1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC9641Sh1;
import p000.S92;
import p000.Un2;
import p000.YJ0;

@Metadata(m32049d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010!\u001a\u00020 2\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R0\u0010(\u001a\u001e\u0012\f\u0012\n '*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n '*\u0004\u0018\u00010\u00000\u00000&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006*"}, m32050d2 = {"Lcom/reactnativekeyboardcontroller/OverKeyboardViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LNh1;", "LSh1;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)LNh1;", "LYJ0;", "createShadowNodeInstance", "()LYJ0;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", AdaptyUiEventListener.VIEW, "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LNh1;LiC1;Lt02;)Ljava/lang/Object;", "", "value", "LTi2;", "setVisible", "(LNh1;Z)V", "LRh1;", "manager", "LRh1;", "LQh1;", "kotlin.jvm.PlatformType", "mDelegate", "LQh1;", "react-native-keyboard-controller_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class OverKeyboardViewManager extends ViewGroupManager<C9371Nh1> implements InterfaceC9641Sh1 {
    private final C9533Qh1 mDelegate;
    private final C9587Rh1 manager;

    public OverKeyboardViewManager() {
        super(null, 1, null);
        this.manager = new C9587Rh1();
        this.mDelegate = new C9533Qh1(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: getDelegate */
    public Un2 getMDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OverKeyboardView";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<? extends YJ0> getShadowNodeClass() {
        return C9317Mh1.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public YJ0 createShadowNodeInstance() {
        return new C9317Mh1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C9371Nh1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.manager.getClass();
        return new C9371Nh1(context);
    }

    @Override // p000.InterfaceC9641Sh1
    @InterfaceC13680wB1(name = "visible")
    public void setVisible(C9371Nh1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        this.manager.getClass();
        if (value) {
            view.f10384b.addView(view.f10385c, new WindowManager.LayoutParams(-1, -1, 1000, IronSourceError.ERROR_NO_INTERNET_CONNECTION, -3));
        } else {
            C9425Oh1 c9425Oh1 = view.f10385c;
            if (c9425Oh1.f11057f) {
                view.f10384b.removeView(c9425Oh1);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C9371Nh1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        return null;
    }
}
