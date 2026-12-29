package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C0599J5;
import p000.C1706Zl;
import p000.InterfaceC1640Yl;

/* renamed from: com.ironsource.u3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5359u3 implements InterfaceC3711Xb {

    /* renamed from: a */
    private final C1706Zl f37956a;

    /* renamed from: b */
    private final InterfaceC1640Yl f37957b;

    /* renamed from: c */
    private final InterfaceC5123m1 f37958c;

    /* renamed from: d */
    private final InterfaceC5432y1 f37959d;

    public C5359u3(C1706Zl c1706Zl, InterfaceC1640Yl interfaceC1640Yl, InterfaceC5123m1 interfaceC5123m1, InterfaceC5432y1 interfaceC5432y1) {
        AbstractC10379bz0.m10865q(c1706Zl, "adRequest");
        AbstractC10379bz0.m10865q(interfaceC1640Yl, "publisherListener");
        AbstractC10379bz0.m10865q(interfaceC5123m1, "adapterConfigProvider");
        AbstractC10379bz0.m10865q(interfaceC5432y1, "analyticsFactory");
        this.f37956a = c1706Zl;
        this.f37957b = interfaceC1640Yl;
        this.f37958c = interfaceC5123m1;
        this.f37959d = interfaceC5432y1;
    }

    @Override // com.ironsource.InterfaceC3711Xb
    /* renamed from: a */
    public InterfaceC3657Ub mo19848a() throws Exception {
        IronSourceError m18804a;
        String str = this.f37956a.f19559a;
        String sDKVersion = SDKUtils.getSDKVersion();
        AbstractC10379bz0.m10864p(sDKVersion, "getSDKVersion(...)");
        InterfaceC5450z1 mo24641a = this.f37959d.mo24641a(new C5338t1(sDKVersion, str, IronSource.EnumC5137a.BANNER, false, false, false, 56, null));
        try {
            boolean z = C3371Ec.f28340e.m18227a().m18223c().get();
            C1706Zl c1706Zl = this.f37956a;
            C3675Vb mo20081a = new C3693Wb(c1706Zl.f19560b, c1706Zl.f19562d, this.f37958c, z).mo20081a();
            new C5286s3(mo20081a, this.f37956a.f19561c).mo19366a();
            C3587Qc c3587Qc = new C3587Qc();
            C1706Zl c1706Zl2 = this.f37956a;
            C3379F2 c3379f2 = new C3379F2(c1706Zl2.f19560b, c1706Zl2.f19562d);
            C1706Zl c1706Zl3 = this.f37956a;
            C0599J5 c0599j5 = c1706Zl3.f19561c;
            AbstractC10379bz0.m10862n(mo20081a);
            C5032h8 c5032h8 = C5032h8.f35160a;
            return new C5267r3(c1706Zl3, c0599j5, c3379f2, mo20081a, c3587Qc, mo24641a, new C5340t3(c5032h8, this.f37957b), new C3738Z2(mo24641a, c5032h8.m21897e()), null, null, 768, null);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            if (e instanceof C3517Me) {
                m18804a = ((C3517Me) e).m19059a();
            } else {
                C3472K5 c3472k5 = C3472K5.f28828a;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                m18804a = c3472k5.m18804a(message);
            }
            return new C3454J5(m18804a, new C5340t3(C5032h8.f35160a, this.f37957b), mo24641a);
        }
    }

    public /* synthetic */ C5359u3(C1706Zl c1706Zl, InterfaceC1640Yl interfaceC1640Yl, InterfaceC5123m1 interfaceC5123m1, InterfaceC5432y1 interfaceC5432y1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1706Zl, interfaceC1640Yl, interfaceC5123m1, (i & 8) != 0 ? new C5414x1(IronSource.EnumC5137a.BANNER) : interfaceC5432y1);
    }
}
