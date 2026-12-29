package com.ironsource;

import android.text.TextUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.AbstractC5431y0;
import com.ironsource.C3503M0;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import p000.AbstractC10379bz0;
import p000.C10502cl2;
import p000.C12400oN0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.c3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C4929c3 extends AbstractC5431y0 {

    /* renamed from: i */
    private final C5235p9 f34589i;

    /* renamed from: j */
    private final WeakReference<InterfaceC4989f3> f34590j;

    /* renamed from: k */
    private final a f34591k;

    /* renamed from: l */
    private final C4948d3 f34592l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4929c3(C5413x0 c5413x0, C4948d3 c4948d3, InterfaceC4989f3 interfaceC4989f3, C5235p9 c5235p9) {
        super(c5413x0, c4948d3, interfaceC4989f3);
        String format;
        int m18558b;
        AbstractC10379bz0.m10865q(c5413x0, "tools");
        AbstractC10379bz0.m10865q(c4948d3, "adUnitData");
        AbstractC10379bz0.m10865q(interfaceC4989f3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(c5235p9, "impressionDataListenerHolder");
        this.f34589i = c5235p9;
        this.f34590j = new WeakReference<>(interfaceC4989f3);
        this.f34591k = new a();
        this.f34592l = c4948d3;
        C3336Cd m24716g = m24716g();
        IronLog.INTERNAL.verbose("placement = " + m24716g);
        if (m24716g == null || TextUtils.isEmpty(m24716g.m18020c())) {
            format = String.format("can't load banner - %s", Arrays.copyOf(new Object[]{m24716g == null ? "placement is null" : "placement name is empty"}, 1));
            m18558b = C3431I0.m18558b(c4948d3.mo17624b().m21756a());
        } else {
            format = null;
            m18558b = 510;
        }
        if (format != null) {
            IronLog.API.error(m24706a(format));
            m24707a(m18558b, format);
        }
    }

    /* renamed from: l */
    private final ISBannerSize m21287l() {
        return m24715f().m24627a(this.f34592l.mo17624b().m20407i());
    }

    /* renamed from: a */
    public final void m21289a(InterfaceC3626Sg interfaceC3626Sg, InterfaceC3413H0 interfaceC3413H0) {
        AbstractC10379bz0.m10865q(interfaceC3413H0, "displayListener");
        if (interfaceC3626Sg != null) {
            m24709a(new C3684W2(interfaceC3626Sg), interfaceC3413H0);
        }
    }

    @Override // com.ironsource.AbstractC5431y0
    /* renamed from: b */
    public C3287A0 mo21290b() {
        return new C5065j3(this.f34592l.mo17624b(), m21283a(m21287l()));
    }

    @Override // com.ironsource.AbstractC5431y0
    /* renamed from: a */
    public InterfaceC3340D mo21288a() {
        return new C10502cl2(this, 5);
    }

    /* renamed from: com.ironsource.c3$a */
    public final class a extends AbstractC5431y0.a implements InterfaceC3648U2 {
        public a() {
            super();
        }

        @Override // com.ironsource.InterfaceC3648U2
        /* renamed from: a */
        public void mo19840a(C3612S2 c3612s2) {
            AbstractC10379bz0.m10865q(c3612s2, C3415H2.f28555p);
            IronLog.INTERNAL.verbose(C4929c3.this.m24706a(c3612s2.m17556q()));
            InterfaceC4989f3 interfaceC4989f3 = (InterfaceC4989f3) C4929c3.this.f34590j.get();
            if (interfaceC4989f3 != null) {
                interfaceC4989f3.mo19393g();
            }
        }

        @Override // com.ironsource.AbstractC5431y0.a, com.ironsource.InterfaceC3358E
        /* renamed from: b */
        public void mo18169b(AbstractC3286A abstractC3286A) {
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            super.mo18169b(abstractC3286A);
            C12400oN0 mo17545e = abstractC3286A.mo17545e();
            C4929c3.this.f34589i.m23404a(mo17545e);
            InterfaceC3413H0 m24718i = C4929c3.this.m24718i();
            if (m24718i != null) {
                m24718i.mo18500a(mo17545e);
            }
        }

        @Override // com.ironsource.InterfaceC3648U2
        /* renamed from: c */
        public void mo19842c(C3612S2 c3612s2) {
            AbstractC10379bz0.m10865q(c3612s2, C3415H2.f28555p);
            IronLog.INTERNAL.verbose(C4929c3.this.m24706a(c3612s2.m17556q()));
            InterfaceC4989f3 interfaceC4989f3 = (InterfaceC4989f3) C4929c3.this.f34590j.get();
            if (interfaceC4989f3 != null) {
                interfaceC4989f3.mo19394h();
            }
        }

        @Override // com.ironsource.InterfaceC3648U2
        /* renamed from: b */
        public void mo19841b(C3612S2 c3612s2) {
            AbstractC10379bz0.m10865q(c3612s2, C3415H2.f28555p);
            IronLog.INTERNAL.verbose(C4929c3.this.m24706a(c3612s2.m17556q()));
            InterfaceC4989f3 interfaceC4989f3 = (InterfaceC4989f3) C4929c3.this.f34590j.get();
            if (interfaceC4989f3 != null) {
                interfaceC4989f3.mo19396j();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final AbstractC3286A m21282a(C4929c3 c4929c3, C3304B c3304b, C3412H c3412h) {
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        AbstractC10379bz0.m10865q(c3412h, "adInstancePayload");
        return new C3612S2(new C4908b1(c4929c3.m24715f(), C3503M0.b.PROVIDER), c3304b, c3412h, c4929c3.f34591k);
    }

    /* renamed from: a */
    private final ISBannerSize m21283a(ISBannerSize iSBannerSize) {
        if (!iSBannerSize.isSmart()) {
            return iSBannerSize;
        }
        if (AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext())) {
            return C5166j.m22781a();
        }
        return ISBannerSize.BANNER;
    }
}
