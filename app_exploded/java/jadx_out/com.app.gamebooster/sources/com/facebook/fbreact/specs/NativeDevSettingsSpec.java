package com.facebook.fbreact.specs;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class NativeDevSettingsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "DevSettings";

    public NativeDevSettingsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addMenuItem(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "DevSettings";
    }

    @InterfaceC7539kV
    @ReactMethod
    public void onFastRefresh() {
    }

    @InterfaceC7539kV
    @ReactMethod
    public void openDebugger() {
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void reload();

    @InterfaceC7539kV
    @ReactMethod
    public void reloadWithReason(String str) {
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeListeners(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setHotLoadingEnabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setIsShakeToShowDevMenuEnabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setProfilingEnabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void toggleElementInspector();
}
