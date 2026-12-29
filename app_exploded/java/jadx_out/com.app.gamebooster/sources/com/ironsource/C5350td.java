package com.ironsource;

import com.ironsource.InterfaceC3384F7;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;
import p000.Ti2;

/* renamed from: com.ironsource.td */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5350td implements InterfaceC3384F7, InterfaceC3384F7.a {

    /* renamed from: a */
    private final InterfaceC3363E4 f37922a;

    /* renamed from: b */
    private final InterfaceC3743Z7 f37923b;

    /* renamed from: c */
    private final Map<String, C5296sd> f37924c;

    public C5350td(InterfaceC3363E4 interfaceC3363E4, InterfaceC3743Z7 interfaceC3743Z7) {
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        AbstractC10379bz0.m10865q(interfaceC3743Z7, "repository");
        this.f37922a = interfaceC3363E4;
        this.f37923b = interfaceC3743Z7;
        this.f37924c = new LinkedHashMap();
    }

    /* renamed from: a */
    public final Map<String, C5296sd> m24288a() {
        return this.f37924c;
    }

    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: b */
    public void mo18345b(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        if (this.f37924c.get(str) == null) {
            return;
        }
        this.f37923b.mo20348a(this.f37922a.mo18200a(), str);
    }

    /* renamed from: a */
    private final boolean m24287a(C5296sd c5296sd, String str) {
        Long mo20347a = this.f37923b.mo20347a(str);
        return mo20347a != null && this.f37922a.mo18200a() - mo20347a.longValue() < c5296sd.m23710a();
    }

    @Override // com.ironsource.InterfaceC3384F7
    /* renamed from: a */
    public C3667V3 mo18343a(String str) {
        AbstractC10379bz0.m10865q(str, "identifier");
        C5296sd c5296sd = this.f37924c.get(str);
        if (c5296sd == null) {
            return new C3667V3(false, null, 2, null);
        }
        if (m24287a(c5296sd, str)) {
            return new C3667V3(true, EnumC3703X3.f30169a);
        }
        return new C3667V3(false, null, 2, null);
    }

    @Override // com.ironsource.InterfaceC3384F7.a
    /* renamed from: a */
    public Object mo18344a(String str, EnumC3703X3 enumC3703X3, InterfaceC3348D7 interfaceC3348D7) {
        AbstractC10379bz0.m10865q(str, "identifier");
        AbstractC10379bz0.m10865q(enumC3703X3, "cappingType");
        AbstractC10379bz0.m10865q(interfaceC3348D7, "cappingConfig");
        Object mo18110b = interfaceC3348D7.mo18110b();
        boolean z = mo18110b instanceof C11411iI1;
        Ti2 ti2 = Ti2.f14964a;
        if (z) {
            Throwable m31478a = C11574jI1.m31478a(mo18110b);
            if (m31478a != null) {
                return AbstractC13426uh0.m34972o(m31478a);
            }
        } else {
            C5296sd c5296sd = (C5296sd) mo18110b;
            if (c5296sd != null) {
                this.f37924c.put(str, c5296sd);
                return ti2;
            }
        }
        return ti2;
    }
}
