package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeLocalNotificationsSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeLocalNotifications";

    public NativeLocalNotificationsSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void areNotificationsEnabled(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void cancelScheduledNotification(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearAllDeliveredNotifications(Promise promise);

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap consumePendingNotificationTap(String str);

    public final void emitOnPendingNotificationTap(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onPendingNotificationTap", readableMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeLocalNotifications";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void scheduleNotification(String str, String str2, String str3, double d, String str4, String str5, String str6, String str7, String str8, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void showNotification(String str, String str2, String str3, String str4, String str5, String str6, String str7, Promise promise);
}
