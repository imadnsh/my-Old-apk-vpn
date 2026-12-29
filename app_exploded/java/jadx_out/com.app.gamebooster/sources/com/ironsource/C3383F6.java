package com.ironsource;

import android.app.Activity;
import com.ironsource.AbstractC5086k5;
import com.ironsource.C3503M0;
import com.ironsource.InterfaceC3334Cb;
import com.ironsource.InterfaceC3363E4;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.InterfaceC5438y7;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.mediation.rewarded.LevelPlayReward;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.C10319bf0;
import p000.C12400oN0;
import p000.C1624YX;
import p000.C1691ZX;
import p000.C1733a9;
import p000.C7647m;
import p000.EnumC12072mN0;
import p000.EnumC6439dY;
import p000.Ti2;
import p000.Uw2;
import p000.Y51;

@InterfaceC3460Jb
/* renamed from: com.ironsource.F6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C3383F6 implements InterfaceC5437y6 {

    /* renamed from: a */
    private final C4957dc f28396a;

    /* renamed from: b */
    private final C4908b1 f28397b;

    /* renamed from: c */
    private final AbstractC3377F0 f28398c;

    /* renamed from: d */
    private InterfaceC3437I6 f28399d;

    /* renamed from: e */
    private final C5235p9 f28400e;

    /* renamed from: f */
    private final Function2 f28401f;

    /* renamed from: g */
    private final InterfaceC3697Wf f28402g;

    /* renamed from: h */
    private final InterfaceC3363E4 f28403h;

    /* renamed from: i */
    private C5455z6 f28404i;

    /* renamed from: j */
    private b f28405j;

    /* renamed from: k */
    private a f28406k;

    /* renamed from: l */
    private final C3734Yg f28407l;

    /* renamed from: m */
    private InterfaceC3697Wf.a f28408m;

    /* renamed from: n */
    private Long f28409n;

    /* renamed from: com.ironsource.F6$a */
    public interface a {
        /* renamed from: a */
        void mo18333a(C3383F6 c3383f6, IronSourceError ironSourceError);

        /* renamed from: a */
        void mo18334a(C3383F6 c3383f6, C12400oN0 c12400oN0);
    }

    /* renamed from: com.ironsource.F6$b */
    public interface b {
        /* renamed from: a */
        void mo18335a(C3383F6 c3383f6);

        /* renamed from: b */
        void mo18336b(C3383F6 c3383f6, IronSourceError ironSourceError);

        /* renamed from: b */
        void mo18337b(C3383F6 c3383f6, C12400oN0 c12400oN0);

        /* renamed from: c */
        void mo18338c(C3383F6 c3383f6, C12400oN0 c12400oN0);
    }

    /* renamed from: com.ironsource.F6$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f28410a;

        static {
            int[] iArr = new int[EnumC12072mN0.values().length];
            try {
                EnumC12072mN0 enumC12072mN0 = EnumC12072mN0.f52440b;
                iArr[1] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EnumC12072mN0 enumC12072mN02 = EnumC12072mN0.f52440b;
                iArr[2] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f28410a = iArr;
        }
    }

    /* renamed from: com.ironsource.F6$e */
    public /* synthetic */ class e extends C10319bf0 implements Function2 {
        public e(Object obj) {
            super(2, 0, C3383F6.class, obj, "createAdInstance", "createAdInstance(Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstanceData;Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/AdInstancePayload;)Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/FullscreenAdInstance;");
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C5419x6 invoke(C3304B c3304b, C3412H c3412h) {
            AbstractC10379bz0.m10865q(c3304b, "p0");
            AbstractC10379bz0.m10865q(c3412h, "p1");
            return ((C3383F6) this.receiver).m18306a(c3304b, c3412h);
        }
    }

    public C3383F6(C4957dc c4957dc, C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, InterfaceC3437I6 interfaceC3437I6, C5235p9 c5235p9, InterfaceC4905ah interfaceC4905ah, Function2 function2, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3363E4 interfaceC3363E4) {
        AbstractC10379bz0.m10865q(c4957dc, "mediationServices");
        AbstractC10379bz0.m10865q(c4908b1, "adUnitTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        AbstractC10379bz0.m10865q(interfaceC3437I6, "fullscreenListener");
        AbstractC10379bz0.m10865q(c5235p9, "impressionDataListenerHolder");
        AbstractC10379bz0.m10865q(interfaceC3697Wf, "taskScheduler");
        AbstractC10379bz0.m10865q(interfaceC3363E4, "currentTimeProvider");
        this.f28396a = c4957dc;
        this.f28397b = c4908b1;
        this.f28398c = abstractC3377F0;
        this.f28399d = interfaceC3437I6;
        this.f28400e = c5235p9;
        this.f28401f = function2;
        this.f28402g = interfaceC3697Wf;
        this.f28403h = interfaceC3363E4;
        this.f28407l = m18304a(interfaceC4905ah);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public final void m18322h() {
        InterfaceC3697Wf.a aVar = this.f28408m;
        if (aVar != null) {
            aVar.m20147a();
        }
        long m24630b = this.f28397b.m24630b(m18311b());
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28397b, "scheduling load expiration for " + m18311b() + " in " + m24630b + " ms", (String) null, 2, (Object) null));
        InterfaceC3697Wf interfaceC3697Wf = this.f28402g;
        C1624YX c1624yx = C1691ZX.f19391b;
        this.f28408m = interfaceC3697Wf.m20146a(this, Y51.m8414U(m24630b, EnumC6439dY.f43421d), new C1733a9(m24630b, 3));
    }

    /* renamed from: i */
    private final void m18323i() {
        String m18313c = m18313c();
        if (m18313c.length() > 0) {
            this.f28396a.mo20163b().mo18231b(m18313c, m18311b());
            C3667V3 mo18229a = this.f28396a.mo20262p().mo18229a(m18313c, m18311b());
            if (mo18229a.m19915d()) {
                this.f28397b.m24638f().m19304a().m19073b(m18313c, mo18229a.m19916e());
            }
        }
    }

    public final void finalize() {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28397b, "finalizing ad unit", (String) null, 2, (Object) null));
        InterfaceC3697Wf.a aVar = this.f28408m;
        if (aVar != null) {
            aVar.m20147a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final AbstractC3286A m18309b(C3383F6 c3383f6, C3304B c3304b, C3412H c3412h) {
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        AbstractC10379bz0.m10865q(c3412h, "adInstancePayload");
        Function2 function2 = c3383f6.f28401f;
        if (function2 == null) {
            function2 = new e(c3383f6);
        }
        C5419x6 c5419x6 = (C5419x6) function2.invoke(c3304b, c3412h);
        c5419x6.m17533a(c3383f6);
        return c5419x6;
    }

    /* renamed from: f */
    private final InterfaceC3641Td m18318f() {
        int i = c.f28410a[m18311b().ordinal()];
        if (i == 1) {
            return this.f28396a.mo20249E();
        }
        if (i != 2) {
            return null;
        }
        return this.f28396a.mo20252J();
    }

    /* renamed from: g */
    private final InterfaceC3334Cb<Ti2> m18320g() {
        return !this.f28407l.m20317h() ? new InterfaceC3334Cb.a(new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "show called while ad unit is not ready to show")) : this.f28396a.mo20262p().mo18229a(m18313c(), m18311b()).m19915d() ? new InterfaceC3334Cb.a(new IronSourceError(IronSourceError.ERROR_PLACEMENT_CAPPED, AbstractC8323vk.m35203n("placement ", m18313c(), " is capped"))) : this.f28396a.mo20258g().mo18343a(this.f28398c.mo17624b().m21759c()).m19915d() ? new InterfaceC3334Cb.a(new IronSourceError(530, AbstractC8323vk.m35203n("adUnitId ", this.f28398c.mo17624b().m21759c(), " is capped"))) : new InterfaceC3334Cb.b(Ti2.f14964a);
    }

    /* renamed from: e */
    public final C12400oN0 m18332e() {
        AbstractC3286A m20314d = this.f28407l.m20314d();
        if (m20314d != null) {
            return m20314d.mo17545e();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public final String m18313c() {
        return this.f28398c.m18264m();
    }

    /* renamed from: a */
    public final void m18326a(InterfaceC3437I6 interfaceC3437I6) {
        AbstractC10379bz0.m10865q(interfaceC3437I6, "<set-?>");
        this.f28399d = interfaceC3437I6;
    }

    /* renamed from: d */
    public final InterfaceC3437I6 m18331d() {
        return this.f28399d;
    }

    /* renamed from: a */
    public final void m18325a(b bVar) {
        AbstractC10379bz0.m10865q(bVar, "loadListener");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28397b, (String) null, (String) null, 3, (Object) null));
        this.f28405j = bVar;
        this.f28409n = Long.valueOf(this.f28403h.mo18200a());
        this.f28397b.m21165a(new C3287A0(this.f28398c.mo17624b()));
        C7647m c7647m = new C7647m(this, 23);
        this.f28397b.m24638f().m19310e().m19349a(this.f28398c.mo18273v());
        this.f28407l.m20308a(c7647m);
    }

    /* renamed from: com.ironsource.F6$d */
    public static final class d implements InterfaceC5022gh {
        public d() {
        }

        @Override // com.ironsource.InterfaceC5022gh
        /* renamed from: a */
        public void mo18339a(int i, String str) {
            Long l;
            AbstractC10379bz0.m10865q(str, "errorReason");
            Long l2 = C3383F6.this.f28409n;
            if (l2 != null) {
                l = Long.valueOf(C3383F6.this.f28403h.mo18200a() - l2.longValue());
            } else {
                l = null;
            }
            C3383F6.this.f28397b.m24638f().m19310e().m19342a(l != null ? l.longValue() : 0L, i, str, C3383F6.this.f28398c.mo18273v());
            b bVar = C3383F6.this.f28405j;
            if (bVar != null) {
                bVar.mo18336b(C3383F6.this, new IronSourceError(i, str));
            }
        }

        @Override // com.ironsource.InterfaceC5022gh
        /* renamed from: b */
        public void mo18341b(AbstractC3286A abstractC3286A) {
            Long l;
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            Long l2 = C3383F6.this.f28409n;
            if (l2 != null) {
                l = Long.valueOf(C3383F6.this.f28403h.mo18200a() - l2.longValue());
            } else {
                l = null;
            }
            C3383F6.this.f28397b.m24638f().m19310e().m19346a(l != null ? l.longValue() : 0L, C3383F6.this.f28398c.mo18273v());
            C3383F6.this.m18322h();
            b bVar = C3383F6.this.f28405j;
            if (bVar != null) {
                bVar.mo18337b(C3383F6.this, abstractC3286A.mo17545e());
            }
        }

        @Override // com.ironsource.InterfaceC5022gh
        /* renamed from: a */
        public void mo18340a(AbstractC3286A abstractC3286A) {
            AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
            C3383F6.this.f28397b.m24638f().m19304a().m19076e(C3383F6.this.m18313c());
            C3383F6.this.m18322h();
            b bVar = C3383F6.this.f28405j;
            if (bVar != null) {
                bVar.mo18338c(C3383F6.this, abstractC3286A.mo17545e());
            }
        }
    }

    @Override // com.ironsource.InterfaceC3358E
    /* renamed from: b */
    public void mo18169b(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        this.f28407l.m20316g(abstractC3286A);
        this.f28400e.m23404a(abstractC3286A.mo17545e());
        this.f28397b.m24638f().m19304a().m19078g(m18313c());
        this.f28396a.mo20166i().mo21299b(Uw2.m7538a(m18311b()));
        InterfaceC5438y7.a mo20172y = this.f28396a.mo20172y();
        if (mo20172y != null) {
            mo20172y.mo23426a();
        }
    }

    @Override // com.ironsource.InterfaceC5437y6
    /* renamed from: b */
    public void mo18330b(C5419x6 c5419x6) {
        InterfaceC3641Td m18318f;
        AbstractC10379bz0.m10865q(c5419x6, "fullscreenInstance");
        if (c5419x6.m17527A() && (m18318f = m18318f()) != null) {
            m18318f.mo19630a(this.f28398c.mo17624b().m21759c(), true);
        }
        this.f28397b.m24638f().m19304a().m19072b(m18313c());
        this.f28407l.m20312b();
        this.f28404i = null;
        InterfaceC5438y7.a mo20172y = this.f28396a.mo20172y();
        if (mo20172y != null) {
            mo20172y.mo23430c();
        }
        this.f28399d.onClosed();
    }

    public /* synthetic */ C3383F6(C4957dc c4957dc, C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, InterfaceC3437I6 interfaceC3437I6, C5235p9 c5235p9, InterfaceC4905ah interfaceC4905ah, Function2 function2, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3363E4 interfaceC3363E4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4957dc, c4908b1, abstractC3377F0, interfaceC3437I6, c5235p9, (i & 32) != 0 ? null : interfaceC4905ah, (i & 64) != 0 ? null : function2, (i & 128) != 0 ? new C3679Vf(null, null, null, 7, null) : interfaceC3697Wf, (i & 256) != 0 ? new InterfaceC3363E4.a() : interfaceC3363E4);
    }

    /* renamed from: a */
    public final void m18324a(Activity activity, a aVar) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(aVar, "displayListener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(C5413x0.m24624a(this.f28397b, (String) null, (String) null, 3, (Object) null));
        this.f28406k = aVar;
        this.f28397b.m24638f().m19304a().m19064a(activity, m18313c());
        InterfaceC3334Cb<Ti2> m18320g = m18320g();
        if (m18320g instanceof InterfaceC3334Cb.a) {
            IronSourceError m17924b = ((InterfaceC3334Cb.a) m18320g).m17924b();
            ironLog.verbose(C5413x0.m24624a(this.f28397b, m17924b.getErrorMessage(), (String) null, 2, (Object) null));
            this.f28397b.m24638f().m19304a().m19066a(m18313c(), m17924b.getErrorCode(), m17924b.getErrorMessage(), this.f28407l.m20315f());
            aVar.mo18333a(this, m17924b);
            return;
        }
        InterfaceC3697Wf.a aVar2 = this.f28408m;
        if (aVar2 != null) {
            aVar2.m20147a();
        }
        C5455z6 c5455z6 = new C5455z6(activity);
        this.f28404i = c5455z6;
        this.f28407l.m20309a((InterfaceC3448J) c5455z6, false);
    }

    /* renamed from: b */
    private final EnumC12072mN0 m18311b() {
        return this.f28398c.mo17624b().m21761e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final C5419x6 m18306a(C3304B c3304b, C3412H c3412h) {
        return new C5419x6(new C4908b1(this.f28397b, C3503M0.b.PROVIDER), c3304b, c3412h);
    }

    /* renamed from: a */
    private final C3734Yg m18304a(InterfaceC4905ah interfaceC4905ah) {
        InterfaceC5022gh m18305a = m18305a();
        if (interfaceC4905ah != null) {
            return interfaceC4905ah.m21159a(m18305a, this);
        }
        return new C3734Yg(this.f28397b, this.f28398c, C4957dc.f34873x.m21536c().mo20259h().mo18104z(), m18305a, m18318f(), this, null, null, 192, null);
    }

    /* renamed from: a */
    private final InterfaceC5022gh m18305a() {
        return new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m18302a(long j, C3383F6 c3383f6) {
        AbstractC10379bz0.m10865q(c3383f6, "$this$weakScheduleOnLevelPlay");
        b bVar = c3383f6.f28405j;
        if (bVar != null) {
            bVar.mo18335a(c3383f6);
        }
        c3383f6.f28407l.mo20310a(new AbstractC5086k5.a(j));
        return Ti2.f14964a;
    }

    @Override // com.ironsource.InterfaceC5437y6
    /* renamed from: a */
    public void mo18327a(C5419x6 c5419x6) {
        AbstractC10379bz0.m10865q(c5419x6, "fullscreenInstance");
        this.f28407l.m20312b();
        this.f28404i = null;
        a aVar = this.f28406k;
        if (aVar != null) {
            aVar.mo18334a(this, c5419x6.mo17545e());
        }
        m18323i();
        this.f28396a.mo20168l().mo18345b(this.f28398c.mo17624b().m21759c());
    }

    @Override // com.ironsource.InterfaceC3358E
    /* renamed from: a */
    public void mo18168a(AbstractC3286A abstractC3286A, IronSourceError ironSourceError) {
        InterfaceC3641Td m18318f;
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28397b, ironSourceError.toString(), (String) null, 2, (Object) null));
        if (abstractC3286A.m17527A() && (m18318f = m18318f()) != null) {
            m18318f.mo19630a(this.f28398c.mo17624b().m21759c(), true);
        }
        C5455z6 c5455z6 = this.f28404i;
        EnumC5000fe m20315f = this.f28407l.m20315f();
        m18308a(m20315f);
        if (m20315f == EnumC5000fe.f35067b && c5455z6 != null) {
            this.f28407l.m20309a((InterfaceC3448J) c5455z6, true);
            return;
        }
        this.f28407l.m20312b();
        this.f28404i = null;
        this.f28397b.m24638f().m19304a().m19066a(m18313c(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), m20315f);
        a aVar = this.f28406k;
        if (aVar != null) {
            aVar.mo18333a(this, ironSourceError);
        }
    }

    /* renamed from: a */
    private final void m18308a(EnumC5000fe enumC5000fe) {
        if (enumC5000fe == EnumC5000fe.f35067b || enumC5000fe == EnumC5000fe.f35068c) {
            this.f28397b.m24638f().m19313h().m18455a(enumC5000fe);
        }
    }

    @Override // com.ironsource.InterfaceC5437y6
    /* renamed from: a */
    public void mo18328a(C5419x6 c5419x6, IronSourceError ironSourceError) {
        AbstractC10379bz0.m10865q(c5419x6, "fullscreenInstance");
        AbstractC10379bz0.m10865q(ironSourceError, "error");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28397b, c5419x6.m17556q(), (String) null, 2, (Object) null));
        InterfaceC5438y7.a mo20172y = this.f28396a.mo20172y();
        if (mo20172y != null) {
            mo20172y.mo23430c();
        }
        this.f28399d.mo18592d(ironSourceError);
    }

    @Override // com.ironsource.InterfaceC5437y6
    /* renamed from: a */
    public void mo18329a(C5419x6 c5419x6, LevelPlayReward levelPlayReward) {
        AbstractC10379bz0.m10865q(c5419x6, "fullscreenInstance");
        AbstractC10379bz0.m10865q(levelPlayReward, C5336t.f37825j);
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f28397b, c5419x6.m17556q(), (String) null, 2, (Object) null));
        this.f28399d.mo18591a(levelPlayReward);
    }

    @Override // com.ironsource.InterfaceC3358E
    /* renamed from: a */
    public void mo18167a(AbstractC3286A abstractC3286A) {
        AbstractC10379bz0.m10865q(abstractC3286A, C3415H2.f28555p);
        this.f28397b.m24638f().m19304a().m19065a(m18313c());
        this.f28399d.mo19316e();
    }
}
