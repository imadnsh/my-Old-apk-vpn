package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeVpnSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeVpn";

    public NativeVpnSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void disconnectVpn();

    public final void emitOnVpnAnalysisOutcome(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onVpnAnalysisOutcome", readableMap);
    }

    public final void emitOnVpnAnalysisProgress(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onVpnAnalysisProgress", readableMap);
    }

    public final void emitOnVpnPrepare(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onVpnPrepare", readableMap);
    }

    public final void emitOnVpnStatus(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onVpnStatus", readableMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeVpn";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void prepareVpn(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void stopOptimizationEngine(Promise promise);
}
