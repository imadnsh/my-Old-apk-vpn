package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class NativeWidgetSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeWidget";

    public NativeWidgetSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearWidgetEventContext();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getInstalledWidgets(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeWidget";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void persistWidgetEventContext(String str, String str2, String str3);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void updateWidgetData(ReadableMap readableMap);
}
