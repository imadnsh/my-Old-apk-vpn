package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeLinkingManagerSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "LinkingManager";

    public NativeLinkingManagerSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void canOpenURL(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getInitialURL(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void openSettings(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void openURL(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeListeners(double d);
}
