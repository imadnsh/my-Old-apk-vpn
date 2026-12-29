package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.AbstractC3394G;
import com.ironsource.AbstractC5086k5;
import com.ironsource.C3639Tb;
import com.ironsource.InterfaceC3363E4;
import com.ironsource.InterfaceC5243ph;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8323vk;
import p000.C12994s00;

@InterfaceC3460Jb
/* renamed from: com.ironsource.Yg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C3734Yg implements InterfaceC3376F, InterfaceC5060ih, C3639Tb.a {

    /* renamed from: a */
    private final C4908b1 f30285a;

    /* renamed from: b */
    private final AbstractC3377F0 f30286b;

    /* renamed from: c */
    private final InterfaceC5022gh f30287c;

    /* renamed from: d */
    private final InterfaceC3641Td f30288d;

    /* renamed from: e */
    private final InterfaceC3358E f30289e;

    /* renamed from: f */
    private final InterfaceC3697Wf f30290f;

    /* renamed from: g */
    private final InterfaceC3363E4 f30291g;

    /* renamed from: h */
    private final InterfaceC5243ph f30292h;

    /* renamed from: i */
    private final AbstractC4924bh f30293i;

    /* renamed from: j */
    private AbstractC3394G f30294j;

    /* renamed from: k */
    private C3639Tb f30295k;

    /* renamed from: l */
    private boolean f30296l;

    /* renamed from: m */
    private AbstractC5079jh f30297m;

    /* renamed from: n */
    private final List<AbstractC3286A> f30298n;

    /* renamed from: o */
    private AbstractC3286A f30299o;

    /* renamed from: p */
    private boolean f30300p;

    /* renamed from: q */
    private boolean f30301q;

    /* renamed from: r */
    private int f30302r;

    public C3734Yg(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, boolean z, InterfaceC5022gh interfaceC5022gh, InterfaceC3641Td interfaceC3641Td, InterfaceC3358E interfaceC3358E, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(interfaceC5022gh, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        AbstractC10379bz0.m10865q(interfaceC3697Wf, "taskScheduler");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f30285a = c4908b1;
        this.f30286b = abstractC3377F0;
        this.f30287c = interfaceC5022gh;
        this.f30288d = interfaceC3641Td;
        this.f30289e = interfaceC3358E;
        this.f30290f = interfaceC3697Wf;
        this.f30291g = interfaceC3363E4;
        this.f30292h = InterfaceC5243ph.a.f37040a.m23419a(z, this);
        this.f30293i = AbstractC4924bh.f34563d.m21256a(c4908b1, abstractC3377F0);
        this.f30298n = new ArrayList();
    }

    /* renamed from: e */
    private final List<AbstractC3286A> m20300e() {
        AbstractC3394G.c m18391c;
        List<AbstractC3286A> m18407d;
        AbstractC3394G abstractC3394G = this.f30294j;
        return (abstractC3394G == null || (m18391c = abstractC3394G.m18391c()) == null || (m18407d = m18391c.m18407d()) == null) ? C12994s00.f56619a : m18407d;
    }

    /* renamed from: f */
    private final void m20302f(AbstractC3286A abstractC3286A) {
        AbstractC5079jh abstractC5079jh = this.f30297m;
        if (abstractC5079jh != null) {
            abstractC5079jh.mo19364b(abstractC3286A);
        }
        this.f30287c.mo18341b(abstractC3286A);
    }

    /* renamed from: g */
    private final boolean m20303g() {
        return this.f30295k == null || this.f30296l;
    }

    /* renamed from: i */
    private final boolean m20304i() {
        return this.f30299o != null;
    }

    /* renamed from: j */
    private final void m20305j() {
        AbstractC3394G abstractC3394G = this.f30294j;
        m20293a(abstractC3394G != null ? abstractC3394G.m18392d() : null);
    }

    /* renamed from: c */
    public final void m20313c() {
        this.f30300p = true;
        C3639Tb c3639Tb = this.f30295k;
        if (c3639Tb != null) {
            c3639Tb.m19784b();
        }
        AbstractC3286A abstractC3286A = this.f30299o;
        if (abstractC3286A != null) {
            abstractC3286A.mo17540b();
        }
    }

    /* renamed from: d */
    public final AbstractC3286A m20314d() {
        AbstractC3394G.c m18391c;
        AbstractC3394G abstractC3394G = this.f30294j;
        if (abstractC3394G == null || (m18391c = abstractC3394G.m18391c()) == null) {
            return null;
        }
        return m18391c.m18406c();
    }

    /* renamed from: h */
    public final boolean m20317h() {
        if (!m20303g()) {
            return false;
        }
        Iterator<AbstractC3286A> it = this.f30298n.iterator();
        while (it.hasNext()) {
            if (it.next().m17528B()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: d */
    private final void m20299d(AbstractC3286A abstractC3286A) {
        if (this.f30300p || m20304i()) {
            if (!abstractC3286A.m17527A()) {
                abstractC3286A.mo17543c();
                return;
            }
            InterfaceC3641Td interfaceC3641Td = this.f30288d;
            if (interfaceC3641Td != null) {
                interfaceC3641Td.mo19630a(this.f30286b.mo17624b().m21759c(), false);
                return;
            }
            return;
        }
        InterfaceC3358E interfaceC3358E = this.f30289e;
        if (interfaceC3358E != null) {
            abstractC3286A.m17533a(interfaceC3358E);
        }
        AbstractC5079jh abstractC5079jh = this.f30297m;
        if (abstractC5079jh != null) {
            abstractC5079jh.mo19363a(abstractC3286A);
        }
        this.f30298n.add(abstractC3286A);
        C3639Tb c3639Tb = this.f30295k;
        if (c3639Tb == null) {
            m20298c(abstractC3286A);
        } else if (this.f30296l) {
            m20301e(abstractC3286A);
        } else {
            c3639Tb.m19786d(abstractC3286A);
        }
    }

    /* renamed from: e */
    private final void m20301e(AbstractC3286A abstractC3286A) {
        AbstractC3394G abstractC3394G = this.f30294j;
        if (abstractC3394G == null || !abstractC3394G.m18389a(abstractC3286A)) {
            return;
        }
        this.f30287c.mo18340a(abstractC3286A);
    }

    @Override // com.ironsource.InterfaceC3376F
    /* renamed from: b */
    public void mo18248b(AbstractC3286A abstractC3286A) {
        InterfaceC3641Td interfaceC3641Td;
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        this.f30302r--;
        m20299d(abstractC3286A);
        if (this.f30302r > 0 || !this.f30301q || (interfaceC3641Td = this.f30288d) == null) {
            return;
        }
        interfaceC3641Td.mo19630a(this.f30286b.mo17624b().m21759c(), false);
    }

    /* renamed from: g */
    public final void m20316g(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC5079jh abstractC5079jh = this.f30297m;
        if (abstractC5079jh != null) {
            abstractC5079jh.m22129a(abstractC3286A, this.f30286b.m18264m(), this.f30286b.m18267p());
        }
    }

    /* renamed from: f */
    public final EnumC5000fe m20315f() {
        return this.f30292h.mo23081b();
    }

    /* renamed from: c */
    private final void m20298c(AbstractC3286A abstractC3286A) {
        if (this.f30298n.size() == 1) {
            m20302f(abstractC3286A);
        } else {
            m20301e(abstractC3286A);
        }
    }

    /* renamed from: a */
    public final void m20308a(InterfaceC3340D interfaceC3340D) {
        AbstractC10379bz0.m10865q(interfaceC3340D, "adInstanceFactory");
        this.f30293i.mo18927a(interfaceC3340D, new a());
    }

    /* renamed from: com.ironsource.Yg$a */
    public static final class a implements InterfaceC4943ch {
        public a() {
        }

        @Override // com.ironsource.InterfaceC4943ch
        /* renamed from: a */
        public void mo20319a(C4962dh c4962dh) {
            boolean z;
            AbstractC10379bz0.m10865q(c4962dh, "waterfallInstances");
            if (C3734Yg.this.f30300p) {
                return;
            }
            C3734Yg c3734Yg = C3734Yg.this;
            List<AbstractC3286A> m21551b = c4962dh.m21551b();
            if (!(m21551b instanceof Collection) || !m21551b.isEmpty()) {
                Iterator<T> it = m21551b.iterator();
                while (it.hasNext()) {
                    if (((AbstractC3286A) it.next()).m17527A()) {
                        z = true;
                        break;
                    }
                }
            }
            z = false;
            c3734Yg.f30301q = z;
            C3734Yg.this.m20296a(c4962dh);
        }

        @Override // com.ironsource.InterfaceC4943ch
        /* renamed from: a */
        public void mo20318a(int i, String str) {
            AbstractC10379bz0.m10865q(str, "errorReason");
            if (C3734Yg.this.f30300p) {
                return;
            }
            C3734Yg.this.f30287c.mo18339a(i, str);
        }
    }

    /* renamed from: b */
    public final void m20312b() {
        this.f30292h.mo23079a();
    }

    /* renamed from: a */
    public final void m20309a(InterfaceC3448J interfaceC3448J, boolean z) {
        AbstractC5079jh abstractC5079jh;
        AbstractC10379bz0.m10865q(interfaceC3448J, "adInstancePresenter");
        AbstractC3286A mo23082c = this.f30292h.mo23082c();
        if (mo23082c != null) {
            mo23082c.m17542b(z);
            this.f30292h.mo23080a(mo23082c);
            if (!z && (abstractC5079jh = this.f30297m) != null) {
                abstractC5079jh.m22130a(mo23082c, m20300e());
            }
            mo23082c.mo17536a(interfaceC3448J);
        }
    }

    public /* synthetic */ C3734Yg(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, boolean z, InterfaceC5022gh interfaceC5022gh, InterfaceC3641Td interfaceC3641Td, InterfaceC3358E interfaceC3358E, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3363E4 interfaceC3363E4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4908b1, abstractC3377F0, z, interfaceC5022gh, (i & 16) != 0 ? null : interfaceC3641Td, (i & 32) != 0 ? null : interfaceC3358E, (i & 64) != 0 ? new C3679Vf(null, null, null, 7, null) : interfaceC3697Wf, (i & 128) != 0 ? new InterfaceC3363E4.a() : interfaceC3363E4);
    }

    @Override // com.ironsource.C3639Tb.a
    /* renamed from: a */
    public void mo19787a(AbstractC3286A abstractC3286A, C3621Sb c3621Sb) {
        AbstractC10379bz0.m10865q(abstractC3286A, "instanceToDeliver");
        AbstractC10379bz0.m10865q(c3621Sb, "result");
        this.f30296l = true;
        m20302f(abstractC3286A);
        this.f30285a.m24638f().m19313h().m18454a(c3621Sb);
    }

    @Override // com.ironsource.InterfaceC3376F
    /* renamed from: a */
    public void mo18247a(IronSourceError ironSourceError, AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        this.f30302r--;
        if (this.f30300p) {
            return;
        }
        m20305j();
        C3639Tb c3639Tb = this.f30295k;
        if (c3639Tb != null) {
            c3639Tb.m19785c(abstractC3286A);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m20296a(C4962dh c4962dh) {
        C3734Yg c3734Yg;
        C3639Tb c3639Tb;
        AbstractC3394G m18393a = AbstractC3394G.f28453c.m18393a(this.f30286b, c4962dh);
        this.f30294j = m18393a;
        this.f30297m = AbstractC5079jh.f35345c.m22131a(this.f30285a, this.f30286b, this.f30293i.mo18926a(), c4962dh, m18393a);
        AbstractC3394G.b m18392d = m18393a.m18392d();
        C3603Rb m18261i = this.f30286b.m18261i();
        if (m18261i != null) {
            c3734Yg = this;
            c3639Tb = new C3639Tb(m18261i, m18392d.m18394a(), c3734Yg, this.f30290f, this.f30291g);
        } else {
            c3734Yg = this;
            c3639Tb = null;
        }
        c3734Yg.f30295k = c3639Tb;
        m20293a(m18392d);
    }

    /* renamed from: a */
    private final void m20293a(AbstractC3394G.b bVar) {
        if (bVar != null && !bVar.m18399e()) {
            if (bVar.m18400f()) {
                AbstractC5079jh abstractC5079jh = this.f30297m;
                if (abstractC5079jh != null) {
                    abstractC5079jh.mo19362a();
                    return;
                }
                return;
            }
            for (AbstractC3286A abstractC3286A : bVar.m18394a()) {
                this.f30302r++;
                if (abstractC3286A.m17527A()) {
                    this.f30301q = false;
                    mo18248b(abstractC3286A);
                } else {
                    abstractC3286A.m17534a(this);
                }
            }
            return;
        }
        this.f30287c.mo18339a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill");
    }

    @Override // com.ironsource.InterfaceC5060ih
    /* renamed from: a */
    public void mo20307a(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        this.f30299o = abstractC3286A;
        this.f30298n.remove(abstractC3286A);
    }

    @Override // com.ironsource.InterfaceC5060ih
    /* renamed from: a */
    public void mo20310a(AbstractC5086k5 abstractC5086k5) {
        AbstractC10379bz0.m10865q(abstractC5086k5, "reason");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f30285a, AbstractC8323vk.m35202m("destroyReadyToShowInstances reason=", abstractC5086k5.m22180a()), (String) null, 2, (Object) null));
        C3639Tb c3639Tb = this.f30295k;
        if (c3639Tb != null) {
            c3639Tb.m19784b();
        }
        if (this.f30298n.isEmpty()) {
            return;
        }
        String m21759c = this.f30286b.mo17624b().m21759c();
        for (AbstractC3286A abstractC3286A : this.f30298n) {
            if (abstractC3286A.m17527A()) {
                InterfaceC3641Td interfaceC3641Td = this.f30288d;
                if (interfaceC3641Td != null) {
                    interfaceC3641Td.mo19630a(m21759c, false);
                }
            } else {
                abstractC3286A.mo17543c();
            }
        }
        this.f30298n.clear();
        AbstractC5086k5.a aVar = abstractC5086k5 instanceof AbstractC5086k5.a ? (AbstractC5086k5.a) abstractC5086k5 : null;
        this.f30285a.m24638f().m19313h().m18460a(abstractC5086k5.m22180a(), aVar != null ? Long.valueOf(aVar.m22184c()) : null);
    }

    @Override // com.ironsource.InterfaceC5060ih
    /* renamed from: a */
    public boolean mo20311a() {
        return m20303g() && !this.f30298n.isEmpty();
    }

    @Override // com.ironsource.InterfaceC5060ih
    /* renamed from: a */
    public AbstractC3286A mo20306a(int i) {
        List<AbstractC3286A> m20300e = m20300e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m20300e) {
            if (((AbstractC3286A) obj).m17563x()) {
                arrayList.add(obj);
            }
        }
        return (AbstractC3286A) AbstractC8207tz.m34798T0(i, arrayList);
    }
}
