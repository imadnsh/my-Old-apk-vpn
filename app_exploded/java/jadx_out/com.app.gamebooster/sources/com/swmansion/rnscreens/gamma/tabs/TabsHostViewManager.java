package com.swmansion.rnscreens.gamma.tabs;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC1676ZI;
import p000.C0858Mp;
import p000.C11215h52;
import p000.C11704k52;
import p000.C11867l52;
import p000.C12030m52;
import p000.C12522p52;
import p000.C13069sV0;
import p000.C13174t52;
import p000.C7720n9;
import p000.GD0;
import p000.InterfaceC11027fx1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.QB1;
import p000.S92;
import p000.Un2;
import p000.ViewOnLayoutChangeListenerC11541j52;

@InterfaceC13840xA1(name = TabsHostViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0007\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001CB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001b\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010#\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0002H\u0014¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b&\u0010'J!\u0010(\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b(\u0010'J!\u0010*\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010%\u001a\u00020)H\u0017¢\u0006\u0004\b*\u0010+J!\u0010-\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010%\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J!\u0010/\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b1\u00100J!\u00102\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b2\u00100J!\u00103\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b3\u0010'J!\u00104\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b4\u0010'J!\u00105\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b5\u00100J!\u00106\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b6\u00100J\u001f\u00107\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010%\u001a\u00020,H\u0017¢\u0006\u0004\b7\u0010.J!\u00108\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b8\u0010'J!\u00109\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b9\u0010'J!\u0010:\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b:\u0010'J\u001f\u0010;\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\u0006\u0010%\u001a\u00020,H\u0017¢\u0006\u0004\b;\u0010.J!\u0010<\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b<\u0010'J!\u0010=\u001a\u00020\u00152\b\u0010\"\u001a\u0004\u0018\u00010\u00022\u0006\u0010%\u001a\u00020)H\u0017¢\u0006\u0004\b=\u0010+J!\u0010>\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0013H\u0017¢\u0006\u0004\b>\u0010'J!\u0010?\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b?\u00100R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006D"}, m32050d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabsHostViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lj52;", "Lfx1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)Lj52;", "LUn2;", "getDelegate", "()LUn2;", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "LTi2;", "addView", "(Lj52;Landroid/view/View;I)V", "removeView", "(Lj52;Landroid/view/View;)V", "removeViewAt", "(Lj52;I)V", "removeAllViews", "(Lj52;)V", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", AdaptyUiEventListener.VIEW, "addEventEmitters", "(LS92;Lj52;)V", "value", "setTabBarBackgroundColor", "(Lj52;Ljava/lang/Integer;)V", "setTabBarTintColor", "", "setTabBarItemTitleFontSize", "(Lj52;F)V", "", "setControlNavigationStateInJS", "(Lj52;Z)V", "setTabBarItemTitleFontFamily", "(Lj52;Ljava/lang/String;)V", "setTabBarItemTitleFontWeight", "setTabBarItemTitleFontStyle", "setTabBarItemTitleFontColor", "setTabBarItemIconColor", "setTabBarMinimizeBehavior", "setTabBarControllerMode", "setTabBarHidden", "setNativeContainerBackgroundColor", "setTabBarItemTitleFontColorActive", "setTabBarItemActiveIndicatorColor", "setTabBarItemActiveIndicatorEnabled", "setTabBarItemIconColorActive", "setTabBarItemTitleFontSizeActive", "setTabBarItemRippleColor", "setTabBarItemLabelVisibilityMode", "delegate", "LUn2;", "Companion", "m52", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class TabsHostViewManager extends ViewGroupManager<ViewOnLayoutChangeListenerC11541j52> implements InterfaceC11027fx1 {
    public static final C12030m52 Companion = new C12030m52();
    public static final String REACT_CLASS = "RNSTabsHost";
    private final Un2 delegate;

    public TabsHostViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 25);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10949fW0.m29439l0(AbstractC1676ZI.m8909I(C11867l52.f51359d));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // p000.InterfaceC11027fx1
    public void setTabBarControllerMode(ViewOnLayoutChangeListenerC11541j52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC11027fx1
    public void setTabBarMinimizeBehavior(ViewOnLayoutChangeListenerC11541j52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC11027fx1
    public void setTabBarTintColor(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 reactContext, ViewOnLayoutChangeListenerC11541j52 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.addEventEmitters(reactContext, (S92) view);
        if (view.getId() == -1) {
            throw new IllegalStateException("[RNScreens] TabsHost must have its tag set when registering event emitters");
        }
        S92 s92 = view.f49767a;
        int id = view.getId();
        AbstractC10379bz0.m10865q(s92, "reactContext");
        view.setEventEmitter$react_native_screens_release(new C11704k52(s92, id));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public ViewOnLayoutChangeListenerC11541j52 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new ViewOnLayoutChangeListenerC11541j52(reactContext);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public void removeAllViews(ViewOnLayoutChangeListenerC11541j52 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        ArrayList arrayList = parent.f49775i;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((C13174t52) it.next()).f57538a.setTabsScreenDelegate$react_native_screens_release(null);
        }
        arrayList.clear();
        C13069sV0 c13069sV0 = parent.f49768b;
        c13069sV0.m34259a();
        c13069sV0.m34260b();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(ViewOnLayoutChangeListenerC11541j52 parent, View child) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (!(child instanceof C12522p52)) {
            throw new IllegalArgumentException("[RNScreens] Attempt to detach child that is not of type javaClass");
        }
        C12522p52 c12522p52 = (C12522p52) child;
        boolean removeIf = parent.f49775i.removeIf(new QB1(new C11215h52(c12522p52, 0), 2));
        Boolean valueOf = Boolean.valueOf(removeIf);
        if (!removeIf) {
            valueOf = null;
        }
        if (valueOf != null) {
            c12522p52.setTabsScreenDelegate$react_native_screens_release(null);
            C13069sV0 c13069sV0 = parent.f49768b;
            c13069sV0.m34259a();
            c13069sV0.m34260b();
        }
    }

    @Override // p000.InterfaceC11027fx1
    public void setControlNavigationStateInJS(ViewOnLayoutChangeListenerC11541j52 view, boolean value) {
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "nativeContainerBackgroundColor")
    public void setNativeContainerBackgroundColor(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNativeContainerBackgroundColor(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarBackgroundColor")
    public void setTabBarBackgroundColor(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarBackgroundColor(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarHidden")
    public void setTabBarHidden(ViewOnLayoutChangeListenerC11541j52 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarHidden(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemActiveIndicatorColor")
    public void setTabBarItemActiveIndicatorColor(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemActiveIndicatorColor(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarItemActiveIndicatorEnabled")
    public void setTabBarItemActiveIndicatorEnabled(ViewOnLayoutChangeListenerC11541j52 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemActiveIndicatorEnabled(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemIconColor")
    public void setTabBarItemIconColor(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemIconColor(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemIconColorActive")
    public void setTabBarItemIconColorActive(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemIconColorActive(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarItemLabelVisibilityMode")
    public void setTabBarItemLabelVisibilityMode(ViewOnLayoutChangeListenerC11541j52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemLabelVisibilityMode(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemRippleColor")
    public void setTabBarItemRippleColor(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemRippleColor(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemTitleFontColor")
    public void setTabBarItemTitleFontColor(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemTitleFontColor(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemTitleFontColorActive")
    public void setTabBarItemTitleFontColorActive(ViewOnLayoutChangeListenerC11541j52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemTitleFontColorActive(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarItemTitleFontFamily")
    public void setTabBarItemTitleFontFamily(ViewOnLayoutChangeListenerC11541j52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemTitleFontFamily(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarItemTitleFontSize")
    public void setTabBarItemTitleFontSize(ViewOnLayoutChangeListenerC11541j52 view, float value) {
        if (view != null) {
            view.setTabBarItemTitleFontSize(Float.valueOf(value));
        }
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarItemTitleFontSizeActive")
    public void setTabBarItemTitleFontSizeActive(ViewOnLayoutChangeListenerC11541j52 view, float value) {
        if (view != null) {
            view.setTabBarItemTitleFontSizeActive(Float.valueOf(value));
        }
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarItemTitleFontStyle")
    public void setTabBarItemTitleFontStyle(ViewOnLayoutChangeListenerC11541j52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemTitleFontStyle(value);
    }

    @Override // p000.InterfaceC11027fx1
    @InterfaceC13680wB1(name = "tabBarItemTitleFontWeight")
    public void setTabBarItemTitleFontWeight(ViewOnLayoutChangeListenerC11541j52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemTitleFontWeight(value);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(ViewOnLayoutChangeListenerC11541j52 parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (child instanceof C12522p52) {
            C12522p52 c12522p52 = (C12522p52) child;
            C0858Mp c0858Mp = parent.f49771e;
            if (index < c0858Mp.getMaxItemCount()) {
                parent.f49775i.add(index, new C13174t52(c12522p52));
                c12522p52.setTabsScreenDelegate$react_native_screens_release(parent);
                C13069sV0 c13069sV0 = parent.f49768b;
                c13069sV0.m34259a();
                c13069sV0.m34260b();
                return;
            }
            throw new IllegalArgumentException(GD0.m2525g(index, "[RNScreens] Attempt to insert TabsScreen at index ", c0858Mp.getMaxItemCount(), "; BottomNavigationView supports at most ", " items").toString());
        }
        throw new IllegalArgumentException("[RNScreens] Attempt to attach child that is not of type javaClass");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(ViewOnLayoutChangeListenerC11541j52 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        ((C13174t52) parent.f49775i.remove(index)).f57538a.setTabsScreenDelegate$react_native_screens_release(null);
        C13069sV0 c13069sV0 = parent.f49768b;
        c13069sV0.m34259a();
        c13069sV0.m34260b();
    }
}
