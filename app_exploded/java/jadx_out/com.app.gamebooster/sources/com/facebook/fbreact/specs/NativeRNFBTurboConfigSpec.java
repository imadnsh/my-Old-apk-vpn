package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Map;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeRNFBTurboConfigSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeRNFBTurboConfig";

    public NativeRNFBTurboConfigSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void activate(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void ensureInitialized(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetch(String str, double d, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void fetchAndActivate(String str, Promise promise);

    @Override // com.facebook.react.bridge.BaseJavaModule
    @InterfaceC7539kV
    public final Map<String, Object> getConstants() {
        return getTypedExportedConstants();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    public abstract Map<String, Object> getTypedExportedConstants();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void onConfigUpdated(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeConfigUpdateRegistration(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void reset(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setConfigSettings(String str, ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setCustomSignals(String str, ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setDefaults(String str, ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setDefaultsFromResource(String str, String str2, Promise promise);
}
