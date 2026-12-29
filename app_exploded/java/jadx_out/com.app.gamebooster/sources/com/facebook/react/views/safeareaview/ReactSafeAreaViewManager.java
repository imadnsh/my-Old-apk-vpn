package com.facebook.react.views.safeareaview;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C11398iC1;
import p000.HB1;
import p000.IB1;
import p000.InterfaceC10675do2;
import p000.InterfaceC13159t02;
import p000.InterfaceC13840xA1;
import p000.JB1;
import p000.RK1;
import p000.S92;
import p000.Un2;
import p000.YJ0;

@InterfaceC13840xA1(name = ReactSafeAreaViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001 B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006!"}, m32050d2 = {"Lcom/facebook/react/views/safeareaview/ReactSafeAreaViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LHB1;", "", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "LS92;", "context", "createViewInstance", "(LS92;)LHB1;", "", "getName", "()Ljava/lang/String;", "LYJ0;", "createShadowNodeInstance", "()LYJ0;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", AdaptyUiEventListener.VIEW, "LiC1;", "props", "Lt02;", "stateWrapper", "updateState", "(LHB1;LiC1;Lt02;)Ljava/lang/Object;", "delegate", "LUn2;", "Companion", "IB1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ReactSafeAreaViewManager extends ViewGroupManager<HB1> implements InterfaceC10675do2 {
    public static final IB1 Companion = new IB1();
    public static final String REACT_CLASS = "RCTSafeAreaView";
    private final Un2 delegate;

    public ReactSafeAreaViewManager() {
        super(null, 1, null);
        this.delegate = new RK1(this, 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public Class<? extends YJ0> getShadowNodeClass() {
        return JB1.class;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.ViewManager
    public YJ0 createShadowNodeInstance() {
        return new JB1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public HB1 createViewInstance2(S92 context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new HB1(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(HB1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(props, "props");
        AbstractC10379bz0.m10865q(stateWrapper, "stateWrapper");
        view.setStateWrapper$ReactAndroid_release(stateWrapper);
        return null;
    }
}
