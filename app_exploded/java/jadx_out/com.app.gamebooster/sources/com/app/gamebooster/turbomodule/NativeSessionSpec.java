package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeSessionSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeSession";

    public NativeSessionSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearPendingSessions();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearSessionStatistics();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap clearStoredPingStatistics();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getActiveSessionDuration(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getHadSimpleStatistics(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getLatestSessionStatistics(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeSession";
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableArray getPendingSessions();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getStoredPingStatistics();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean hasActiveSession();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void savePendingSession(Promise promise);
}
