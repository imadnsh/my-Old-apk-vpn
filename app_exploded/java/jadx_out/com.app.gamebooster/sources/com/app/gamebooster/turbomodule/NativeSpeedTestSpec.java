package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeSpeedTestSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeSpeedTest";

    public NativeSpeedTestSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    public final void emitOnSpeedTestDownloadFinished(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestDownloadFinished", readableMap);
    }

    public final void emitOnSpeedTestDownloadProgress(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestDownloadProgress", readableMap);
    }

    public final void emitOnSpeedTestDownloadStarted() {
        this.mEventEmitterCallback.invoke("onSpeedTestDownloadStarted");
    }

    public final void emitOnSpeedTestError(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestError", readableMap);
    }

    public final void emitOnSpeedTestFetchServerFailed() {
        this.mEventEmitterCallback.invoke("onSpeedTestFetchServerFailed");
    }

    public final void emitOnSpeedTestFinished(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestFinished", readableMap);
    }

    public final void emitOnSpeedTestPingFinished(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestPingFinished", readableMap);
    }

    public final void emitOnSpeedTestPingStarted() {
        this.mEventEmitterCallback.invoke("onSpeedTestPingStarted");
    }

    public final void emitOnSpeedTestUploadFinished(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestUploadFinished", readableMap);
    }

    public final void emitOnSpeedTestUploadProgress(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestUploadProgress", readableMap);
    }

    public final void emitOnSpeedTestUploadStarted() {
        this.mEventEmitterCallback.invoke("onSpeedTestUploadStarted");
    }

    public final void emitOnSpeedTestWarning(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSpeedTestWarning", readableMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeSpeedTest";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void interruptSpeedTest();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void startSpeedTest();
}
