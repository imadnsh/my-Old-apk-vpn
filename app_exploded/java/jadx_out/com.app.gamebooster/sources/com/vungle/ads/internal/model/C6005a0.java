package com.vungle.ads.internal.model;

import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC13356uC0;
import p000.C10908fC0;
import p000.C12493ow0;
import p000.C13488v12;
import p000.OB0;
import p000.QB0;

/* renamed from: com.vungle.ads.internal.model.a0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C6005a0 extends AbstractC13356uC0 {

    /* renamed from: a */
    public static final C6005a0 f41941a = new C6005a0();

    public C6005a0() {
        super(AbstractC10379bz0.m10848c(AbstractC10379bz0.m10844a(C13488v12.f58779a)));
    }

    @Override // p000.AbstractC13356uC0
    public final OB0 transformDeserialize(OB0 ob0) {
        AbstractC10379bz0.m10865q(ob0, "element");
        C12493ow0 c12493ow0 = QB0.f12289a;
        C10908fC0 c10908fC0 = ob0 instanceof C10908fC0 ? (C10908fC0) ob0 : null;
        if (c10908fC0 == null) {
            QB0.m5935c(ob0, "JsonObject");
            throw null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : c10908fC0.f44791a.entrySet()) {
            if (!AbstractC10379bz0.m10859k((String) entry.getKey(), "moat")) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return new C10908fC0(linkedHashMap);
    }
}
