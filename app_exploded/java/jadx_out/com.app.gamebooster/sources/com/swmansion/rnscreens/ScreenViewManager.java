package com.swmansion.rnscreens;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.adapty.internal.crossplatform.p005ui.AdaptyUiEventListener;
import com.adjust.sdk.Constants;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13263th0;
import p000.AbstractC1676ZI;
import p000.BM1;
import p000.C11398iC1;
import p000.C11910lN1;
import p000.C6505eZ;
import p000.C7720n9;
import p000.C8340w;
import p000.CS1;
import p000.DM1;
import p000.DS1;
import p000.EnumC14029yM1;
import p000.EnumC14191zM1;
import p000.InterfaceC10049Zw1;
import p000.InterfaceC13159t02;
import p000.InterfaceC13680wB1;
import p000.InterfaceC13840xA1;
import p000.KM1;
import p000.MT1;
import p000.NM1;
import p000.RW0;
import p000.S92;
import p000.UJ1;
import p000.Un2;
import p000.Uv2;

@InterfaceC13840xA1(name = ScreenViewManager.REACT_CLASS)
@Metadata(m32049d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b$\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0017\u0018\u0000 r2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001sB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ-\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\r\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u0002H\u0014¢\u0006\u0004\b%\u0010&J\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0011\u0010\u001bJ!\u0010(\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b(\u0010)J!\u0010+\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b+\u0010)J\u001f\u0010.\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010-\u001a\u00020,H\u0017¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b0\u0010)J!\u00102\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u00101\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b2\u0010)J!\u00104\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u00103\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b4\u0010)J!\u00106\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u00105\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u00108\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b9\u0010)J\u001f\u0010;\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010:\u001a\u00020,H\u0017¢\u0006\u0004\b;\u0010/J\u001f\u0010=\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010<\u001a\u00020,H\u0017¢\u0006\u0004\b=\u0010/J!\u0010?\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010>\u001a\u0004\u0018\u00010\u0016H\u0017¢\u0006\u0004\b?\u00107J\u001f\u0010A\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010@\u001a\u00020,H\u0017¢\u0006\u0004\bA\u0010/J\u001f\u0010C\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010B\u001a\u00020,H\u0017¢\u0006\u0004\bC\u0010/J\u001f\u0010E\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010D\u001a\u00020,H\u0017¢\u0006\u0004\bE\u0010/J!\u0010G\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020\u0016H\u0017¢\u0006\u0004\bG\u0010\u001bJ!\u0010I\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010H\u001a\u00020,H\u0017¢\u0006\u0004\bI\u0010/J!\u0010K\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010J\u001a\u00020,H\u0017¢\u0006\u0004\bK\u0010/J#\u0010L\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bL\u0010)J!\u0010M\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\bM\u0010/J!\u0010N\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020\u0016H\u0016¢\u0006\u0004\bN\u0010\u001bJ!\u0010O\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\bO\u0010/J!\u0010P\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\bP\u0010/J#\u0010R\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010QH\u0016¢\u0006\u0004\bR\u0010SJ!\u0010T\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\bT\u0010/J!\u0010U\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\bU\u0010/J#\u0010V\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bV\u0010)J#\u0010W\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bW\u0010)J#\u0010X\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bX\u0010)J#\u0010Y\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bY\u0010)J#\u0010Z\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bZ\u0010)J!\u0010[\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\b[\u0010/J!\u0010\\\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\b\\\u0010/J!\u0010]\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010F\u001a\u00020,H\u0016¢\u0006\u0004\b]\u0010/J!\u0010_\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010F\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\b_\u0010`J\u001f\u0010a\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u0016H\u0017¢\u0006\u0004\ba\u0010\u001bJ\u001f\u0010b\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010F\u001a\u00020,H\u0017¢\u0006\u0004\bb\u0010/J\u001f\u0010c\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u000eH\u0017¢\u0006\u0004\bc\u0010\u0012J\u001f\u0010d\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010F\u001a\u00020,H\u0017¢\u0006\u0004\bd\u0010/J\u001f\u0010e\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010F\u001a\u00020\u0016H\u0017¢\u0006\u0004\be\u0010\u001bJ!\u0010f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u00022\b\u0010F\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\bf\u0010)J\u001b\u0010h\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\"0gH\u0016¢\u0006\u0004\bh\u0010iJ\u0015\u0010k\u001a\b\u0012\u0004\u0012\u00020\u00020jH\u0014¢\u0006\u0004\bk\u0010lJ\u0017\u0010n\u001a\u00020\u00102\u0006\u0010m\u001a\u00020\u0006H\u0002¢\u0006\u0004\bn\u0010oR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00020j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010q¨\u0006t"}, m32050d2 = {"Lcom/swmansion/rnscreens/ScreenViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "LDM1;", "LZw1;", "<init>", "()V", "", "getName", "()Ljava/lang/String;", "LS92;", "reactContext", "createViewInstance", "(LS92;)LDM1;", AdaptyUiEventListener.VIEW, "", "activityState", "LTi2;", "setActivityState", "(LDM1;F)V", "parent", "Landroid/view/View;", "child", "", FirebaseAnalytics.Param.INDEX, "addView", "(LDM1;Landroid/view/View;I)V", "removeViewAt", "(LDM1;I)V", "removeView", "(LDM1;Landroid/view/View;)V", "LiC1;", "props", "Lt02;", "stateWrapper", "", "updateState", "(LDM1;LiC1;Lt02;)Ljava/lang/Object;", "onAfterUpdateTransaction", "(LDM1;)V", "presentation", "setStackPresentation", "(LDM1;Ljava/lang/String;)V", "animation", "setStackAnimation", "", "gestureEnabled", "setGestureEnabled", "(LDM1;Z)V", "setReplaceAnimation", "screenOrientation", "setScreenOrientation", "statusBarAnimation", "setStatusBarAnimation", "statusBarColor", "setStatusBarColor", "(LDM1;Ljava/lang/Integer;)V", "statusBarStyle", "setStatusBarStyle", "statusBarTranslucent", "setStatusBarTranslucent", "statusBarHidden", "setStatusBarHidden", "navigationBarColor", "setNavigationBarColor", "navigationBarTranslucent", "setNavigationBarTranslucent", "navigationBarHidden", "setNavigationBarHidden", "nativeBackButtonDismissalEnabled", "setNativeBackButtonDismissalEnabled", "value", "setSheetElevation", "sheetShouldOverflowTopInset", "setSheetShouldOverflowTopInset", "sheetDefaultResizeAnimationEnabled", "setSheetDefaultResizeAnimationEnabled", "setFullScreenSwipeEnabled", "setFullScreenSwipeShadowEnabled", "setTransitionDuration", "setHideKeyboardOnSwipe", "setCustomAnimationOnSwipe", "Lcom/facebook/react/bridge/ReadableMap;", "setGestureResponseDistance", "(LDM1;Lcom/facebook/react/bridge/ReadableMap;)V", "setHomeIndicatorHidden", "setPreventNativeDismiss", "setSwipeDirection", "setBottomScrollEdgeEffect", "setLeftScrollEdgeEffect", "setRightScrollEdgeEffect", "setTopScrollEdgeEffect", "setSynchronousShadowStateUpdatesEnabled", "setIos26AllowInteractionsDuringTransition", "setAndroidResetScreenShadowStateOnOrientationChangeEnabled", "Lcom/facebook/react/bridge/ReadableArray;", "setSheetAllowedDetents", "(LDM1;Lcom/facebook/react/bridge/ReadableArray;)V", "setSheetLargestUndimmedDetent", "setSheetGrabberVisible", "setSheetCornerRadius", "setSheetExpandsWhenScrolledToEdge", "setSheetInitialDetent", "setScreenId", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "LUn2;", "getDelegate", "()LUn2;", "propName", "logNotAvailable", "(Ljava/lang/String;)V", "delegate", "LUn2;", "Companion", "lN1", "react-native-screens_release"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class ScreenViewManager extends ViewGroupManager<DM1> implements InterfaceC10049Zw1 {
    public static final C11910lN1 Companion = new C11910lN1();
    public static final String REACT_CLASS = "RNSScreen";
    private final Un2 delegate;

    public ScreenViewManager() {
        super(null, 1, null);
        this.delegate = new C7720n9(this, 18);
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
        return AbstractC10949fW0.m29439l0(new Pair("topDismissed", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onDismissed"))), new Pair("topWillAppear", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onWillAppear"))), new Pair("topAppear", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onAppear"))), new Pair("topWillDisappear", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onWillDisappear"))), new Pair("topDisappear", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onDisappear"))), new Pair("topHeaderHeightChange", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onHeaderHeightChange"))), new Pair("topHeaderBackButtonClicked", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onHeaderBackButtonClicked"))), new Pair("topTransitionProgress", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onTransitionProgress"))), new Pair("topSheetDetentChanged", AbstractC10949fW0.m29436i0(new Pair("registrationName", "onSheetDetentChanged"))));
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
    public DM1 createViewInstance(S92 reactContext) {
        AbstractC10379bz0.m10865q(reactContext, "reactContext");
        return new DM1(reactContext);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(DM1 view) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.onAfterUpdateTransaction((ScreenViewManager) view);
        if (view.f2619r) {
            view.f2619r = false;
            if (view.f2612k != BM1.f1008d || view.getBackground() == null) {
                return;
            }
            Drawable background = view.getBackground();
            RW0 rw0 = background instanceof RW0 ? (RW0) background : null;
            if (rw0 != null) {
                float max = Math.max(AbstractC13263th0.m34702W(view.f2620s), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                UJ1 uj1 = new UJ1();
                UJ1 uj12 = new UJ1();
                C8340w c8340w = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                C8340w c8340w2 = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                C6505eZ c6505eZ = new C6505eZ(0);
                C6505eZ c6505eZ2 = new C6505eZ(0);
                C6505eZ c6505eZ3 = new C6505eZ(0);
                C6505eZ c6505eZ4 = new C6505eZ(0);
                Uv2 m8937p = AbstractC1676ZI.m8937p(0);
                CS1.m1189b(m8937p);
                C8340w c8340w3 = new C8340w(max);
                Uv2 m8937p2 = AbstractC1676ZI.m8937p(0);
                CS1.m1189b(m8937p2);
                C8340w c8340w4 = new C8340w(max);
                DS1 ds1 = new DS1();
                ds1.f2678a = m8937p;
                ds1.f2679b = m8937p2;
                ds1.f2680c = uj1;
                ds1.f2681d = uj12;
                ds1.f2682e = c8340w3;
                ds1.f2683f = c8340w4;
                ds1.f2684g = c8340w;
                ds1.f2685h = c8340w2;
                ds1.f2686i = c6505eZ;
                ds1.f2687j = c6505eZ2;
                ds1.f2688k = c6505eZ3;
                ds1.f2689l = c6505eZ4;
                rw0.setShapeAppearanceModel(ds1);
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeView(DM1 parent, View view) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        super.removeView((ScreenViewManager) parent, view);
        if (view instanceof NM1) {
            parent.setFooter(null);
        }
    }

    @Override // p000.InterfaceC10049Zw1
    public void setActivityState(DM1 view, float activityState) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        setActivityState(view, (int) activityState);
    }

    @Override // p000.InterfaceC10049Zw1
    public void setAndroidResetScreenShadowStateOnOrientationChangeEnabled(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setBottomScrollEdgeEffect(DM1 view, String value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setCustomAnimationOnSwipe(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setFullScreenSwipeEnabled(DM1 view, String value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setFullScreenSwipeShadowEnabled(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(defaultBoolean = true, name = "gestureEnabled")
    public void setGestureEnabled(DM1 view, boolean gestureEnabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setGestureEnabled(gestureEnabled);
    }

    @Override // p000.InterfaceC10049Zw1
    public void setGestureResponseDistance(DM1 view, ReadableMap value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setHideKeyboardOnSwipe(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setHomeIndicatorHidden(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setIos26AllowInteractionsDuringTransition(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setLeftScrollEdgeEffect(DM1 view, String value) {
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "nativeBackButtonDismissalEnabled")
    public void setNativeBackButtonDismissalEnabled(DM1 view, boolean nativeBackButtonDismissalEnabled) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNativeBackButtonDismissalEnabled(nativeBackButtonDismissalEnabled);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(customType = "Color", name = "navigationBarColor")
    public void setNavigationBarColor(DM1 view, Integer navigationBarColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        logNotAvailable("navigationBarColor");
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "navigationBarHidden")
    public void setNavigationBarHidden(DM1 view, boolean navigationBarHidden) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setNavigationBarHidden(Boolean.valueOf(navigationBarHidden));
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "navigationBarTranslucent")
    public void setNavigationBarTranslucent(DM1 view, boolean navigationBarTranslucent) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        logNotAvailable("navigationBarTranslucent");
    }

    @Override // p000.InterfaceC10049Zw1
    public void setPreventNativeDismiss(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "replaceAnimation")
    public void setReplaceAnimation(DM1 view, String animation) {
        EnumC14191zM1 enumC14191zM1;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (animation == null || animation.equals("pop")) {
            enumC14191zM1 = EnumC14191zM1.f61798b;
        } else {
            if (!animation.equals(Constants.PUSH)) {
                throw new JSApplicationIllegalArgumentException("Unknown replace animation type ".concat(animation));
            }
            enumC14191zM1 = EnumC14191zM1.f61797a;
        }
        view.setReplaceAnimation(enumC14191zM1);
    }

    @Override // p000.InterfaceC10049Zw1
    public void setRightScrollEdgeEffect(DM1 view, String value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setScreenId(DM1 view, String value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value == null || value.length() == 0) {
            value = null;
        }
        view.setScreenId(value);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "screenOrientation")
    public void setScreenOrientation(DM1 view, String screenOrientation) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setScreenOrientation(screenOrientation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList] */
    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetAllowedDetents")
    public void setSheetAllowedDetents(DM1 view, ReadableArray value) {
        ?? m7483R;
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (value == null || value.size() <= 0) {
            m7483R = Uv2.m7483R(Double.valueOf(1.0d));
        } else {
            int size = value.size();
            m7483R = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                m7483R.add(Double.valueOf(value.getDouble(i)));
            }
        }
        view.setSheetDetents(new MT1(m7483R));
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetCornerRadius")
    public void setSheetCornerRadius(DM1 view, float value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSheetCornerRadius(value);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetDefaultResizeAnimationEnabled")
    public void setSheetDefaultResizeAnimationEnabled(DM1 view, boolean sheetDefaultResizeAnimationEnabled) {
        if (view != null) {
            view.setSheetDefaultResizeAnimationEnabled(sheetDefaultResizeAnimationEnabled);
        }
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetElevation")
    public void setSheetElevation(DM1 view, int value) {
        if (view != null) {
            view.setSheetElevation(value);
        }
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetExpandsWhenScrolledToEdge")
    public void setSheetExpandsWhenScrolledToEdge(DM1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSheetExpandsWhenScrolledToEdge(value);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetGrabberVisible")
    public void setSheetGrabberVisible(DM1 view, boolean value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSheetGrabberVisible(value);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetInitialDetent")
    public void setSheetInitialDetent(DM1 view, int value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setSheetInitialDetentIndex(value);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetLargestUndimmedDetent")
    public void setSheetLargestUndimmedDetent(DM1 view, int value) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (-1 > value || value >= 3) {
            throw new IllegalStateException("[RNScreens] sheetLargestUndimmedDetent on Android supports values between -1 and 2");
        }
        view.setSheetLargestUndimmedDetentIndex(value);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "sheetShouldOverflowTopInset")
    public void setSheetShouldOverflowTopInset(DM1 view, boolean sheetShouldOverflowTopInset) {
        if (view != null) {
            view.setSheetShouldOverflowTopInset(sheetShouldOverflowTopInset);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r3.equals(com.unity3d.ads.BuildConfig.FLAVOR) != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (r3.equals("flip") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0082, code lost:
    
        if (r3.equals("simple_push") != false) goto L42;
     */
    @Override // p000.InterfaceC10049Zw1
    @p000.InterfaceC13680wB1(name = "stackAnimation")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackAnimation(p000.DM1 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L91
            int r0 = r3.hashCode()
            switch(r0) {
                case -1418955385: goto L7c;
                case -1198710326: goto L71;
                case -427095442: goto L66;
                case -349395819: goto L5b;
                case 3135100: goto L50;
                case 3145837: goto L47;
                case 3387192: goto L3c;
                case 182437661: goto L31;
                case 1500346553: goto L26;
                case 1544803905: goto L1c;
                case 1601504978: goto L10;
                default: goto Le;
            }
        Le:
            goto L85
        L10:
            java.lang.String r0 = "slide_from_bottom"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f196d
            goto L93
        L1c:
            java.lang.String r0 = "default"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            goto L91
        L26:
            java.lang.String r0 = "ios_from_right"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f200h
            goto L93
        L31:
            java.lang.String r0 = "fade_from_bottom"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f199g
            goto L93
        L3c:
            java.lang.String r0 = "none"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f194b
            goto L93
        L47:
            java.lang.String r0 = "flip"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            goto L91
        L50:
            java.lang.String r0 = "fade"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f195c
            goto L93
        L5b:
            java.lang.String r0 = "slide_from_right"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f197e
            goto L93
        L66:
            java.lang.String r0 = "slide_from_left"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f198f
            goto L93
        L71:
            java.lang.String r0 = "ios_from_left"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            AM1 r3 = p000.AM1.f201i
            goto L93
        L7c:
            java.lang.String r0 = "simple_push"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L85
            goto L91
        L85:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r0 = "Unknown animation type "
            java.lang.String r3 = r0.concat(r3)
            r2.<init>(r3)
            throw r2
        L91:
            AM1 r3 = p000.AM1.f193a
        L93:
            r2.setStackAnimation(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackAnimation(DM1, java.lang.String):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
    
        if (r3.equals("fullScreenModal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        r3 = p000.BM1.f1006b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
    
        if (r3.equals("containedTransparentModal") != false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x005c, code lost:
    
        r3 = p000.BM1.f1007c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
    
        if (r3.equals("pageSheet") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (r3.equals("containedModal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0044, code lost:
    
        if (r3.equals("modal") != false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005a, code lost:
    
        if (r3.equals("transparentModal") != false) goto L30;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @Override // p000.InterfaceC10049Zw1
    @p000.InterfaceC13680wB1(name = "stackPresentation")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setStackPresentation(p000.DM1 r2, java.lang.String r3) {
        /*
            r1 = this;
            java.lang.String r0 = "view"
            p000.AbstractC10379bz0.m10865q(r2, r0)
            if (r3 == 0) goto L62
            int r0 = r3.hashCode()
            switch(r0) {
                case -76271493: goto L54;
                case 3452698: goto L49;
                case 104069805: goto L3e;
                case 438078970: goto L35;
                case 872434704: goto L2c;
                case 955284238: goto L23;
                case 1171936146: goto L1a;
                case 1798290171: goto Lf;
                default: goto Le;
            }
        Le:
            goto L62
        Lf:
            java.lang.String r0 = "formSheet"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
            BM1 r3 = p000.BM1.f1008d
            goto L5e
        L1a:
            java.lang.String r0 = "fullScreenModal"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
            goto L46
        L23:
            java.lang.String r0 = "containedTransparentModal"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
            goto L5c
        L2c:
            java.lang.String r0 = "pageSheet"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
            goto L46
        L35:
            java.lang.String r0 = "containedModal"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
            goto L46
        L3e:
            java.lang.String r0 = "modal"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
        L46:
            BM1 r3 = p000.BM1.f1006b
            goto L5e
        L49:
            java.lang.String r0 = "push"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
            BM1 r3 = p000.BM1.f1005a
            goto L5e
        L54:
            java.lang.String r0 = "transparentModal"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L62
        L5c:
            BM1 r3 = p000.BM1.f1007c
        L5e:
            r2.setStackPresentation(r3)
            return
        L62:
            com.facebook.react.bridge.JSApplicationIllegalArgumentException r2 = new com.facebook.react.bridge.JSApplicationIllegalArgumentException
            java.lang.String r0 = "Unknown presentation type "
            java.lang.String r3 = p000.AbstractC8323vk.m35202m(r0, r3)
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.swmansion.rnscreens.ScreenViewManager.setStackPresentation(DM1, java.lang.String):void");
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "statusBarAnimation")
    public void setStatusBarAnimation(DM1 view, String statusBarAnimation) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStatusBarAnimated(Boolean.valueOf((statusBarAnimation == null || "none".equals(statusBarAnimation)) ? false : true));
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(customType = "Color", name = "statusBarColor")
    public void setStatusBarColor(DM1 view, Integer statusBarColor) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        logNotAvailable("statusBarColor");
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "statusBarHidden")
    public void setStatusBarHidden(DM1 view, boolean statusBarHidden) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStatusBarHidden(Boolean.valueOf(statusBarHidden));
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "statusBarStyle")
    public void setStatusBarStyle(DM1 view, String statusBarStyle) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStatusBarStyle(statusBarStyle);
    }

    @Override // p000.InterfaceC10049Zw1
    @InterfaceC13680wB1(name = "statusBarTranslucent")
    public void setStatusBarTranslucent(DM1 view, boolean statusBarTranslucent) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        logNotAvailable("statusBarTranslucent");
    }

    @Override // p000.InterfaceC10049Zw1
    public void setSwipeDirection(DM1 view, String value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setSynchronousShadowStateUpdatesEnabled(DM1 view, boolean value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setTopScrollEdgeEffect(DM1 view, String value) {
    }

    @Override // p000.InterfaceC10049Zw1
    public void setTransitionDuration(DM1 view, int value) {
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(DM1 view, C11398iC1 props, InterfaceC13159t02 stateWrapper) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        view.setStateWrapper(stateWrapper);
        return super.updateState((ScreenViewManager) view, props, stateWrapper);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(DM1 parent, View child, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        AbstractC10379bz0.m10865q(child, "child");
        if (child instanceof KM1) {
            ((KM1) child).setDelegate$react_native_screens_release(parent);
        } else if (child instanceof NM1) {
            parent.setFooter((NM1) child);
        }
        super.addView((ScreenViewManager) parent, child, index);
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void removeViewAt(DM1 parent, int index) {
        AbstractC10379bz0.m10865q(parent, "parent");
        if (parent.getChildAt(index) instanceof NM1) {
            parent.setFooter(null);
        }
        super.removeViewAt((ScreenViewManager) parent, index);
    }

    @InterfaceC13680wB1(name = "activityState")
    public final void setActivityState(DM1 view, int activityState) {
        AbstractC10379bz0.m10865q(view, AdaptyUiEventListener.VIEW);
        if (activityState == -1) {
            return;
        }
        if (activityState == 0) {
            view.setActivityState(EnumC14029yM1.f61083a);
        } else if (activityState == 1) {
            view.setActivityState(EnumC14029yM1.f61084b);
        } else {
            if (activityState != 2) {
                return;
            }
            view.setActivityState(EnumC14029yM1.f61085c);
        }
    }
}
