package com.ironsource;

import com.ironsource.C5336t;
import com.ironsource.InterfaceC3384F7;
import java.util.Iterator;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.C11574jI1;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.D0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3341D0 implements InterfaceC3649U3 {

    /* renamed from: a */
    private final C3478Kb f28228a;

    /* renamed from: b */
    private final Map<EnumC12072mN0, C5336t> f28229b;

    public C3341D0(C3478Kb c3478Kb, Map<EnumC12072mN0, C5336t> map) {
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        AbstractC10379bz0.m10865q(map, "adFormatsConfigurations");
        this.f28228a = c3478Kb;
        this.f28229b = map;
    }

    /* renamed from: b */
    private final void m17958b(InterfaceC3384F7.a aVar, String str, C5336t.b bVar) {
        C5407wd m24207e = bVar.m24207e();
        if (m24207e != null) {
            EnumC3703X3 enumC3703X3 = EnumC3703X3.f30169a;
            m17957a(aVar.mo18344a(str, enumC3703X3, new C3542O3(m24207e.m24605a(), m24207e.m24606b(), m24207e.m24607c())), str, enumC3703X3);
        }
    }

    @Override // com.ironsource.InterfaceC3649U3
    /* renamed from: a */
    public void mo17959a(InterfaceC3384F7.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "cappingService");
        Iterator<Map.Entry<EnumC12072mN0, C5336t>> it = this.f28229b.entrySet().iterator();
        while (it.hasNext()) {
            for (Map.Entry<String, C5336t.b> entry : it.next().getValue().m24200a().entrySet()) {
                String key = entry.getKey();
                C5336t.b value = entry.getValue();
                m17956a(aVar, key, value);
                m17958b(aVar, key, value);
            }
        }
    }

    /* renamed from: a */
    private final void m17956a(InterfaceC3384F7.a aVar, String str, C5336t.b bVar) {
        C3595R3 m24204b = bVar.m24204b();
        if (m24204b != null) {
            EnumC3703X3 enumC3703X3 = EnumC3703X3.f30170b;
            m17957a(aVar.mo18344a(str, enumC3703X3, new C3542O3(m24204b.m19439a(), m24204b.m19440b(), m24204b.m19441c())), str, enumC3703X3);
        }
    }

    /* renamed from: a */
    private final void m17957a(Object obj, String str, EnumC3703X3 enumC3703X3) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a != null) {
            this.f28228a.m18874a(str, new C3613S3().m19560a(enumC3703X3), m31478a.getMessage());
        }
    }
}
