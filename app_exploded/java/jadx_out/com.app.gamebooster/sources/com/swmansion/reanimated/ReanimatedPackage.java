package com.swmansion.reanimated;

import android.os.Trace;
import com.app.gamebooster.MainApplication;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ReanimatedUIManager;
import com.facebook.react.uimanager.UIManagerModule;
import com.swmansion.worklets.WorkletsModule;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p000.AbstractC0515Hm;
import p000.AbstractC13263th0;
import p000.C12207nA1;
import p000.C1541XF;
import p000.InterfaceC13840xA1;
import p000.InterfaceC14003yA1;
import p000.InterfaceC9675Sy1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class ReanimatedPackage extends AbstractC0515Hm {
    private UIManagerModule createUIManager(ReactApplicationContext reactApplicationContext) {
        ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_START);
        AbstractC13263th0.m34717h("createUIManagerModule");
        try {
            return ReanimatedUIManagerFactory.create(reactApplicationContext, getReactInstanceManager(reactApplicationContext).m32603f(reactApplicationContext), -1);
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.CREATE_UI_MANAGER_MODULE_END);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Map lambda$getReactModuleInfoProvider$0(Map map) {
        return map;
    }

    @Override // p000.AbstractC0515Hm
    public NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        str.getClass();
        switch (str) {
            case "WorkletsModule":
                return new WorkletsModule(reactApplicationContext);
            case "ReanimatedModule":
                return new ReanimatedModule(reactApplicationContext);
            case "UIManager":
                return createUIManager(reactApplicationContext);
            default:
                return null;
        }
    }

    public C12207nA1 getReactInstanceManager(ReactApplicationContext reactApplicationContext) {
        return ((MainApplication) ((InterfaceC9675Sy1) reactApplicationContext.getApplicationContext())).f26607d.m7287a();
    }

    @Override // p000.AbstractC0515Hm
    public InterfaceC14003yA1 getReactModuleInfoProvider() {
        Class[] clsArr = {WorkletsModule.class, ReanimatedModule.class, ReanimatedUIManager.class};
        HashMap hashMap = new HashMap();
        for (int i = 0; i < 3; i++) {
            Class cls = clsArr[i];
            InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class);
            Objects.requireNonNull(interfaceC13840xA1);
            hashMap.put(interfaceC13840xA1.name(), new ReactModuleInfo(interfaceC13840xA1.name(), cls.getName(), true, interfaceC13840xA1.needsEagerInit(), interfaceC13840xA1.isCxxModule(), true));
        }
        return new C1541XF(1, hashMap);
    }
}
