package com.horcrux.svg;

import com.facebook.react.module.model.ReactModuleInfo;
import java.util.HashMap;
import java.util.Map;
import p000.InterfaceC13840xA1;
import p000.InterfaceC14003yA1;

/* renamed from: com.horcrux.svg.M */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3107M implements InterfaceC14003yA1 {
    @Override // p000.InterfaceC14003yA1
    /* renamed from: a */
    public final Map mo1277a() {
        HashMap hashMap = new HashMap();
        Class[] clsArr = {SvgViewModule.class, RNSVGRenderableManager.class};
        for (int i = 0; i < 2; i++) {
            Class cls = clsArr[i];
            InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class);
            hashMap.put(interfaceC13840xA1.name(), new ReactModuleInfo(interfaceC13840xA1.name(), cls.getName(), interfaceC13840xA1.canOverrideExistingModule(), interfaceC13840xA1.needsEagerInit(), interfaceC13840xA1.isCxxModule(), true));
        }
        return hashMap;
    }
}
