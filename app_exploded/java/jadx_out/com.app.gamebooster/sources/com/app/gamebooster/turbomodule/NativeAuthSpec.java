package com.app.gamebooster.turbomodule;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class NativeAuthSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "NativeAuth";

    public NativeAuthSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getEncryptedPassword();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getLastSocialAccountLinkStatus();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getLoginHttpResponseBodyMessage();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getLoginStatus();

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "NativeAuth";
    }

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getSocialAuthResultType();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getWhmcsAuthSessionId();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getWhmcsAuthToken();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getWhmcsHttpResponseBody();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getWhmcsHttpResponseBodyErrorCode();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract WritableMap getWhmcsHttpResponseBodyErrorMessage();

    @InterfaceC7539kV
    @ReactMethod(isBlockingSynchronousMethod = true)
    public abstract double getWhmcsHttpResponseStatusCode();

    @InterfaceC7539kV
    @ReactMethod
    public abstract void linkAppleAccount(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void linkDiscordAccount(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void linkGoogleAccount(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void login(String str, String str2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loginWithApple(String str, String str2, String str3, String str4, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loginWithDiscord(String str, String str2, String str3, String str4, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loginWithEncryptedPassword(String str, String str2, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loginWithGoogle(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void loginWithWhmcsJwt(String str, Promise promise);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void logoutFromapp();
}
