package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeMgmNotificationsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeMgmNotifications";

    public NativeMgmNotificationsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void cancelMgmDailyGGStreak(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void cancelMgmRealtime(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeMgmNotifications";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void scheduleMgmRealtime(String str, String str2, double d, String str3, String str4, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showMgmDailyGGStreak(String str, String str2, String str3, String str4, Promise promise);
}
