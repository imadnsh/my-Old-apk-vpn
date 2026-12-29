package com.facebook.fbreact.specs;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import p000.InterfaceC7539kV;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class NativeAccessibilityInfoSpec extends ReactContextBaseJavaModule implements TurboModule {
    public static final String NAME = "AccessibilityInfo";

    public NativeAccessibilityInfoSpec(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void announceForAccessibility(String str);

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "AccessibilityInfo";
    }

    @InterfaceC7539kV
    @ReactMethod
    public void getRecommendedTimeoutMillis(double d, Callback callback) {
    }

    @InterfaceC7539kV
    @ReactMethod
    public void isAccessibilityServiceEnabled(Callback callback) {
    }

    @InterfaceC7539kV
    @ReactMethod
    public void isGrayscaleEnabled(Callback callback) {
    }

    @InterfaceC7539kV
    @ReactMethod
    public void isHighTextContrastEnabled(Callback callback) {
    }

    @InterfaceC7539kV
    @ReactMethod
    public void isInvertColorsEnabled(Callback callback) {
    }

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isReduceMotionEnabled(Callback callback);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void isTouchExplorationEnabled(Callback callback);

    @InterfaceC7539kV
    @ReactMethod
    public abstract void setAccessibilityFocus(double d);
}
