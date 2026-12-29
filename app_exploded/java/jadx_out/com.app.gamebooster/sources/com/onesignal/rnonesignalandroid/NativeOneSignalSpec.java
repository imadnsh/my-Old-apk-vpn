package com.onesignal.rnonesignalandroid;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class NativeOneSignalSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "OneSignal";

    public NativeOneSignalSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addAlias(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addAliases(ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addEmail(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addInAppMessageClickListener();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addInAppMessagesLifecycleListener();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addNotificationClickListener();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addNotificationForegroundLifecycleListener();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addOutcome(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addOutcomeWithValue(String str, double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addPermissionObserver();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addPushSubscriptionObserver();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addSms(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addTag(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addTags(ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addTrigger(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addTriggers(ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addUniqueOutcome(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addUserStateObserver();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void canRequestNotificationPermission(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearAllNotifications();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void clearTriggers();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void displayNotification(String str);

    public final void emitOnInAppMessageClicked(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageClicked", readableMap);
    }

    public final void emitOnInAppMessageDidDismiss(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageDidDismiss", readableMap);
    }

    public final void emitOnInAppMessageDidDisplay(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageDidDisplay", readableMap);
    }

    public final void emitOnInAppMessageWillDismiss(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageWillDismiss", readableMap);
    }

    public final void emitOnInAppMessageWillDisplay(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onInAppMessageWillDisplay", readableMap);
    }

    public final void emitOnNotificationClicked(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onNotificationClicked", readableMap);
    }

    public final void emitOnNotificationWillDisplay(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onNotificationWillDisplay", readableMap);
    }

    public final void emitOnPermissionChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onPermissionChanged", readableMap);
    }

    public final void emitOnSubscriptionChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onSubscriptionChanged", readableMap);
    }

    public final void emitOnUserStateChanged(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onUserStateChanged", readableMap);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void enterLiveActivity(String str, String str2, Callback callback);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void exitLiveActivity(String str, Callback callback);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getExternalId(Promise promise);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "OneSignal";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getOnesignalId(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getOptedIn(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getPaused(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getPushSubscriptionId(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getPushSubscriptionToken(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getTags(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void hasNotificationPermission(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initialize(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isLocationShared(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void login(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void logout();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void optIn();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void optOut();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void paused(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void permissionNative(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void preventDefault(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void registerForProvisionalAuthorization(Callback callback);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeAlias(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeAliases(ReadableArray readableArray);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeEmail(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeGroupedNotifications(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeNotification(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removePushToStartToken(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeSms(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeTag(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeTags(ReadableArray readableArray);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeTrigger(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeTriggers(ReadableArray readableArray);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void requestLocationPermission();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void requestNotificationPermission(boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAlertLevel(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setLanguage(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setLocationShared(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setLogLevel(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setPrivacyConsentGiven(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setPrivacyConsentRequired(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setPushToStartToken(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setupDefaultLiveActivity(ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void startDefaultLiveActivity(String str, ReadableMap readableMap, ReadableMap readableMap2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void trackEvent(String str, ReadableMap readableMap);
}
