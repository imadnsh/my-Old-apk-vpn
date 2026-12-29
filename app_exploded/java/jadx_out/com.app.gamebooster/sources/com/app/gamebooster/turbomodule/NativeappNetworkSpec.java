package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeappNetworkSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeappNetwork";

    public NativeappNetworkSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void dnsUdpTester(String str, Promise promise);

    public final void emitOnNetworkTypeChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onNetworkTypeChanged", readableMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeappNetwork";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getNetworkType(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getWifiInfoAndroid(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isIPV6NetworkSupported(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isNetworkConnectedAndroid(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setWSEndpoints(String str);
}
