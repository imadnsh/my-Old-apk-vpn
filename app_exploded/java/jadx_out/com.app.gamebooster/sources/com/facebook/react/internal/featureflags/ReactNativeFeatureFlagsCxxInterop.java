package com.facebook.react.internal.featureflags;

import com.facebook.soloader.SoLoader;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.InterfaceC7539kV;

@InterfaceC7539kV
@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b/\n\u0002\u0010\u0006\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0007\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\b\u0010\u0006J\u0010\u0010\t\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\t\u0010\u0006J\u0010\u0010\n\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\n\u0010\u0006J\u0010\u0010\u000b\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u000b\u0010\u0006J\u0010\u0010\f\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\f\u0010\u0006J\u0010\u0010\r\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\r\u0010\u0006J\u0010\u0010\u000e\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u000e\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u000f\u0010\u0006J\u0010\u0010\u0010\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0010\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0011\u0010\u0006J\u0010\u0010\u0012\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0012\u0010\u0006J\u0010\u0010\u0013\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0013\u0010\u0006J\u0010\u0010\u0014\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0014\u0010\u0006J\u0010\u0010\u0015\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0015\u0010\u0006J\u0010\u0010\u0016\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0016\u0010\u0006J\u0010\u0010\u0017\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0017\u0010\u0006J\u0010\u0010\u0018\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0018\u0010\u0006J\u0010\u0010\u0019\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u0019\u0010\u0006J\u0010\u0010\u001a\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001a\u0010\u0006J\u0010\u0010\u001b\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001b\u0010\u0006J\u0010\u0010\u001c\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001c\u0010\u0006J\u0010\u0010\u001d\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001d\u0010\u0006J\u0010\u0010\u001e\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001e\u0010\u0006J\u0010\u0010\u001f\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001f\u0010\u0006J\u0010\u0010 \u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b \u0010\u0006J\u0010\u0010!\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b!\u0010\u0006J\u0010\u0010\"\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\"\u0010\u0006J\u0010\u0010#\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b#\u0010\u0006J\u0010\u0010$\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b$\u0010\u0006J\u0010\u0010%\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b%\u0010\u0006J\u0010\u0010&\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b&\u0010\u0006J\u0010\u0010'\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b'\u0010\u0006J\u0010\u0010(\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b(\u0010\u0006J\u0010\u0010)\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b)\u0010\u0006J\u0010\u0010*\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b*\u0010\u0006J\u0010\u0010+\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b+\u0010\u0006J\u0010\u0010,\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b,\u0010\u0006J\u0010\u0010-\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b-\u0010\u0006J\u0010\u0010.\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b.\u0010\u0006J\u0010\u0010/\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b/\u0010\u0006J\u0010\u00100\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b0\u0010\u0006J\u0010\u00101\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b1\u0010\u0006J\u0010\u00102\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b2\u0010\u0006J\u0010\u00103\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b3\u0010\u0006J\u0010\u00105\u001a\u000204H\u0087 ¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b7\u0010\u0006J\u0010\u00108\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b8\u0010\u0006J\u0010\u00109\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b9\u0010\u0006J\u0010\u0010:\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b:\u0010\u0006J\u0010\u0010;\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b;\u0010\u0006J\u0010\u0010<\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b<\u0010\u0006J\u0010\u0010=\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b=\u0010\u0006J\u0010\u0010>\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b>\u0010\u0006J\u0010\u0010?\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b?\u0010\u0006J\u0010\u0010@\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b@\u0010\u0006J\u0010\u0010A\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bA\u0010\u0006J\u0010\u0010B\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bB\u0010\u0006J\u0010\u0010C\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\bC\u0010\u0006J\u0010\u0010D\u001a\u000204H\u0087 ¢\u0006\u0004\bD\u00106J\u0018\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020\u0001H\u0087 ¢\u0006\u0004\bG\u0010HJ\u0010\u0010I\u001a\u00020FH\u0087 ¢\u0006\u0004\bI\u0010\u0003J\u001a\u0010K\u001a\u0004\u0018\u00010J2\u0006\u0010E\u001a\u00020\u0001H\u0087 ¢\u0006\u0004\bK\u0010L¨\u0006M"}, m32050d2 = {"Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;", "", "<init>", "()V", "", "commonTestFlag", "()Z", "animatedShouldSignalBatch", "cxxNativeAnimatedEnabled", "cxxNativeAnimatedRemoveJsSync", "disableMainQueueSyncDispatchIOS", "disableMountItemReorderingAndroid", "disableTextLayoutManagerCacheAndroid", "enableAccessibilityOrder", "enableAccumulatedUpdatesInRawPropsAndroid", "enableAndroidTextMeasurementOptimizations", "enableBridgelessArchitecture", "enableCppPropsIteratorSetter", "enableCustomFocusSearchOnClippedElementsAndroid", "enableDestroyShadowTreeRevisionAsync", "enableDoubleMeasurementFixAndroid", "enableEagerRootViewAttachment", "enableFabricLogs", "enableFabricRenderer", "enableFixForParentTagDuringReparenting", "enableFontScaleChangesUpdatingLayout", "enableIOSTextBaselineOffsetPerLine", "enableIOSViewClipToPaddingBox", "enableInteropViewManagerClassLookUpOptimizationIOS", "enableLayoutAnimationsOnAndroid", "enableLayoutAnimationsOnIOS", "enableMainQueueCoordinatorOnIOS", "enableMainQueueModulesOnIOS", "enableModuleArgumentNSNullConversionIOS", "enableNativeCSSParsing", "enableNetworkEventReporting", "enableNewBackgroundAndBorderDrawables", "enablePreparedTextLayout", "enablePropsUpdateReconciliationAndroid", "enableResourceTimingAPI", "enableSynchronousStateUpdates", "enableViewCulling", "enableViewRecycling", "enableViewRecyclingForText", "enableViewRecyclingForView", "enableVirtualViewDebugFeatures", "enableVirtualViewRenderState", "enableVirtualViewWindowFocusDetection", "fixMappingOfEventPrioritiesBetweenFabricAndReact", "fuseboxEnabledRelease", "fuseboxNetworkInspectionEnabled", "hideOffscreenVirtualViewsOnIOS", "", "preparedTextCacheSize", "()D", "preventShadowTreeCommitExhaustion", "traceTurboModulePromiseRejectionsOnAndroid", "updateRuntimeShadowNodeReferencesOnCommit", "useAlwaysAvailableJSErrorHandling", "useFabricInterop", "useNativeEqualsInNativeReadableArrayAndroid", "useNativeTransformHelperAndroid", "useNativeViewConfigsInBridgelessMode", "useOptimizedEventBatchingOnAndroid", "useRawPropsJsiValue", "useShadowNodeStateOnClone", "useTurboModuleInterop", "useTurboModules", "virtualViewPrerenderRatio", IronSourceConstants.EVENTS_PROVIDER, "LTi2;", "override", "(Ljava/lang/Object;)V", "dangerouslyReset", "", "dangerouslyForceOverride", "(Ljava/lang/Object;)Ljava/lang/String;", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ReactNativeFeatureFlagsCxxInterop {
    static {
        new ReactNativeFeatureFlagsCxxInterop();
        SoLoader.m16276m("react_featureflagsjni");
    }

    private ReactNativeFeatureFlagsCxxInterop() {
    }

    @InterfaceC7539kV
    public static final native boolean animatedShouldSignalBatch();

    @InterfaceC7539kV
    public static final native boolean commonTestFlag();

    @InterfaceC7539kV
    public static final native boolean cxxNativeAnimatedEnabled();

    @InterfaceC7539kV
    public static final native boolean cxxNativeAnimatedRemoveJsSync();

    @InterfaceC7539kV
    public static final native String dangerouslyForceOverride(Object provider);

    @InterfaceC7539kV
    public static final native void dangerouslyReset();

    @InterfaceC7539kV
    public static final native boolean disableMainQueueSyncDispatchIOS();

    @InterfaceC7539kV
    public static final native boolean disableMountItemReorderingAndroid();

    @InterfaceC7539kV
    public static final native boolean disableTextLayoutManagerCacheAndroid();

    @InterfaceC7539kV
    public static final native boolean enableAccessibilityOrder();

    @InterfaceC7539kV
    public static final native boolean enableAccumulatedUpdatesInRawPropsAndroid();

    @InterfaceC7539kV
    public static final native boolean enableAndroidTextMeasurementOptimizations();

    @InterfaceC7539kV
    public static final native boolean enableBridgelessArchitecture();

    @InterfaceC7539kV
    public static final native boolean enableCppPropsIteratorSetter();

    @InterfaceC7539kV
    public static final native boolean enableCustomFocusSearchOnClippedElementsAndroid();

    @InterfaceC7539kV
    public static final native boolean enableDestroyShadowTreeRevisionAsync();

    @InterfaceC7539kV
    public static final native boolean enableDoubleMeasurementFixAndroid();

    @InterfaceC7539kV
    public static final native boolean enableEagerRootViewAttachment();

    @InterfaceC7539kV
    public static final native boolean enableFabricLogs();

    @InterfaceC7539kV
    public static final native boolean enableFabricRenderer();

    @InterfaceC7539kV
    public static final native boolean enableFixForParentTagDuringReparenting();

    @InterfaceC7539kV
    public static final native boolean enableFontScaleChangesUpdatingLayout();

    @InterfaceC7539kV
    public static final native boolean enableIOSTextBaselineOffsetPerLine();

    @InterfaceC7539kV
    public static final native boolean enableIOSViewClipToPaddingBox();

    @InterfaceC7539kV
    public static final native boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    @InterfaceC7539kV
    public static final native boolean enableLayoutAnimationsOnAndroid();

    @InterfaceC7539kV
    public static final native boolean enableLayoutAnimationsOnIOS();

    @InterfaceC7539kV
    public static final native boolean enableMainQueueCoordinatorOnIOS();

    @InterfaceC7539kV
    public static final native boolean enableMainQueueModulesOnIOS();

    @InterfaceC7539kV
    public static final native boolean enableModuleArgumentNSNullConversionIOS();

    @InterfaceC7539kV
    public static final native boolean enableNativeCSSParsing();

    @InterfaceC7539kV
    public static final native boolean enableNetworkEventReporting();

    @InterfaceC7539kV
    public static final native boolean enableNewBackgroundAndBorderDrawables();

    @InterfaceC7539kV
    public static final native boolean enablePreparedTextLayout();

    @InterfaceC7539kV
    public static final native boolean enablePropsUpdateReconciliationAndroid();

    @InterfaceC7539kV
    public static final native boolean enableResourceTimingAPI();

    @InterfaceC7539kV
    public static final native boolean enableSynchronousStateUpdates();

    @InterfaceC7539kV
    public static final native boolean enableViewCulling();

    @InterfaceC7539kV
    public static final native boolean enableViewRecycling();

    @InterfaceC7539kV
    public static final native boolean enableViewRecyclingForText();

    @InterfaceC7539kV
    public static final native boolean enableViewRecyclingForView();

    @InterfaceC7539kV
    public static final native boolean enableVirtualViewDebugFeatures();

    @InterfaceC7539kV
    public static final native boolean enableVirtualViewRenderState();

    @InterfaceC7539kV
    public static final native boolean enableVirtualViewWindowFocusDetection();

    @InterfaceC7539kV
    public static final native boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    @InterfaceC7539kV
    public static final native boolean fuseboxEnabledRelease();

    @InterfaceC7539kV
    public static final native boolean fuseboxNetworkInspectionEnabled();

    @InterfaceC7539kV
    public static final native boolean hideOffscreenVirtualViewsOnIOS();

    @InterfaceC7539kV
    public static final native void override(Object provider);

    @InterfaceC7539kV
    public static final native double preparedTextCacheSize();

    @InterfaceC7539kV
    public static final native boolean preventShadowTreeCommitExhaustion();

    @InterfaceC7539kV
    public static final native boolean traceTurboModulePromiseRejectionsOnAndroid();

    @InterfaceC7539kV
    public static final native boolean updateRuntimeShadowNodeReferencesOnCommit();

    @InterfaceC7539kV
    public static final native boolean useAlwaysAvailableJSErrorHandling();

    @InterfaceC7539kV
    public static final native boolean useFabricInterop();

    @InterfaceC7539kV
    public static final native boolean useNativeEqualsInNativeReadableArrayAndroid();

    @InterfaceC7539kV
    public static final native boolean useNativeTransformHelperAndroid();

    @InterfaceC7539kV
    public static final native boolean useNativeViewConfigsInBridgelessMode();

    @InterfaceC7539kV
    public static final native boolean useOptimizedEventBatchingOnAndroid();

    @InterfaceC7539kV
    public static final native boolean useRawPropsJsiValue();

    @InterfaceC7539kV
    public static final native boolean useShadowNodeStateOnClone();

    @InterfaceC7539kV
    public static final native boolean useTurboModuleInterop();

    @InterfaceC7539kV
    public static final native boolean useTurboModules();

    @InterfaceC7539kV
    public static final native double virtualViewPrerenderRatio();
}
