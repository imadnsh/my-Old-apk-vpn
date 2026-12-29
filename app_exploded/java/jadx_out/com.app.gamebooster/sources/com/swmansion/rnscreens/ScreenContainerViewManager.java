package com.swmansion.rnscreens;

import android.view.View;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12401oN1;
import p000.C7720n9;
import p000.DM1;
import p000.HM1;
import p000.IM1;
import p000.InterfaceC10675do2;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.SM1;
import p000.Un2;
import p000.YJ0;

@InterfaceC13840xA1(name = ScreenContainerViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u0000 *2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001+B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, m32050d2 = {"Lcom/swmansion/rnscreens/ScreenContainerViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LHM1;", "", "<init>", "()V", "LUn2;", "getDelegate", "()LUn2;", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LHM1;", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "LTi2;", "addView", "(LHM1;Landroid/view/View;I)V", "removeViewAt", "(LHM1;I)V", "removeAllViews", "(LHM1;)V", "getChildCount", "(LHM1;)I", "getChildAt", "(LHM1;I)Landroid/view/View;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "LYJ0;", "createShadowNodeInstance", "(Lcom/facebook/react/bridge/ReactApplicationContext;)LYJ0;", "", "needsCustomLayoutForChildren", "()Z", "delegate", "LUn2;", "Companion", "IM1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class ScreenContainerViewManager extends ViewGroupManager<HM1> implements InterfaceC10675do2 {
    public static final IM1 Companion = new IM1();
    public static final String REACT_CLASS = "RNSScreenContainer";
    private final Un2 delegate;

    public ScreenContainerViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 15);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public YJ0 createShadowNodeInstance(ReactApplicationContext context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C12401oN1(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public HM1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new HM1(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public void removeAllViews(HM1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        parent.mo3076h();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(HM1 parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (child instanceof DM1) {
            DM1 dm1 = (DM1) child;
            SM1 mo3069a = parent.mo3069a(dm1);
            dm1.setFragmentWrapper(mo3069a);
            parent.f5670a.add(index, mo3069a);
            dm1.setContainer(parent);
            parent.m3073e();
            return;
        }
        throw new IllegalArgumentException("Attempt attach child that is not of type RNScreens");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(HM1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return ((SM1) parent.f5670a.get(index)).getScreen();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(HM1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return parent.getScreenCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(HM1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        parent.mo3077i(index);
    }
}
