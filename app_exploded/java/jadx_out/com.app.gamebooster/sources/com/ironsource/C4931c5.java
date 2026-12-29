package com.ironsource;

import com.ironsource.InterfaceC3384F7;
import java.util.concurrent.ConcurrentHashMap;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.Ti2;

/* renamed from: com.ironsource.c5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C4931c5 implements InterfaceC3384F7, InterfaceC3384F7.a {

    /* renamed from: a */
    private final ConcurrentHashMap<String, C3740Z4> f34599a = new ConcurrentHashMap<>();

    @Override // com.ironsource.InterfaceC3384F7
    /* renamed from: a */
    public C3667V3 mo18343a(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        C3740Z4 c3740z4 = this.f34599a.get(str);
        return (c3740z4 == null || c3740z4.m20335a()) ? new C3667V3(false, null, 2, null) : new C3667V3(true, EnumC3703X3.f30171c);
    }

    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: b */
    public void mo18345b(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
    }

    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: a */
    public Object mo18344a(String str, EnumC3703X3 enumC3703X3, InterfaceC3348D7 interfaceC3348D7) {
        AbstractC10379bz0.m10865q(str, "identifier");
        AbstractC10379bz0.m10865q(enumC3703X3, "cappingType");
        AbstractC10379bz0.m10865q(interfaceC3348D7, "cappingConfig");
        Object mo18109a = interfaceC3348D7.mo18109a();
        boolean z = mo18109a instanceof C11411iI1;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            Throwable m31478a = C11574jI1.m31478a(mo18109a);
            if (m31478a != null) {
                return AbstractC13426uh0.m34972o(m31478a);
            }
        } else {
            C3740Z4 c3740z4 = (C3740Z4) mo18109a;
            if (c3740z4 != null) {
                this.f34599a.put(str, c3740z4);
                return ti2;
            }
        }
        return ti2;
    }
}
