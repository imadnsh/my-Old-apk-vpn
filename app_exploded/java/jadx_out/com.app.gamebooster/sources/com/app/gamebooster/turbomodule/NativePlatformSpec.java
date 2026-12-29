package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class NativePlatformSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativePlatform";

    public NativePlatformSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void beginRefundRequestIOS(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void checkMultipleAppsInstalledIOS(ReadableArray readableArray, Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap clearAppCacheAndroid();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearPlayStoreAvailabilityCacheAndroid();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract String generateUuidV7();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableArray getDeclaredURLSchemesIOS();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativePlatform";
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getTrackingPermissionStatusIOS();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getUpdateInfoAndroid(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isApkAutoUpdaterEnabledAndroid();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isAppAvailableInPlayStoreAndroid(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isAppInstalled(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean isWebPaywallEnabledAndroid();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void launchApp(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap openAppDetailsSettingsAndroid();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap openAppInPlayStoreAndroid(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void openAppStoreIOS(double d, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void openAppStoreURLIOS(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap openBatteryOptimizationsSettingsAndroid();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap openBatterySummaryAndroid();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void requestTrackingPermissionIOS(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap restartAppAndroid();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap restartAppIOS();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap setLanguageDataAndroid(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap setUserLanguageAndroid(String str);
}
