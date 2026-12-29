package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeAndroidOverlaySpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeAndroidOverlay";

    public NativeAndroidOverlaySpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean checkOverlayPermission();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeAndroidOverlay";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void requestOverlayPermission(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap startOverlay(ReadableArray readableArray, ReadableArray readableArray2, double d, double d2, String str, String str2, boolean z, boolean z2, String str3, String str4);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap stopOverlay();
}
