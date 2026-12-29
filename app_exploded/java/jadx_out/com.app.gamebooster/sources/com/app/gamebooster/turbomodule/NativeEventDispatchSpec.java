package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeEventDispatchSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeEventDispatch";

    public NativeEventDispatchSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void cancelEngagedConnectionEvent();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeEventDispatch";
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap prepareEngagedConnectionEvent(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void sendEventBatch(String str, String str2, String str3, String str4, Promise promise);
}
