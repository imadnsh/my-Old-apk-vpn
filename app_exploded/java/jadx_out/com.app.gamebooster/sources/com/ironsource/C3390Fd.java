package com.ironsource;

import com.ironsource.C5336t;
import com.ironsource.InterfaceC3762a8;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.C11574jI1;
import p000.EnumC12072mN0;

/* renamed from: com.ironsource.Fd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3390Fd {

    /* renamed from: a */
    private final C3478Kb f28443a;

    /* renamed from: b */
    private final Map<EnumC12072mN0, C5336t> f28444b;

    public C3390Fd(C3478Kb c3478Kb, Map<EnumC12072mN0, C5336t> map) {
        AbstractC10379bz0.m10865q(c3478Kb, "tools");
        AbstractC10379bz0.m10865q(map, "adFormatsConfigurations");
        this.f28443a = c3478Kb;
        this.f28444b = map;
    }

    /* renamed from: b */
    private final void m18372b(InterfaceC3762a8.a aVar, String str, EnumC12072mN0 enumC12072mN0, C5336t.b bVar) {
        EnumC3703X3 enumC3703X3 = EnumC3703X3.f30171c;
        C4912b5 m24205c = bVar.m24205c();
        m18371a(aVar.mo18230a(str, enumC12072mN0, enumC3703X3, new C3542O3(m24205c != null ? Boolean.valueOf(m24205c.m21193a()) : null, null, null, 6, null)), str, enumC12072mN0, enumC3703X3);
    }

    /* renamed from: c */
    private final void m18373c(InterfaceC3762a8.a aVar, String str, EnumC12072mN0 enumC12072mN0, C5336t.b bVar) {
        C5407wd m24207e = bVar.m24207e();
        if (m24207e != null) {
            EnumC3703X3 enumC3703X3 = EnumC3703X3.f30169a;
            m18371a(aVar.mo18230a(str, enumC12072mN0, enumC3703X3, new C3542O3(m24207e.m24605a(), m24207e.m24606b(), EnumC3685W3.f30106f)), str, enumC12072mN0, enumC3703X3);
        }
    }

    /* renamed from: a */
    public final void m18374a(InterfaceC3762a8.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "cappingService");
        for (Map.Entry<EnumC12072mN0, C5336t> entry : this.f28444b.entrySet()) {
            EnumC12072mN0 key = entry.getKey();
            for (Map.Entry<String, C5336t.b> entry2 : entry.getValue().m24202c().entrySet()) {
                String key2 = entry2.getKey();
                C5336t.b value = entry2.getValue();
                m18372b(aVar, key2, key, value);
                m18370a(aVar, key2, key, value);
                m18373c(aVar, key2, key, value);
            }
        }
    }

    /* renamed from: a */
    private final void m18370a(InterfaceC3762a8.a aVar, String str, EnumC12072mN0 enumC12072mN0, C5336t.b bVar) {
        C3595R3 m24204b = bVar.m24204b();
        if (m24204b != null) {
            EnumC3703X3 enumC3703X3 = EnumC3703X3.f30170b;
            m18371a(aVar.mo18230a(str, enumC12072mN0, enumC3703X3, new C3542O3(m24204b.m19439a(), m24204b.m19440b(), m24204b.m19441c())), str, enumC12072mN0, enumC3703X3);
        }
    }

    /* renamed from: a */
    private final void m18371a(Object obj, String str, EnumC12072mN0 enumC12072mN0, EnumC3703X3 enumC3703X3) {
        Throwable m31478a = C11574jI1.m31478a(obj);
        if (m31478a != null) {
            this.f28443a.m18875a(str, enumC12072mN0, new C3613S3().m19560a(enumC3703X3), m31478a.getMessage());
        }
    }
}
