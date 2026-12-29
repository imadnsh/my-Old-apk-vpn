package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeUserSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeUser";

    public NativeUserSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeUser";
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getUserInfo();
}
