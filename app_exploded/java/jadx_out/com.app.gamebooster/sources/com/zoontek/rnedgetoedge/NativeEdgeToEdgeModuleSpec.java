package com.zoontek.rnedgetoedge;

import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class NativeEdgeToEdgeModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "RNEdgeToEdge";

    public NativeEdgeToEdgeModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void onColorSchemeChange();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setNavigationBarHidden(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setNavigationBarStyle(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setStatusBarHidden(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setStatusBarStyle(String str);
}
