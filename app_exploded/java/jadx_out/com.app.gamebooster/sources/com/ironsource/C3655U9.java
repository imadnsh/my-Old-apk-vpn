package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.C9458Oy0;
import p000.InterfaceC9404Ny0;

/* renamed from: com.ironsource.U9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3655U9 implements InterfaceC3711Xb {

    /* renamed from: a */
    private final C9458Oy0 f29975a;

    /* renamed from: b */
    private final InterfaceC9404Ny0 f29976b;

    /* renamed from: c */
    private final InterfaceC5123m1 f29977c;

    /* renamed from: d */
    private final InterfaceC5432y1 f29978d;

    public C3655U9(C9458Oy0 c9458Oy0, InterfaceC9404Ny0 interfaceC9404Ny0, InterfaceC5123m1 interfaceC5123m1, InterfaceC5432y1 interfaceC5432y1) {
        AbstractC10379bz0.m10865q(c9458Oy0, "adRequest");
        AbstractC10379bz0.m10865q(interfaceC9404Ny0, "publisherListener");
        AbstractC10379bz0.m10865q(interfaceC5123m1, "adapterConfigProvider");
        AbstractC10379bz0.m10865q(interfaceC5432y1, "analyticsFactory");
        this.f29975a = c9458Oy0;
        this.f29976b = interfaceC9404Ny0;
        this.f29977c = interfaceC5123m1;
        this.f29978d = interfaceC5432y1;
    }

    @Override // com.ironsource.InterfaceC3711Xb
    /* renamed from: a */
    public InterfaceC3657Ub mo19848a() throws Exception {
        IronSourceError m18807b;
        String str = this.f29975a.f11283a;
        String sDKVersion = SDKUtils.getSDKVersion();
        AbstractC10379bz0.m10864p(sDKVersion, "getSDKVersion(...)");
        InterfaceC5450z1 mo24641a = this.f29978d.mo24641a(new C5338t1(sDKVersion, str, IronSource.EnumC5137a.INTERSTITIAL, false, false, false, 56, null));
        try {
            boolean z = C3371Ec.f28340e.m18227a().m18223c().get();
            C9458Oy0 c9458Oy0 = this.f29975a;
            C3675Vb mo20081a = new C3693Wb(c9458Oy0.f11284b, c9458Oy0.f11285c, this.f29977c, z).mo20081a();
            new C3619S9(mo20081a).mo19366a();
            C3587Qc c3587Qc = new C3587Qc();
            C9458Oy0 c9458Oy02 = this.f29975a;
            C3379F2 c3379f2 = new C3379F2(c9458Oy02.f11284b, c9458Oy02.f11285c);
            C9458Oy0 c9458Oy03 = this.f29975a;
            AbstractC10379bz0.m10862n(mo20081a);
            C5032h8 c5032h8 = C5032h8.f35160a;
            return new C3601R9(c9458Oy03, mo20081a, new C3637T9(c5032h8, this.f29976b), c3379f2, c3587Qc, mo24641a, new C3530N9(mo24641a, c5032h8.m21897e()), null, null, 384, null);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            if (e instanceof C3517Me) {
                m18807b = ((C3517Me) e).m19059a();
            } else {
                C3472K5 c3472k5 = C3472K5.f28828a;
                String message = e.getMessage();
                if (message == null) {
                    message = "unknown error";
                }
                m18807b = c3472k5.m18807b(message);
            }
            return new C3490L5(this.f29975a, new C3637T9(C5032h8.f35160a, this.f29976b), mo24641a, m18807b);
        }
    }

    public /* synthetic */ C3655U9(C9458Oy0 c9458Oy0, InterfaceC9404Ny0 interfaceC9404Ny0, InterfaceC5123m1 interfaceC5123m1, InterfaceC5432y1 interfaceC5432y1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c9458Oy0, interfaceC9404Ny0, interfaceC5123m1, (i & 8) != 0 ? new C5414x1(IronSource.EnumC5137a.INTERSTITIAL) : interfaceC5432y1);
    }
}
