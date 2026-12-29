package com.swmansion.reanimated;

import com.app.gamebooster.MainApplication;
import com.facebook.react.bridge.ReactApplicationContext;
import p000.InterfaceC0096BS;
import p000.InterfaceC8102sS;
import p000.InterfaceC9675Sy1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class DevMenuUtils {
    public static void addDevMenuOption(ReactApplicationContext reactApplicationContext, InterfaceC8102sS interfaceC8102sS) {
        if (reactApplicationContext.getApplicationContext() instanceof InterfaceC9675Sy1) {
            InterfaceC0096BS interfaceC0096BS = reactApplicationContext.isBridgeless() ? ((MainApplication) ((InterfaceC9675Sy1) reactApplicationContext.getApplicationContext())).m16020a().f26810h : ((MainApplication) ((InterfaceC9675Sy1) reactApplicationContext.getApplicationContext())).f26607d.m7287a().f52979i;
            if (interfaceC0096BS == null) {
                throw new RuntimeException("[Reanimated] DevSupportManager is not available");
            }
            interfaceC0096BS.mo606e("Toggle slow animations (Reanimated)", interfaceC8102sS);
        }
    }
}
