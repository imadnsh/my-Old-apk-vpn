package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeAnimatedModuleSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeAnimatedModule";

    public NativeAnimatedModuleSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addAnimatedEventToView(double d, String str, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void addListener(String str);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void connectAnimatedNodeToView(double d, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void connectAnimatedNodes(double d, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void createAnimatedNode(double d, ReadableMap readableMap);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void disconnectAnimatedNodeFromView(double d, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void disconnectAnimatedNodes(double d, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void dropAnimatedNode(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void extractAnimatedNodeOffset(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void finishOperationBatch();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void flattenAnimatedNodeOffset(double d);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeAnimatedModule";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void getValue(double d, Callback callback);

    @InterfaceC7539kV
    @ReactMethod
    public void queueAndExecuteBatchedOperations(ReadableArray readableArray) {
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeAnimatedEventFromView(double d, String str, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void removeListeners(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void restoreDefaultValues(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAnimatedNodeOffset(double d, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAnimatedNodeValue(double d, double d2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void startAnimatingNode(double d, double d2, ReadableMap readableMap, Callback callback);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void startListeningToAnimatedNodeValue(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void startOperationBatch();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void stopAnimation(double d);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void stopListeningToAnimatedNodeValue(double d);

    @InterfaceC7539kV
    @ReactMethod
    public void updateAnimatedNodeConfig(double d, ReadableMap readableMap) {
    }
}
