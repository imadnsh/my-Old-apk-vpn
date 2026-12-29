package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeWebViewSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeWebView";

    public NativeWebViewSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void closeWebView(String str);

    public final void emitOnWebViewError(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onWebViewError", readableMap);
    }

    public final void emitOnWebViewMessage(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onWebViewMessage", readableMap);
    }

    public final void emitOnWebViewNavigation(ReadableMap readableMap) {
        this.mEventEmitterCallback.invoke("onWebViewNavigation", readableMap);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeWebView";
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void openWebView(ReadableMap readableMap, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void postMessageToWebView(String str, String str2);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void prewarmWebView();
}
