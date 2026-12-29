package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.sdk.utils.SDKUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.OI1;
import p000.PI1;

/* renamed from: com.ironsource.ve */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5389ve implements InterfaceC3711Xb {

    /* renamed from: a */
    private final PI1 f38102a;

    /* renamed from: b */
    private final OI1 f38103b;

    /* renamed from: c */
    private final InterfaceC5123m1 f38104c;

    /* renamed from: d */
    private final InterfaceC5432y1 f38105d;

    public C5389ve(PI1 pi1, OI1 oi1, InterfaceC5123m1 interfaceC5123m1, InterfaceC5432y1 interfaceC5432y1) {
        AbstractC10379bz0.m10865q(pi1, "adRequest");
        AbstractC10379bz0.m10865q(oi1, "publisherListener");
        AbstractC10379bz0.m10865q(interfaceC5123m1, "adapterConfigProvider");
        AbstractC10379bz0.m10865q(interfaceC5432y1, "analyticsFactory");
        this.f38102a = pi1;
        this.f38103b = oi1;
        this.f38104c = interfaceC5123m1;
        this.f38105d = interfaceC5432y1;
    }

    @Override // com.ironsource.InterfaceC3711Xb
    /* renamed from: a */
    public InterfaceC3657Ub mo19848a() throws Exception {
        IronSourceError m18812d;
        String str = this.f38102a.f11468a;
        String sDKVersion = SDKUtils.getSDKVersion();
        AbstractC10379bz0.m10864p(sDKVersion, "getSDKVersion(...)");
        InterfaceC5450z1 mo24641a = this.f38105d.mo24641a(new C5338t1(sDKVersion, str, IronSource.EnumC5137a.REWARDED_VIDEO, false, false, false, 56, null));
        try {
            boolean z = C3371Ec.f28340e.m18227a().m18223c().get();
            PI1 pi1 = this.f38102a;
            C3675Vb mo20081a = new C3693Wb(pi1.f11469b, pi1.f11470c, this.f38104c, z).mo20081a();
            new C5351te(mo20081a).mo19366a();
            C3587Qc c3587Qc = new C3587Qc();
            PI1 pi12 = this.f38102a;
            C3379F2 c3379f2 = new C3379F2(pi12.f11469b, pi12.f11470c);
            PI1 pi13 = this.f38102a;
            AbstractC10379bz0.m10862n(mo20081a);
            C5032h8 c5032h8 = C5032h8.f35160a;
            return new C5332se(pi13, mo20081a, new C5370ue(c5032h8, this.f38103b), c3379f2, c3587Qc, mo24641a, new C5202ne(mo24641a, c5032h8.m21897e()), null, null, 384, null);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            if (e instanceof C3517Me) {
                m18812d = ((C3517Me) e).m19059a();
            } else {
                C3472K5 c3472k5 = C3472K5.f28828a;
                String message = e.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                m18812d = c3472k5.m18812d(message);
            }
            return new C3508M5(this.f38102a, new C5370ue(C5032h8.f35160a, this.f38103b), mo24641a, m18812d);
        }
    }

    public /* synthetic */ C5389ve(PI1 pi1, OI1 oi1, InterfaceC5123m1 interfaceC5123m1, InterfaceC5432y1 interfaceC5432y1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(pi1, oi1, interfaceC5123m1, (i & 8) != 0 ? new C5414x1(IronSource.EnumC5137a.REWARDED_VIDEO) : interfaceC5432y1);
    }
}
