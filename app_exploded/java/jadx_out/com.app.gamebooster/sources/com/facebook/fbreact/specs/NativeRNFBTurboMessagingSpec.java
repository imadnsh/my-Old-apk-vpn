package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Map;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class NativeRNFBTurboMessagingSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeRNFBTurboMessaging";

    public NativeRNFBTurboMessagingSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void completeNotificationProcessing();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void deleteToken(String str, String str2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getAPNSToken(Promise promise);

    @Override // com.facebook.react.bridge.BaseJavaModule
    @InterfaceC7539kV
    public final Map<String, Object> getConstants() {
        return getTypedExportedConstants();
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getDidOpenSettingsForNotification(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getInitialNotification(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getIsHeadless(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getToken(String str, String str2, Promise promise);

    public abstract Map<String, Object> getTypedExportedConstants();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void hasPermission(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isNotificationDelegationEnabled(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void registerForRemoteNotifications(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void requestPermission(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void sendMessage(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAPNSToken(String str, String str2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAutoInitEnabled(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setDeliveryMetricsExportToBigQuery(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setNotificationDelegationEnabled(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void signalBackgroundMessageHandlerSet();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void subscribeToTopic(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void unregisterForRemoteNotifications(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void unsubscribeFromTopic(String str, Promise promise);
}
