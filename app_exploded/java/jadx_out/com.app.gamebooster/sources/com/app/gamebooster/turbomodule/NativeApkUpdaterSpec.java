package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class NativeApkUpdaterSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeApkUpdater";

    public NativeApkUpdaterSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap canRequestPackageInstallsAndroid();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void cancelApkDownloadAndroid();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void downloadApkAndroid(String str, Promise promise);

    public final void emitOnApkDownloadProgress(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onApkDownloadProgress", readableMap);
    }

    public final void emitOnApkInstallStatus(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onApkInstallStatus", readableMap);
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getInstallerPackageNameAndroid();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeApkUpdater";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void installApkAndroid(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap openInstallUnknownAppsSettingsAndroid();
}
