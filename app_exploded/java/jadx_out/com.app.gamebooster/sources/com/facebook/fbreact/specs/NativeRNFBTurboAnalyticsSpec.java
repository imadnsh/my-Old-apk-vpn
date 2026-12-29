package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class NativeRNFBTurboAnalyticsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeRNFBTurboAnalytics";

    public NativeRNFBTurboAnalyticsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getAppInstanceId(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getSessionId(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initiateOnDeviceConversionMeasurementWithEmailAddress(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initiateOnDeviceConversionMeasurementWithHashedEmailAddress(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initiateOnDeviceConversionMeasurementWithHashedPhoneNumber(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initiateOnDeviceConversionMeasurementWithPhoneNumber(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void logEvent(String str, ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void logTransaction(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void resetAnalyticsData(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAnalyticsCollectionEnabled(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setConsent(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setDefaultEventParameters(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setSessionTimeoutDuration(double d, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setUserId(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setUserProperties(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setUserProperty(String str, String str2, Promise promise);
}
