package com.reactnativekeyboardcontroller;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Map;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class NativeKeyboardControllerSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "KeyboardController";

    public NativeKeyboardControllerSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void dismiss(boolean z, boolean z2);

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
    public abstract void preload();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeListeners(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setDefaultMode();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setFocusTo(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setInputMode(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setTranslucent(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void viewPositionInWindow(double d, Promise promise);
}
