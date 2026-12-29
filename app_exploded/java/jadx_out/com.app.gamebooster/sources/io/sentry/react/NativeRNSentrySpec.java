package io.sentry.react;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class NativeRNSentrySpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNSentry";

    public NativeRNSentrySpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addBreadcrumb(ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addFeatureFlag(String str, boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void captureEnvelope(String str, ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void captureReplay(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void captureScreenshot(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearBreadcrumbs();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void closeNativeSdk(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void crash();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void crashedLastRun(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void disableNativeFramesTracking();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void disableShakeDetection();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void enableNativeFramesTracking();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void enableShakeDetection();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void encodeToBase64(ReadableArray readableArray, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchModules(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchNativeAppStart(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchNativeDeviceContexts(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchNativeFrames(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchNativeFramesDelay(double d, double d2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchNativeLogAttributes(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String fetchNativePackageName();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchNativeRelease(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchNativeSdkInfo(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap fetchNativeStackFramesBy(ReadableArray readableArray);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchViewHierarchy(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String getCurrentReplayId();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getDataFromUri(String str, Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getNewScreenTimeToDisplay(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initNativeReactNavigationNewFrameTracking(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initNativeSdk(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void pauseAppHangTracking();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void popTimeToDisplayFor(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeAttribute(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeContext(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeListeners(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void resumeAppHangTracking();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean setActiveSpanId(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAttribute(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAttributes(ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setContext(String str, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setExtra(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setTag(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setUser(ReadableMap readableMap, ReadableMap readableMap2);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap startProfiling(boolean z);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap stopProfiling();
}
