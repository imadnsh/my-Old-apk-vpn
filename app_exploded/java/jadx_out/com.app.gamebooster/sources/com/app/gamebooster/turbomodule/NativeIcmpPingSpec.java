package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeIcmpPingSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeIcmpPing";

    public NativeIcmpPingSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void cancelIcmpPingIOS();

    public final void emitOnIcmpPingError(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onIcmpPingError", readableMap);
    }

    public final void emitOnIcmpPingUpdate(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onIcmpPingUpdate", readableMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeIcmpPing";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void icmpSinglePing(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap startIcmpPingService(double d, boolean z);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap stopIcmpPingService();
}
