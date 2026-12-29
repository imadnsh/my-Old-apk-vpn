package com.swmansion.gesturehandler;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeRNGestureHandlerModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNGestureHandlerModule";

    public NativeRNGestureHandlerModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void attachGestureHandler(double d, double d2, double d3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void createGestureHandler(String str, double d, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void dropGestureHandler(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void flushOperations();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNGestureHandlerModule";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void handleClearJSResponder();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void handleSetJSResponder(double d, boolean z);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean install();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void updateGestureHandler(double d, ReadableMap readableMap);
}
