package com.applovin.reactnative;

import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC11789kf2;
import p000.C0177Cg;
import p000.InterfaceC14003yA1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class AppLovinMAXPackage extends AbstractC11789kf2 {
    /* JADX INFO: Access modifiers changed from: private */
    public static Map lambda$getReactModuleInfoProvider$0() {
        HashMap hashMap = new HashMap();
        hashMap.put("AppLovinMAX", new ReactModuleInfo("AppLovinMAX", "AppLovinMAX", false, false, false, true));
        return hashMap;
    }

    @Override // p000.AbstractC0515Hm, p000.InterfaceC12047mB1
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new AppLovinMAXAdViewManager());
        arrayList.add(new AppLovinMAXNativeAdViewManager());
        return arrayList;
    }

    @Override // p000.AbstractC0515Hm
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        if (str.equals("AppLovinMAX")) {
            return new AppLovinMAXModule(reactApplicationContext);
        }
        return null;
    }

    @Override // p000.AbstractC0515Hm
    public InterfaceC14003yA1 getReactModuleInfoProvider() {
        return new C0177Cg(0);
    }
}
