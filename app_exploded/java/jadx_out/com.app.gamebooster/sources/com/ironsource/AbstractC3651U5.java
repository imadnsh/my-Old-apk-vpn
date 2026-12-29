package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.U5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC3651U5 implements InterfaceC3485L0 {
    /* renamed from: a */
    public final Map<String, Object> m19844a(C5005g0 c5005g0) {
        AbstractC10379bz0.m10865q(c5005g0, "adProperties");
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        hashMap.put(C5199nb.f36721f, c5005g0.m21756a().toString());
        hashMap.put("adf", Integer.valueOf(C3751Zf.m20373c(c5005g0.m21756a())));
        hashMap.put(C5199nb.f36724i, c5005g0.m21758b().toString());
        hashMap.put("mediationAdUnitId", c5005g0.m21759c());
        hashMap.put("isMultipleAdUnits", 1);
        return hashMap;
    }
}
