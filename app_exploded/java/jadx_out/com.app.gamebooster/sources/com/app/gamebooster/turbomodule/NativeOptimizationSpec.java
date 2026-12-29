package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class NativeOptimizationSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeOptimization";

    public NativeOptimizationSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void cancelInitialDataDownload(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void downloadInitialData(double d, Promise promise);

    public final void emitOnInitialDataLoadProgress(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInitialDataLoadProgress", readableMap);
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract boolean finalServerHasIPv6Route(double d);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getAppData(String str);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getAppRegions(double d);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getappApplications();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getFinalServers(double d);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getInitialPingRule();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeOptimization";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getPingRule(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setIPv4Enabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setIPv6Enabled(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setIsMobileISP(boolean z);
}
