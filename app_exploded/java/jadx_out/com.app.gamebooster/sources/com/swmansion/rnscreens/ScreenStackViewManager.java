package com.swmansion.rnscreens;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C11584jN1;
import p000.C12401oN1;
import p000.C7720n9;
import p000.DM1;
import p000.InterfaceC10538cx1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.SM1;
import p000.Un2;
import p000.WM1;
import p000.YJ0;

@InterfaceC13840xA1(name = ScreenStackViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u0000 52\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u00016B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\u0005J\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020,0+H\u0016¢\u0006\u0004\b-\u0010.J!\u00101\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010\u00022\u0006\u00100\u001a\u00020%H\u0016¢\u0006\u0004\b1\u00102R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, m32050d2 = {"Lcom/swmansion/rnscreens/ScreenStackViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LWM1;", "Lcx1;", "<init>", "()V", "LDM1;", "screen", "LTi2;", "prepareOutTransition", "(LDM1;)V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LWM1;", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "addView", "(LWM1;Landroid/view/View;I)V", "removeViewAt", "(LWM1;I)V", "invalidate", "getChildCount", "(LWM1;)I", "getChildAt", "(LWM1;I)Landroid/view/View;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "LYJ0;", "createShadowNodeInstance", "(Lcom/facebook/react/bridge/ReactApplicationContext;)LYJ0;", "", "needsCustomLayoutForChildren", "()Z", "LUn2;", "getDelegate", "()LUn2;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", AdaptyUiEventListener.VIEW, "value", "setIosPreventReattachmentOfDismissedScreens", "(LWM1;Z)V", "delegate", "LUn2;", "Companion", "jN1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ScreenStackViewManager extends ViewGroupManager<WM1> implements InterfaceC10538cx1 {
    public static final C11584jN1 Companion = new C11584jN1();
    public static final String REACT_CLASS = "RNSScreenStack";
    private final Un2 delegate;

    public ScreenStackViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 21);
    }

    private final void prepareOutTransition(DM1 screen) {
        if (screen == null || screen.f2618q) {
            return;
        }
        screen.f2618q = true;
        screen.m1508g(screen);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10949fW0.m29439l0(new Pair("topFinishTransitioning", AbstractC10949fW0.m29439l0(new Pair("registrationName", "onFinishTransitioning"))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        super.invalidate();
        ConcurrentHashMap concurrentHashMap = NativeProxy.f41324a;
        NativeProxy.f41324a.clear();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12961rp0
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public YJ0 createShadowNodeInstance(ReactApplicationContext context) {
        AbstractC10379bz0.m10865q(context, "context");
        return new C12401oN1(context);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public WM1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new WM1(reactContext);
    }

    @Override // p000.InterfaceC10538cx1
    public void setIosPreventReattachmentOfDismissedScreens(WM1 view, boolean value) {
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(WM1 parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (child instanceof DM1) {
            ConcurrentHashMap concurrentHashMap = NativeProxy.f41324a;
            DM1 dm1 = (DM1) child;
            NativeProxy.f41324a.put(Integer.valueOf(dm1.getId()), new WeakReference(dm1));
            SM1 mo3069a = parent.mo3069a(dm1);
            dm1.setFragmentWrapper(mo3069a);
            parent.f5670a.add(index, mo3069a);
            dm1.setContainer(parent);
            parent.m3073e();
            return;
        }
        throw new IllegalArgumentException("Attempt attach child that is not of type Screen");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(WM1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return ((SM1) parent.f5670a.get(index)).getScreen();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(WM1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return parent.getScreenCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(WM1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        DM1 screen = ((SM1) parent.f5670a.get(index)).getScreen();
        prepareOutTransition(screen);
        parent.mo3077i(index);
        ConcurrentHashMap concurrentHashMap = NativeProxy.f41324a;
        NativeProxy.f41324a.remove(Integer.valueOf(screen.getId()));
    }
}
