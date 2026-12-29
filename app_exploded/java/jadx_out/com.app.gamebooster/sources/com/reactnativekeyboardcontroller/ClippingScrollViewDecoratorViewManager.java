package com.reactnativekeyboardcontroller;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C8470xy;
import p000.C8538yy;
import p000.C8603zy;
import p000.InterfaceC0064Ay;
import p000.S92;
import p000.Un2;

@Metadata(m32049d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0018\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0012\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR0\u0010\u001f\u001a\u001e\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u00020\u0002\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u00000\u00000\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006!"}, m32050d2 = {"Lcom/reactnativekeyboardcontroller/ClippingScrollViewDecoratorViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lxy;", "LAy;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "context", "createViewInstance", "(LS92;)Lxy;", AdaptyUiEventListener.VIEW, "", "value", "LTi2;", "setContentInsetBottom", "(Lxy;D)V", "setContentInsetTop", "", "setApplyWorkaroundForContentInsetHitTestBug", "(Lxy;Z)V", "Lzy;", "manager", "Lzy;", "Lyy;", "kotlin.jvm.PlatformType", "mDelegate", "Lyy;", "react-native-keyboard-controller_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ClippingScrollViewDecoratorViewManager extends ViewGroupManager<C8470xy> implements InterfaceC0064Ay {
    private final C8538yy mDelegate;
    private final C8603zy manager;

    public ClippingScrollViewDecoratorViewManager() {
        super(null, 1, null);
        this.manager = new C8603zy();
        this.mDelegate = new C8538yy(this);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.mDelegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "ClippingScrollViewDecoratorView";
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C8470xy createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.manager.getClass();
        return new C8470xy(context);
    }

    @Override // p000.InterfaceC0064Ay
    public void setApplyWorkaroundForContentInsetHitTestBug(C8470xy view, boolean value) {
        if (view != null) {
            view.setApplyWorkaroundForContentInsetHitTestBug(value);
        }
    }

    @Override // p000.InterfaceC0064Ay
    public void setContentInsetBottom(C8470xy view, double value) {
        if (view != null) {
            view.setContentInsetBottom(value);
        }
    }

    @Override // p000.InterfaceC0064Ay
    public void setContentInsetTop(C8470xy view, double value) {
        if (view != null) {
            view.setContentInsetTop(value);
        }
    }
}
