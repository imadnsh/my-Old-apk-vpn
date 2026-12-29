package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.Map;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class NativeRNFBTurboAppSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeRNFBTurboApp";

    public NativeRNFBTurboAppSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void deleteApp(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void eventsAddListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void eventsGetListeners(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void eventsNotifyReady(boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void eventsPing(String str, ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void eventsRemoveListener(String str, boolean z);

    @Override // com.facebook.react.bridge.BaseJavaModule
    @InterfaceC7539kV
    public final Map<String, Object> getConstants() {
        return getTypedExportedConstants();
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    public abstract Map<String, Object> getTypedExportedConstants();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void initializeApp(ReadableMap readableMap, ReadableMap readableMap2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void jsonGetAll(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void metaGetAll(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void preferencesClearAll(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void preferencesGetAll(Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void preferencesSetBool(String str, boolean z, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void preferencesSetString(String str, String str2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeListeners(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAutomaticDataCollectionEnabled(String str, boolean z);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setLogLevel(String str);
}
