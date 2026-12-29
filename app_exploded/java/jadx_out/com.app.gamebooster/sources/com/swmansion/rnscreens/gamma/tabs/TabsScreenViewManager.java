package com.swmansion.rnscreens.gamma.tabs;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Map;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.AbstractC8978Ga2;
import p000.C11215h52;
import p000.C12193n52;
import p000.C12522p52;
import p000.C1257St;
import p000.C12848r52;
import p000.C13011s52;
import p000.C13337u52;
import p000.C7720n9;
import p000.C8688Ar0;
import p000.C9120Ir0;
import p000.C9174Jr0;
import p000.E12;
import p000.InterfaceC11190gx1;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;

@InterfaceC13840xA1(name = TabsScreenViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u001f\b\u0007\u0018\u0000 E2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001FB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\rH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ!\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010 \u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b \u0010!J#\u0010#\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b#\u0010$J#\u0010%\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b%\u0010!J#\u0010&\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b&\u0010$J#\u0010'\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b'\u0010!J\u001f\u0010)\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020(H\u0017¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b+\u0010!J!\u0010,\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b,\u0010!J!\u0010-\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b-\u0010!J\u001f\u0010.\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020(H\u0016¢\u0006\u0004\b.\u0010*J!\u0010/\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b/\u0010$J\u001f\u00100\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020(H\u0016¢\u0006\u0004\b0\u0010*J#\u00101\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b1\u0010!J#\u00102\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b2\u0010!J#\u00103\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b3\u0010!J#\u00104\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b4\u0010!J!\u00105\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b5\u0010!J!\u00106\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b6\u0010!J!\u00107\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u001dH\u0017¢\u0006\u0004\b7\u0010\u001fJ!\u00108\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b8\u0010!J!\u00109\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b9\u0010!J!\u0010:\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b:\u0010!J!\u0010;\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b;\u0010!J!\u0010<\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\"H\u0017¢\u0006\u0004\b<\u0010$R\u001a\u0010=\u001a\b\u0012\u0004\u0012\u00020\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R$\u0010?\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010D¨\u0006G"}, m32050d2 = {"Lcom/swmansion/rnscreens/gamma/tabs/TabsScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lp52;", "Lgx1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)Lp52;", "LUn2;", "getDelegate", "()LUn2;", "", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", AdaptyUiEventListener.VIEW, "LTi2;", "addEventEmitters", "(LS92;Lp52;)V", "Lcom/facebook/react/bridge/Dynamic;", "value", "setStandardAppearance", "(Lp52;Lcom/facebook/react/bridge/Dynamic;)V", "setScrollEdgeAppearance", "", "setTabBarItemBadgeBackgroundColor", "(Lp52;Ljava/lang/Integer;)V", "setIconType", "(Lp52;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setIconImageSource", "(Lp52;Lcom/facebook/react/bridge/ReadableMap;)V", "setIconResourceName", "setSelectedIconImageSource", "setSelectedIconResourceName", "", "setIsFocused", "(Lp52;Z)V", "setTabKey", "setBadgeValue", "setTitle", "setIsTitleUndefined", "setSpecialEffects", "setOverrideScrollViewContentInsetAdjustmentBehavior", "setBottomScrollEdgeEffect", "setLeftScrollEdgeEffect", "setRightScrollEdgeEffect", "setTopScrollEdgeEffect", "setTabBarItemTestID", "setTabBarItemAccessibilityLabel", "setTabBarItemBadgeTextColor", "setDrawableIconResourceName", "setOrientation", "setSystemItem", "setUserInterfaceStyle", "setImageIconResource", "delegate", "LUn2;", "context", "LS92;", "getContext", "()LS92;", "setContext", "(LS92;)V", "Companion", "u52", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class TabsScreenViewManager extends ViewGroupManager<C12522p52> implements InterfaceC11190gx1 {
    public static final C13337u52 Companion = new C13337u52();
    public static final String REACT_CLASS = "RNSTabsScreen";
    private S92 context;
    private final Un2 delegate;

    public TabsScreenViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 26);
    }

    public final S92 getContext() {
        return this.context;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10949fW0.m29439l0(AbstractC1676ZI.m8909I(C12848r52.f55938d), AbstractC1676ZI.m8909I(C12848r52.f55936b), AbstractC1676ZI.m8909I(C12848r52.f55939e), AbstractC1676ZI.m8909I(C12848r52.f55937c));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    public final void setContext(S92 s92) {
        this.context = s92;
    }

    @Override // p000.InterfaceC11190gx1
    public void setIsTitleUndefined(C12522p52 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC11190gx1
    public void setOrientation(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC11190gx1
    public void setOverrideScrollViewContentInsetAdjustmentBehavior(C12522p52 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC11190gx1
    public void setScrollEdgeAppearance(C12522p52 view, Dynamic value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(value, "value");
    }

    @Override // p000.InterfaceC11190gx1
    public void setStandardAppearance(C12522p52 view, Dynamic value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q(value, "value");
    }

    @Override // p000.InterfaceC11190gx1
    public void setSystemItem(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // p000.InterfaceC11190gx1
    public void setUserInterfaceStyle(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(S92 reactContext, C12522p52 view) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.addEventEmitters(reactContext, (S92) view);
        if (view.getId() == -1) {
            throw new IllegalStateException("[RNScreens] TabsScreen must have its tag set when registering event emitters");
        }
        S92 s92 = view.f54574a;
        int id = view.getId();
        AbstractC10379bz0.m10865q(s92, "reactContext");
        view.setEventEmitter$react_native_screens_release(new C13011s52(s92, id));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C12522p52 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new C12522p52(reactContext);
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "badgeValue")
    public void setBadgeValue(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setBadgeValue(value);
    }

    @Override // p000.InterfaceC11190gx1
    public void setBottomScrollEdgeEffect(C12522p52 view, String value) {
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "drawableIconResourceName")
    public void setDrawableIconResourceName(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setDrawableIconResourceName(value);
    }

    @Override // p000.InterfaceC11190gx1
    public void setIconImageSource(C12522p52 view, ReadableMap value) {
    }

    @Override // p000.InterfaceC11190gx1
    public void setIconResourceName(C12522p52 view, String value) {
    }

    @Override // p000.InterfaceC11190gx1
    public void setIconType(C12522p52 view, String value) {
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "imageIconResource")
    public void setImageIconResource(C12522p52 view, ReadableMap value) {
        Uri m34721l;
        String scheme;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        String string = value != null ? value.getString("uri") : null;
        if (string != null) {
            Context context = view.getContext();
            AbstractC10379bz0.m10864p(context, "getContext(...)");
            try {
                m34721l = Uri.parse(string);
                if (m34721l.getScheme() == null) {
                    m34721l = AbstractC13263th0.m34721l(context, string);
                }
            } catch (Exception unused) {
                m34721l = AbstractC13263th0.m34721l(context, string);
            }
            boolean z = false;
            if (m34721l != null && (scheme = m34721l.getScheme()) != null) {
                z = E12.m1735v0(scheme, "res", false);
            }
            if (z) {
                AbstractC10379bz0.m10862n(m34721l);
                String uri = m34721l.toString();
                AbstractC10379bz0.m10864p(uri, "toString(...)");
                m34721l = Uri.parse(E12.m1732s0(uri, "res:/", "android.resource://" + context.getPackageName() + "/"));
            }
            Uri uri2 = m34721l;
            if (uri2 == null) {
                return;
            }
            C11215h52 c11215h52 = new C11215h52(view, 1);
            C9120Ir0 m3917a = C9174Jr0.m3916d(uri2).m3917a();
            C8688Ar0 c8688Ar0 = C8688Ar0.f552p;
            AbstractC8978Ga2.m2708n(c8688Ar0, "ImagePipelineFactory was not initialized!");
            c8688Ar0.m328e().m35882a(m3917a, context, null, null, null).m34538k(new C12193n52(context, c11215h52, uri2), C1257St.f14184a);
        }
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "isFocused")
    public void setIsFocused(C12522p52 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        AbstractC10379bz0.m10865q("TabsScreen [" + view.getId() + "] setIsFocused " + value, "message");
        view.setFocusedTab(value);
    }

    @Override // p000.InterfaceC11190gx1
    public void setLeftScrollEdgeEffect(C12522p52 view, String value) {
    }

    @Override // p000.InterfaceC11190gx1
    public void setRightScrollEdgeEffect(C12522p52 view, String value) {
    }

    @Override // p000.InterfaceC11190gx1
    public void setSelectedIconImageSource(C12522p52 view, ReadableMap value) {
    }

    @Override // p000.InterfaceC11190gx1
    public void setSelectedIconResourceName(C12522p52 view, String value) {
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "specialEffects")
    public void setSpecialEffects(C12522p52 view, ReadableMap value) {
        boolean z;
        ReadableMap map;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        boolean z2 = true;
        if (!(value != null ? value.hasKey("repeatedTabSelection") : false) || (map = value.getMap("repeatedTabSelection")) == null) {
            z = true;
        } else {
            z = map.hasKey("scrollToTop") ? map.getBoolean("scrollToTop") : true;
            if (map.hasKey("popToRoot")) {
                z2 = map.getBoolean("popToRoot");
            }
        }
        view.setShouldUseRepeatedTabSelectionPopToRootSpecialEffect(z2);
        view.setShouldUseRepeatedTabSelectionScrollToTopSpecialEffect(z);
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "tabBarItemAccessibilityLabel")
    public void setTabBarItemAccessibilityLabel(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemAccessibilityLabel(value);
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemBadgeBackgroundColor")
    public void setTabBarItemBadgeBackgroundColor(C12522p52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemBadgeBackgroundColor(value);
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(customType = "Color", name = "tabBarItemBadgeTextColor")
    public void setTabBarItemBadgeTextColor(C12522p52 view, Integer value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemBadgeTextColor(value);
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "tabBarItemTestID")
    public void setTabBarItemTestID(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabBarItemTestID(value);
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = "tabKey")
    public void setTabKey(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabKey(value);
    }

    @Override // p000.InterfaceC11190gx1
    @InterfaceC13680wB1(name = C5126m4.i.f35925G0)
    public void setTitle(C12522p52 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setTabTitle(value);
    }

    @Override // p000.InterfaceC11190gx1
    public void setTopScrollEdgeEffect(C12522p52 view, String value) {
    }
}
