package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C3503M0;
import com.ironsource.InterfaceC5081k0;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.lang.ref.WeakReference;
import p000.AbstractC10379bz0;

@InterfaceC3460Jb
/* renamed from: com.ironsource.y0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC5431y0 {

    /* renamed from: a */
    private final AbstractC3377F0 f38210a;

    /* renamed from: b */
    private final C4908b1 f38211b;

    /* renamed from: c */
    private InterfaceC3628T0 f38212c;

    /* renamed from: d */
    private InterfaceC3413H0 f38213d;

    /* renamed from: e */
    private final C3734Yg f38214e;

    /* renamed from: f */
    private final WeakReference<InterfaceC3592R0> f38215f;

    /* renamed from: g */
    private C5399w5 f38216g;

    /* renamed from: h */
    private final C3562P5 f38217h;

    /* renamed from: com.ironsource.y0$b */
    public static final class b implements InterfaceC5022gh {
        public b() {
        }

        @Override // com.ironsource.InterfaceC5022gh
        /* renamed from: a */
        public void mo18339a(int i, String str) {
            AbstractC10379bz0.m10865q(str, "errorReason");
            AbstractC5431y0.this.m24707a(i, str);
        }

        @Override // com.ironsource.InterfaceC5022gh
        /* renamed from: b */
        public void mo18341b(AbstractC3286A abstractC3286A) {
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            AbstractC5431y0.this.f38217h.m19310e().m19346a(C5399w5.m24564a(AbstractC5431y0.this.f38216g), AbstractC5431y0.this.m24714e().mo18273v());
            InterfaceC3628T0 m24719j = AbstractC5431y0.this.m24719j();
            if (m24719j != null) {
                m24719j.mo19652a(new C3323C0(AbstractC5431y0.this, abstractC3286A.mo17545e()));
            }
        }

        @Override // com.ironsource.InterfaceC5022gh
        /* renamed from: a */
        public void mo18340a(AbstractC3286A abstractC3286A) {
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            AbstractC5431y0.this.m24715f().m24638f().m19304a().m19076e(AbstractC5431y0.this.m24717h());
            InterfaceC3628T0 m24719j = AbstractC5431y0.this.m24719j();
            if (m24719j != null) {
                m24719j.m19653b(new C3323C0(AbstractC5431y0.this, abstractC3286A.mo17545e()));
            }
        }
    }

    public AbstractC5431y0(C5413x0 c5413x0, AbstractC3377F0 abstractC3377F0, InterfaceC3592R0 interfaceC3592R0) {
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(interfaceC3592R0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f38210a = abstractC3377F0;
        C4908b1 c4908b1 = new C4908b1(c5413x0, abstractC3377F0, C3503M0.b.MEDIATION);
        this.f38211b = c4908b1;
        this.f38214e = new C3734Yg(c4908b1, abstractC3377F0, false, m24705c(), null, null, null, null, 240, null);
        this.f38215f = new WeakReference<>(interfaceC3592R0);
        this.f38217h = c4908b1.m24638f();
        IronLog.INTERNAL.verbose("adFormat = " + abstractC3377F0.mo17624b().m21756a() + ", adUnitId = " + abstractC3377F0.mo17624b().m21759c());
    }

    /* renamed from: a */
    public abstract InterfaceC3340D mo21288a();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public InterfaceC5081k0 m24713d() {
        if (this.f38214e.m20317h()) {
            return InterfaceC5081k0.b.f35353a;
        }
        return new InterfaceC5081k0.a(null, 1, 0 == true ? 1 : 0);
    }

    /* renamed from: e */
    public final AbstractC3377F0 m24714e() {
        return this.f38210a;
    }

    /* renamed from: f */
    public final C4908b1 m24715f() {
        return this.f38211b;
    }

    /* renamed from: g */
    public final C3336Cd m24716g() {
        return this.f38210a.mo17624b().m21762f();
    }

    /* renamed from: h */
    public final String m24717h() {
        return this.f38210a.m18264m();
    }

    /* renamed from: i */
    public final InterfaceC3413H0 m24718i() {
        return this.f38213d;
    }

    /* renamed from: j */
    public final InterfaceC3628T0 m24719j() {
        return this.f38212c;
    }

    /* renamed from: k */
    public final C3734Yg m24720k() {
        return this.f38214e;
    }

    /* renamed from: c */
    private final b m24705c() {
        return new b();
    }

    /* renamed from: a */
    public final void m24708a(InterfaceC3413H0 interfaceC3413H0) {
        this.f38213d = interfaceC3413H0;
    }

    /* renamed from: b */
    public final void m24712b(InterfaceC3628T0 interfaceC3628T0) {
        this.f38212c = interfaceC3628T0;
    }

    /* renamed from: a */
    public void m24710a(InterfaceC3628T0 interfaceC3628T0) {
        AbstractC10379bz0.m10865q(interfaceC3628T0, "loadListener");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f38211b, (String) null, (String) null, 3, (Object) null));
        this.f38211b.m21165a(mo21290b());
        this.f38212c = interfaceC3628T0;
        this.f38217h.m19306a(this.f38210a.mo18273v());
        this.f38216g = new C5399w5();
        this.f38214e.m20308a(mo21288a());
    }

    /* renamed from: b */
    public C3287A0 mo21290b() {
        return new C3287A0(this.f38210a.mo17624b());
    }

    /* renamed from: com.ironsource.y0$a */
    public class a implements InterfaceC3358E {
        public a() {
        }

        @Override // com.ironsource.InterfaceC3358E
        /* renamed from: a */
        public void mo18168a(AbstractC3286A abstractC3286A, IronSourceError ironSourceError) {
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            AbstractC10379bz0.m10865q(ironSourceError, "error");
            IronLog.INTERNAL.verbose(AbstractC5431y0.this.m24706a(abstractC3286A.m17556q()));
            AbstractC5431y0.this.f38217h.m19304a().m19066a(AbstractC5431y0.this.m24717h(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), null);
            InterfaceC3413H0 m24718i = AbstractC5431y0.this.m24718i();
            if (m24718i != null) {
                m24718i.mo18501c(ironSourceError);
            }
        }

        @Override // com.ironsource.InterfaceC3358E
        /* renamed from: b */
        public void mo18169b(AbstractC3286A abstractC3286A) {
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            IronLog.INTERNAL.verbose(AbstractC5431y0.this.m24706a(abstractC3286A.m17556q()));
            AbstractC5431y0.this.m24720k().m20316g(abstractC3286A);
            AbstractC5431y0.this.f38217h.m19304a().m19078g(AbstractC5431y0.this.m24717h());
            AbstractC5431y0.this.m24715f().m21172l().mo21299b(AbstractC5431y0.this.m24714e().mo17624b().m21756a());
        }

        @Override // com.ironsource.InterfaceC3358E
        /* renamed from: a */
        public void mo18167a(AbstractC3286A abstractC3286A) {
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            AbstractC5431y0.this.f38217h.m19304a().m19065a(AbstractC5431y0.this.m24717h());
            InterfaceC3592R0 interfaceC3592R0 = (InterfaceC3592R0) AbstractC5431y0.this.f38215f.get();
            if (interfaceC3592R0 != null) {
                interfaceC3592R0.mo19316e();
            }
        }
    }

    /* renamed from: a */
    public final void m24709a(InterfaceC3448J interfaceC3448J, InterfaceC3413H0 interfaceC3413H0) {
        AbstractC10379bz0.m10865q(interfaceC3448J, "adInstancePresenter");
        AbstractC10379bz0.m10865q(interfaceC3413H0, "displayListener");
        this.f38213d = interfaceC3413H0;
        this.f38214e.m20309a(interfaceC3448J, false);
    }

    /* renamed from: a */
    public final void m24711a(boolean z) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f38211b, (String) null, (String) null, 3, (Object) null));
        this.f38214e.m20313c();
        if (z) {
            this.f38211b.m24638f().m19310e().m19338a(this.f38211b.m24639g());
        }
    }

    /* renamed from: a */
    public final void m24707a(int i, String str) {
        AbstractC10379bz0.m10865q(str, "errorReason");
        IronLog.INTERNAL.verbose(m24706a("errorCode = " + i + ", errorReason = " + str));
        this.f38217h.m19310e().m19342a(C5399w5.m24564a(this.f38216g), i, str, this.f38210a.mo18273v());
        InterfaceC3628T0 interfaceC3628T0 = this.f38212c;
        if (interfaceC3628T0 != null) {
            interfaceC3628T0.mo19654b(new IronSourceError(i, str));
        }
    }

    /* renamed from: a */
    public final String m24706a(String str) {
        return C5413x0.m24624a(this.f38211b, str, (String) null, 2, (Object) null);
    }
}
