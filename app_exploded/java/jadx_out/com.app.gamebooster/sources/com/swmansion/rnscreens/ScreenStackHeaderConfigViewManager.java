package com.swmansion.rnscreens;

import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.C10442cN1;
import p000.C10606dN1;
import p000.C10769eN1;
import p000.C11258hN1;
import p000.C11398iC1;
import p000.C7720n9;
import p000.InterfaceC10211ax1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.S92;
import p000.Un2;
import p000.YJ0;

@InterfaceC13840xA1(name = ScreenStackHeaderConfigViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 o2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001pB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001a\u001a\u00020\u00022\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00172\b\b\u0001\u0010\u001a\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b$\u0010#J\u001f\u0010%\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010)\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u0002H\u0014¢\u0006\u0004\b.\u0010#J!\u00101\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\b\u00100\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b1\u00102J!\u00104\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b4\u00102J\u001f\u00106\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u0015H\u0017¢\u0006\u0004\b6\u0010&J!\u00108\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\b\u00107\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b8\u00102J!\u0010:\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b:\u0010;J!\u0010=\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\b\u0010<\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b=\u0010;J\u001f\u0010?\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\u0006\u0010>\u001a\u00020+H\u0017¢\u0006\u0004\b?\u0010@J\u001f\u0010B\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\u0006\u0010A\u001a\u00020+H\u0017¢\u0006\u0004\bB\u0010@J\u001f\u0010D\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\u0006\u0010C\u001a\u00020+H\u0017¢\u0006\u0004\bD\u0010@J!\u0010F\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\bF\u0010;J\u001f\u0010H\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\u0006\u0010G\u001a\u00020+H\u0017¢\u0006\u0004\bH\u0010@J\u001f\u0010J\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\u0006\u0010I\u001a\u00020+H\u0017¢\u0006\u0004\bJ\u0010@J\u001f\u0010L\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\u0006\u0010K\u001a\u00020+H\u0017¢\u0006\u0004\bL\u0010@J!\u0010N\u001a\u00020\u00172\u0006\u0010/\u001a\u00020\u00022\b\u0010M\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\bN\u00102J!\u0010P\u001a\u00020\u00172\b\u0010/\u001a\u0004\u0018\u00010\u00022\u0006\u0010O\u001a\u00020+H\u0016¢\u0006\u0004\bP\u0010@J\u001b\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u001f0QH\u0016¢\u0006\u0004\bR\u0010SJ\u0015\u0010U\u001a\b\u0012\u0004\u0012\u00020\u00020TH\u0014¢\u0006\u0004\bU\u0010VJ#\u0010W\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bW\u00102J#\u0010X\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bX\u00102J!\u0010Y\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010O\u001a\u00020\u0015H\u0016¢\u0006\u0004\bY\u0010&J!\u0010Z\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010O\u001a\u00020+H\u0016¢\u0006\u0004\bZ\u0010@J!\u0010[\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010O\u001a\u00020+H\u0016¢\u0006\u0004\b[\u0010@J#\u0010\\\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\\\u00102J!\u0010]\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010O\u001a\u00020\u0015H\u0016¢\u0006\u0004\b]\u0010&J#\u0010^\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b^\u00102J#\u0010_\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b_\u0010;J!\u0010`\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010O\u001a\u00020+H\u0016¢\u0006\u0004\b`\u0010@J#\u0010a\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\ba\u0010;J!\u0010b\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\u0006\u0010O\u001a\u00020+H\u0016¢\u0006\u0004\bb\u0010@J#\u0010c\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bc\u00102J#\u0010d\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bd\u00102J#\u0010f\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bf\u0010gJ#\u0010h\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bh\u0010gJ#\u0010i\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u00022\b\u0010O\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bi\u00102J\u0017\u0010k\u001a\u00020\u00172\u0006\u0010j\u001a\u00020\u0006H\u0002¢\u0006\u0004\bk\u0010lR\u001a\u0010m\u001a\b\u0012\u0004\u0012\u00020\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010n¨\u0006q"}, m32050d2 = {"Lcom/swmansion/rnscreens/ScreenStackHeaderConfigViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LcN1;", "Lax1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LcN1;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "context", "LYJ0;", "createShadowNodeInstance", "(Lcom/facebook/react/bridge/ReactApplicationContext;)LYJ0;", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "LTi2;", "addView", "(LcN1;Landroid/view/View;I)V", AdaptyUiEventListener.VIEW, "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LcN1;LiC1;Lt02;)Ljava/lang/Object;", "onDropViewInstance", "(LcN1;)V", "removeAllViews", "removeViewAt", "(LcN1;I)V", "getChildCount", "(LcN1;)I", "getChildAt", "(LcN1;I)Landroid/view/View;", "", "needsCustomLayoutForChildren", "()Z", "onAfterUpdateTransaction", "config", C5126m4.i.f35925G0, "setTitle", "(LcN1;Ljava/lang/String;)V", "titleFontFamily", "setTitleFontFamily", "titleFontSize", "setTitleFontSize", "titleFontWeight", "setTitleFontWeight", "titleColor", "setTitleColor", "(LcN1;Ljava/lang/Integer;)V", "backgroundColor", "setBackgroundColor", "hideShadow", "setHideShadow", "(LcN1;Z)V", "hideBackButton", "setHideBackButton", "topInsetEnabled", "setTopInsetEnabled", C5126m4.i.f35949V, "setColor", "hidden", "setHidden", "translucent", "setTranslucent", "backButtonInCustomView", "setBackButtonInCustomView", "direction", "setDirection", "value", "setSynchronousShadowStateUpdatesEnabled", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "LUn2;", "getDelegate", "()LUn2;", "setBackTitle", "setBackTitleFontFamily", "setBackTitleFontSize", "setBackTitleVisible", "setLargeTitle", "setLargeTitleFontFamily", "setLargeTitleFontSize", "setLargeTitleFontWeight", "setLargeTitleBackgroundColor", "setLargeTitleHideShadow", "setLargeTitleColor", "setDisableBackButtonMenu", "setBackButtonDisplayMode", "setBlurEffect", "Lcom/facebook/react/bridge/ReadableArray;", "setHeaderLeftBarButtonItems", "(LcN1;Lcom/facebook/react/bridge/ReadableArray;)V", "setHeaderRightBarButtonItems", "setUserInterfaceStyle", "propName", "logNotAvailable", "(Ljava/lang/String;)V", "delegate", "LUn2;", "Companion", "eN1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class ScreenStackHeaderConfigViewManager extends ViewGroupManager<C10442cN1> implements InterfaceC10211ax1 {
    public static final C10769eN1 Companion = new C10769eN1();
    public static final String REACT_CLASS = "RNSScreenStackHeaderConfig";
    private final Un2 delegate;

    public ScreenStackHeaderConfigViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 19);
    }

    private final void logNotAvailable(String propName) {
        AbstractC6925S.m30769z("[RNScreens]", propName + " prop is not available on Android");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Un2 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return AbstractC10949fW0.m29436i0(new Pair("topAttached", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onAttached"))), new Pair("topDetached", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onDetached"))));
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
        return new C10606dN1();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    /* renamed from: createViewInstance */
    public C10442cN1 createViewInstance2(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new C10442cN1(reactContext);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C10442cN1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        super.onAfterUpdateTransaction((ScreenStackHeaderConfigViewManager) parent);
        parent.m11029d();
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(C10442cN1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.f22467t = true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, p000.InterfaceC12798qp0
    public void removeAllViews(C10442cN1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        parent.f22454g.clear();
        parent.m11027b();
    }

    @Override // p000.InterfaceC10211ax1
    public void setBackButtonDisplayMode(C10442cN1 view, String value) {
        logNotAvailable("backButtonDisplayMode");
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "backButtonInCustomView")
    public void setBackButtonInCustomView(C10442cN1 config, boolean backButtonInCustomView) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setBackButtonInCustomView(backButtonInCustomView);
    }

    @Override // p000.InterfaceC10211ax1
    public void setBackTitle(C10442cN1 view, String value) {
        logNotAvailable("backTitle");
    }

    @Override // p000.InterfaceC10211ax1
    public void setBackTitleFontFamily(C10442cN1 view, String value) {
        logNotAvailable("backTitleFontFamily");
    }

    @Override // p000.InterfaceC10211ax1
    public void setBackTitleFontSize(C10442cN1 view, int value) {
        logNotAvailable("backTitleFontSize");
    }

    @Override // p000.InterfaceC10211ax1
    public void setBackTitleVisible(C10442cN1 view, boolean value) {
        logNotAvailable("backTitleVisible");
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(customType = "Color", name = "backgroundColor")
    public void setBackgroundColor(C10442cN1 config, Integer backgroundColor) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setBackgroundColor(backgroundColor);
    }

    @Override // p000.InterfaceC10211ax1
    public void setBlurEffect(C10442cN1 view, String value) {
        logNotAvailable("blurEffect");
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(customType = "Color", name = C5126m4.i.f35949V)
    public void setColor(C10442cN1 config, Integer color) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setTintColor(color != null ? color.intValue() : 0);
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "direction")
    public void setDirection(C10442cN1 config, String direction) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setDirection(direction);
    }

    @Override // p000.InterfaceC10211ax1
    public void setDisableBackButtonMenu(C10442cN1 view, boolean value) {
        logNotAvailable("disableBackButtonMenu");
    }

    @Override // p000.InterfaceC10211ax1
    public void setHeaderLeftBarButtonItems(C10442cN1 view, ReadableArray value) {
        logNotAvailable("headerLeftBarButtonItems");
    }

    @Override // p000.InterfaceC10211ax1
    public void setHeaderRightBarButtonItems(C10442cN1 view, ReadableArray value) {
        logNotAvailable("headerRightBarButtonItems");
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "hidden")
    public void setHidden(C10442cN1 config, boolean hidden) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setHidden(hidden);
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "hideBackButton")
    public void setHideBackButton(C10442cN1 config, boolean hideBackButton) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setHideBackButton(hideBackButton);
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "hideShadow")
    public void setHideShadow(C10442cN1 config, boolean hideShadow) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setHideShadow(hideShadow);
    }

    @Override // p000.InterfaceC10211ax1
    public void setLargeTitle(C10442cN1 view, boolean value) {
        logNotAvailable("largeTitle");
    }

    @Override // p000.InterfaceC10211ax1
    public void setLargeTitleBackgroundColor(C10442cN1 view, Integer value) {
        logNotAvailable("largeTitleBackgroundColor");
    }

    @Override // p000.InterfaceC10211ax1
    public void setLargeTitleColor(C10442cN1 view, Integer value) {
        logNotAvailable("largeTitleColor");
    }

    @Override // p000.InterfaceC10211ax1
    public void setLargeTitleFontFamily(C10442cN1 view, String value) {
        logNotAvailable("largeTitleFontFamily");
    }

    @Override // p000.InterfaceC10211ax1
    public void setLargeTitleFontSize(C10442cN1 view, int value) {
        logNotAvailable("largeTitleFontSize");
    }

    @Override // p000.InterfaceC10211ax1
    public void setLargeTitleFontWeight(C10442cN1 view, String value) {
        logNotAvailable("largeTitleFontWeight");
    }

    @Override // p000.InterfaceC10211ax1
    public void setLargeTitleHideShadow(C10442cN1 view, boolean value) {
        logNotAvailable("largeTitleHideShadow");
    }

    @Override // p000.InterfaceC10211ax1
    public void setSynchronousShadowStateUpdatesEnabled(C10442cN1 config, boolean value) {
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = C5126m4.i.f35925G0)
    public void setTitle(C10442cN1 config, String title) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setTitle(title);
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(customType = "Color", name = "titleColor")
    public void setTitleColor(C10442cN1 config, Integer titleColor) {
        AbstractC10379bz0.m10865q(config, "config");
        if (titleColor != null) {
            config.setTitleColor(titleColor.intValue());
        }
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "titleFontFamily")
    public void setTitleFontFamily(C10442cN1 config, String titleFontFamily) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setTitleFontFamily(titleFontFamily);
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "titleFontSize")
    public void setTitleFontSize(C10442cN1 config, int titleFontSize) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setTitleFontSize(titleFontSize);
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "titleFontWeight")
    public void setTitleFontWeight(C10442cN1 config, String titleFontWeight) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setTitleFontWeight(titleFontWeight);
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "topInsetEnabled")
    public void setTopInsetEnabled(C10442cN1 config, boolean topInsetEnabled) {
        AbstractC10379bz0.m10865q(config, "config");
        logNotAvailable("topInsetEnabled");
    }

    @Override // p000.InterfaceC10211ax1
    @InterfaceC13680wB1(name = "translucent")
    public void setTranslucent(C10442cN1 config, boolean translucent) {
        AbstractC10379bz0.m10865q(config, "config");
        config.setTranslucent(translucent);
    }

    @Override // p000.InterfaceC10211ax1
    public void setUserInterfaceStyle(C10442cN1 view, String value) {
        logNotAvailable("userInterfaceStyle");
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C10442cN1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStateWrapper(stateWrapper);
        return super.updateState((ScreenStackHeaderConfigViewManager) view, props, stateWrapper);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(C10442cN1 parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (child instanceof C11258hN1) {
            parent.f22454g.add(index, (C11258hN1) child);
            parent.m11027b();
            return;
        }
        throw new JSApplicationCausedNativeException("Config children should be of type RNSScreenStackHeaderSubview");
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public View getChildAt(C10442cN1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        Object obj = parent.f22454g.get(index);
        AbstractC10379bz0.m10864p(obj, "get(...)");
        return (C11258hN1) obj;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public int getChildCount(C10442cN1 parent) {
        AbstractC10379bz0.m10865q(parent, "parent");
        return parent.getConfigSubviewsCount();
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(C10442cN1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        parent.f22454g.remove(index);
        parent.m11027b();
    }
}
