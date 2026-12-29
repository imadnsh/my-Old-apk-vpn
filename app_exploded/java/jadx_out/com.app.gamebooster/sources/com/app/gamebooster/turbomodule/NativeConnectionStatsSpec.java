package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class NativeConnectionStatsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeConnectionStats";

    public NativeConnectionStatsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getAllConnections(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getAllConnectionsCount(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getLastRttStat(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeConnectionStats";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setRttStatEnabled(boolean z);
}
