package com.app.gamebooster;

import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import p000.AbstractC10216az0;
import p000.AbstractC1676ZI;
import p000.C0743L4;
import p000.C7700mq;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class BridgeModule extends ReactContextBaseJavaModule {
    private final int VPN_PERMISSION_REQUEST_CODE;
    private final ActivityEventListener activityEventListener;
    private final C0743L4 activityResultDispatcher;
    private final ReactApplicationContext reactContext;

    public BridgeModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.activityResultDispatcher = new C0743L4();
        this.VPN_PERMISSION_REQUEST_CODE = C0743L4.f8400b.incrementAndGet();
        C7700mq c7700mq = new C7700mq(this, 0);
        this.activityEventListener = c7700mq;
        this.reactContext = reactApplicationContext;
        AbstractC1676ZI.f19137b = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(c7700mq);
    }

    public static void sendEvent(ReactContext reactContext, String str, WritableMap writableMap) {
        if (reactContext == null || !reactContext.hasActiveReactInstance()) {
            return;
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0138 A[SYNTHETIC] */
    @com.facebook.react.bridge.ReactMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void GetNetworkInterfaces(com.facebook.react.bridge.Promise r26) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.app.gamebooster.BridgeModule.GetNetworkInterfaces(com.facebook.react.bridge.Promise):void");
    }

    @ReactMethod
    public void OpenDualNetworkSettings(Promise promise) {
        try {
            AbstractC10216az0.m10494B(getReactApplicationContext());
            promise.resolve(Boolean.TRUE);
        } catch (Exception e) {
            promise.reject("ERROR", "Failed to open dual network settings: " + e.getMessage(), e);
        }
    }

    @ReactMethod
    public void ProbeInternetInterfaces(ReadableArray readableArray, String str, String str2, Promise promise) {
        long[] jArr = new long[readableArray.size()];
        for (int i = 0; i < readableArray.size(); i++) {
            if (readableArray.getType(i) == ReadableType.Number) {
                jArr[i] = (long) readableArray.getDouble(i);
            }
        }
        String probeInternetInterfaces = Utils.probeInternetInterfaces(jArr, str, str2);
        if (probeInternetInterfaces == null) {
            promise.reject("PROBE_FAILED", "Failed to probe internet interfaces");
        } else {
            promise.resolve(probeInternetInterfaces);
        }
    }

    @ReactMethod
    public void SetMultiInternetInterfaces(ReadableArray readableArray, Promise promise) {
        long[] jArr = new long[readableArray.size()];
        for (int i = 0; i < readableArray.size(); i++) {
            if (readableArray.getType(i) == ReadableType.Number) {
                jArr[i] = (long) readableArray.getDouble(i);
            }
        }
        promise.resolve(Integer.valueOf(Utils.setMultiInternetInterfaces(jArr)));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "BridgeModule";
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void invalidate() {
        this.reactContext.removeActivityEventListener(this.activityEventListener);
        super.invalidate();
    }

    public static void sendEvent(ReactContext reactContext, String str, Number number) {
        if (reactContext == null || !reactContext.hasActiveReactInstance()) {
            return;
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, number);
    }

    public static void sendEvent(ReactContext reactContext, String str, String str2) {
        if (reactContext == null || !reactContext.hasActiveReactInstance()) {
            return;
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, str2);
    }

    public static void sendEvent(ReactContext reactContext, String str, boolean z) {
        if (reactContext == null || !reactContext.hasActiveReactInstance()) {
            return;
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, Boolean.valueOf(z));
    }

    public static void sendEvent(ReactContext reactContext, String str) {
        if (reactContext == null || !reactContext.hasActiveReactInstance()) {
            return;
        }
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, null);
    }
}
