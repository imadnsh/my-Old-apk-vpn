package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeappDeviceInfoSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeappDeviceInfo";

    public NativeappDeviceInfoSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getBatteryInfo();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getBuildVersion();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getClientVersion();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getHardwareId(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getInternalStorageFreeSize();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getInternalStorageInfo();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getInternalStorageTotalSize();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getMemoryInfo();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeappDeviceInfo";
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getSystemThermalStateIOS();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap isEmulatorAndroid();
}
