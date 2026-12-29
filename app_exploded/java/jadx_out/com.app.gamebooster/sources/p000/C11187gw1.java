package p000;

import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.lugg.RNCConfig.NativeConfigModuleSpec;
import com.shopify.reactnative.skia.RNSkiaModule;
import java.util.HashMap;
import java.util.Map;

/* renamed from: gw1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11187gw1 implements InterfaceC14003yA1 {

    /* renamed from: a */
    public final /* synthetic */ int f45936a;

    @Override // p000.InterfaceC14003yA1
    /* renamed from: a */
    public final Map mo1277a() {
        switch (this.f45936a) {
            case 0:
                HashMap hashMap = new HashMap();
                hashMap.put(NativeConfigModuleSpec.NAME, new ReactModuleInfo(NativeConfigModuleSpec.NAME, NativeConfigModuleSpec.NAME, false, true, false, true));
                return hashMap;
            default:
                HashMap hashMap2 = new HashMap();
                Class cls = new Class[]{RNSkiaModule.class}[0];
                InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class);
                String name = interfaceC13840xA1.name();
                String name2 = interfaceC13840xA1.name();
                String name3 = cls.getName();
                boolean canOverrideExistingModule = interfaceC13840xA1.canOverrideExistingModule();
                boolean needsEagerInit = interfaceC13840xA1.needsEagerInit();
                interfaceC13840xA1.hasConstants();
                boolean isCxxModule = interfaceC13840xA1.isCxxModule();
                boolean isAssignableFrom = TurboModule.class.isAssignableFrom(cls);
                AbstractC10379bz0.m10865q(name2, "name");
                hashMap2.put(name, new ReactModuleInfo(name2, name3, canOverrideExistingModule, needsEagerInit, isCxxModule, isAssignableFrom));
                return hashMap2;
        }
    }
}
