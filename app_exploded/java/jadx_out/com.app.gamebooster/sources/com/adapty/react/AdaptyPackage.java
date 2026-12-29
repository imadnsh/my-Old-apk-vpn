package com.adapty.react;

import com.facebook.react.bridge.JavaScriptModule;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.Arrays;
import java.util.List;
import p000.AbstractC10379bz0;
import p000.InterfaceC12047mB1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class AdaptyPackage implements InterfaceC12047mB1 {
    public List<Class<? extends JavaScriptModule>> createJSModules() {
        return null;
    }

    @Override // p000.InterfaceC12047mB1
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        return Arrays.asList(new AdaptyReactModule(reactApplicationContext));
    }

    @Override // p000.InterfaceC12047mB1
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        return Arrays.asList(new AdaptyOnboardingViewManager(), new AdaptyFlowViewManager());
    }

    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return null;
    }
}
