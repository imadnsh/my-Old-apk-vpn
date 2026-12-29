package com.facebook.react.views.unimplementedview;

import android.view.View;
import android.widget.LinearLayout;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C1634Yf;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.NC1;
import p000.OC1;
import p000.Qi2;
import p000.RK1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = ReactUnimplementedViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 \u00172\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m32050d2 = {"Lcom/facebook/react/views/unimplementedview/ReactUnimplementedViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LNC1;", "LQi2;", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LNC1;", "", "getName", "()Ljava/lang/String;", AdaptyUiEventListener.VIEW, "name", "LTi2;", "setName", "(LNC1;Ljava/lang/String;)V", "delegate", "LUn2;", "Companion", "OC1", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ReactUnimplementedViewManager extends ViewGroupManager<NC1> implements Qi2 {
    public static final OC1 Companion = new OC1();
    public static final String REACT_CLASS = "UnimplementedNativeView";
    private final Un2 delegate;

    public ReactUnimplementedViewManager() {
        super(null, 1, null);
        this.delegate = new RK1(this, 1);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public NC1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        NC1 nc1 = new NC1(reactContext);
        C1634Yf c1634Yf = new C1634Yf(reactContext, null);
        c1634Yf.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
        c1634Yf.setGravity(17);
        c1634Yf.setTextColor(-1);
        c1634Yf.setText("");
        nc1.setGravity(1);
        nc1.setOrientation(1);
        nc1.addView(c1634Yf);
        return nc1;
    }

    @Override // p000.Qi2
    @InterfaceC13680wB1(name = "name")
    public void setName(NC1 view, String name) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (name == null) {
            name = "<null component name>";
        }
        view.setName$ReactAndroid_release(name);
    }
}
