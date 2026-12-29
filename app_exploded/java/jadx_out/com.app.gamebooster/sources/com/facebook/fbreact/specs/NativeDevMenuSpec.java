package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeDevMenuSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DevMenu";

    public NativeDevMenuSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "DevMenu";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void reload();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setHotLoadingEnabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setProfilingEnabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void show();
}
