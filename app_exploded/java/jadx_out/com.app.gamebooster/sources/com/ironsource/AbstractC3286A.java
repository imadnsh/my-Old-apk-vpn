package com.ironsource;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.C5449z0;
import com.ironsource.InterfaceC3697Wf;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8323vk;
import p000.C12400oN0;
import p000.C1624YX;
import p000.C1691ZX;
import p000.C6402d;
import p000.C6730i;
import p000.EnumC6439dY;
import p000.IF1;
import p000.InterfaceC11564jD1;
import p000.InterfaceC12711qF0;
import p000.InterfaceC13254te0;
import p000.L31;
import p000.RunnableC6467e;
import p000.RunnableC6535f;
import p000.RunnableC6599g;
import p000.RunnableC6665h;
import p000.RunnableC7441j;
import p000.RunnableC7506k;
import p000.Ti2;
import p000.Y51;

/* renamed from: com.ironsource.A */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC3286A implements AdapterAdListener, NetworkInitializationListener {

    /* renamed from: z */
    static final /* synthetic */ InterfaceC12711qF0[] f27937z = {IF1.f6249a.mo3772f(new L31(AbstractC3286A.class, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "getListener()Lcom/unity3d/mediation/internal/ads/controllers/adunits/adinstances/listeners/AdInstanceListener;", 0))};

    /* renamed from: a */
    private final C4908b1 f27938a;

    /* renamed from: b */
    private final C3304B f27939b;

    /* renamed from: c */
    private final C3412H f27940c;

    /* renamed from: d */
    private final InterfaceC3697Wf f27941d;

    /* renamed from: e */
    private final InterfaceC11564jD1 f27942e;

    /* renamed from: f */
    private InterfaceC3376F f27943f;

    /* renamed from: g */
    private final BaseAdAdapter<?, ?> f27944g;

    /* renamed from: h */
    private C5399w5 f27945h;

    /* renamed from: i */
    private InterfaceC3697Wf.a f27946i;

    /* renamed from: j */
    private final Map<String, Object> f27947j;

    /* renamed from: k */
    private boolean f27948k;

    /* renamed from: l */
    private boolean f27949l;

    /* renamed from: m */
    private boolean f27950m;

    /* renamed from: n */
    private boolean f27951n;

    /* renamed from: o */
    private boolean f27952o;

    /* renamed from: p */
    private final AdData f27953p;

    /* renamed from: q */
    private final C3415H2 f27954q;

    /* renamed from: r */
    private final boolean f27955r;

    /* renamed from: s */
    private final String f27956s;

    /* renamed from: t */
    private final int f27957t;

    /* renamed from: u */
    private final String f27958u;

    /* renamed from: v */
    private final IronSource.EnumC5137a f27959v;

    /* renamed from: w */
    private final int f27960w;

    /* renamed from: x */
    private final C3430I f27961x;

    /* renamed from: y */
    private final boolean f27962y;

    public AbstractC3286A(C4908b1 c4908b1, C3304B c3304b, C3412H c3412h, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3358E interfaceC3358E) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        AbstractC10379bz0.m10865q(c3412h, "adInstancePayload");
        AbstractC10379bz0.m10865q(interfaceC3697Wf, "taskScheduler");
        this.f27938a = c4908b1;
        this.f27939b = c3304b;
        this.f27940c = c3412h;
        this.f27941d = interfaceC3697Wf;
        this.f27942e = C5252q7.m23454a(interfaceC3358E);
        this.f27947j = new LinkedHashMap();
        this.f27953p = c3304b.m17676h();
        this.f27954q = c3304b.m17685q();
        this.f27955r = c3304b.m17679k().m22147j();
        this.f27956s = c3304b.m17687s();
        this.f27957t = c3304b.m17688t();
        this.f27958u = c3304b.m17692x();
        this.f27959v = c3304b.m17677i();
        this.f27960w = c3304b.m17691w();
        this.f27961x = c3304b.m17689u();
        this.f27962y = c3304b.m17693y();
        BaseAdAdapter<?, ?> m17490a = m17490a(c3304b);
        this.f27944g = m17490a;
        c4908b1.m24638f().m19305a(new C3322C(c4908b1, c3304b, m17490a));
        c4908b1.m24638f().m19305a(new C5124m2(c3304b.m17680l()));
    }

    @InterfaceC3460Jb
    /* renamed from: E */
    private final void m17481E() {
        IronLog.INTERNAL.verbose(m17491a(this, (String) null, 1, (Object) null));
        m17486J();
        m17538a(new C6402d(this, 0));
    }

    @InterfaceC3460Jb
    /* renamed from: F */
    private final void m17482F() {
        IronLog.INTERNAL.verbose(m17491a(this, (String) null, 1, (Object) null));
        this.f27938a.m24638f().m19304a().m19065a(m17551k());
        InterfaceC3358E m17558s = m17558s();
        if (m17558s != null) {
            m17558s.mo18167a(this);
        }
    }

    @InterfaceC3460Jb
    /* renamed from: G */
    private final void m17483G() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m17491a(this, (String) null, 1, (Object) null));
        m17487K();
        this.f27948k = false;
        if (this.f27951n) {
            mo17543c();
            this.f27938a.m24638f().m19313h().m18476f("instance load success after it was already failed");
            return;
        }
        if (this.f27949l) {
            this.f27938a.m24638f().m19313h().m18476f("instance load success after it was already loaded");
            return;
        }
        this.f27949l = true;
        long m24564a = C5399w5.m24564a(this.f27945h);
        ironLog.verbose(m17531a("Load duration = " + m24564a));
        this.f27938a.m24638f().m19310e().m19347a(m24564a, false, this.f27962y);
        m17537a(C5449z0.a.f38318c);
        InterfaceC3376F interfaceC3376F = this.f27943f;
        if (interfaceC3376F != null) {
            interfaceC3376F.mo18248b(this);
        } else {
            AbstractC10379bz0.m10851d0("loadListener");
            throw null;
        }
    }

    @InterfaceC3460Jb
    /* renamed from: H */
    private final void m17484H() {
        IronLog.INTERNAL.verbose(m17491a(this, (String) null, 1, (Object) null));
        if (this.f27950m) {
            this.f27938a.m24638f().m19313h().m18476f("instance opened after it was already opened");
            return;
        }
        this.f27950m = true;
        this.f27938a.m24638f().m19304a().m19070a(m17551k(), this.f27952o);
        m17537a(C5449z0.a.f38320e);
        InterfaceC3358E m17558s = m17558s();
        if (m17558s != null) {
            m17558s.mo18169b(this);
        }
    }

    @InterfaceC3460Jb
    /* renamed from: I */
    private final void m17485I() {
        IronLog.INTERNAL.verbose(m17491a(this, (String) null, 1, (Object) null));
        m17487K();
        if (this.f27951n) {
            return;
        }
        m17481E();
    }

    @InterfaceC3460Jb
    /* renamed from: J */
    private final void m17486J() {
        m17487K();
        InterfaceC3697Wf interfaceC3697Wf = this.f27941d;
        AbstractRunnableC4983a m17489a = m17489a();
        C1624YX c1624yx = C1691ZX.f19391b;
        this.f27946i = interfaceC3697Wf.mo19993b(m17489a, Y51.m8413T(m17521o(), EnumC6439dY.f43422e));
    }

    /* renamed from: K */
    private final void m17487K() {
        InterfaceC3697Wf.a aVar = this.f27946i;
        if (aVar != null) {
            aVar.m20147a();
        }
        this.f27946i = null;
    }

    /* renamed from: A */
    public final boolean m17527A() {
        return this.f27962y;
    }

    /* renamed from: B */
    public boolean m17528B() {
        return this.f27949l;
    }

    /* renamed from: C */
    public final boolean m17529C() {
        return this.f27952o;
    }

    /* renamed from: D */
    public abstract void mo17530D();

    /* renamed from: a */
    public final void m17533a(InterfaceC3358E interfaceC3358E) {
        this.f27942e.setValue(this, f27937z[0], interfaceC3358E);
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public abstract void mo17536a(InterfaceC3448J interfaceC3448J);

    @InterfaceC3460Jb
    /* renamed from: b */
    public void mo17541b(int i, String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
    }

    /* renamed from: e */
    public C12400oN0 mo17545e() {
        String uuid = this.f27939b.m17678j().mo17624b().m21758b().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        String m21759c = this.f27939b.m17678j().mo17624b().m21759c();
        String enumC5137a = this.f27939b.m17677i().toString();
        AbstractC10379bz0.m10864p(enumC5137a, "toString(...)");
        return new C12400oN0(uuid, m21759c, enumC5137a, m17548h(), null, this.f27939b.m17678j().m18264m(), AbstractC10949fW0.m29448u0(this.f27947j));
    }

    /* renamed from: f */
    public final C4908b1 m17546f() {
        return this.f27938a;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        this.f27938a.m18872a(new RunnableC6599g(this, 1));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int i, String str) {
        AbstractC10379bz0.m10865q(adapterErrorType, "adapterErrorType");
        AbstractC10379bz0.m10865q(str, "errorMessage");
        this.f27938a.m18872a(new RunnableC6535f(i, 0, this, adapterErrorType, str));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        onAdLoadSuccess(new LinkedHashMap());
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        onAdOpened(new LinkedHashMap());
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdShowFailed(int i, String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        this.f27938a.m18872a(new RunnableC7506k(this, i, str, 0));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i, String str) {
        this.f27938a.m18872a(new RunnableC7506k(this, i, str, 1));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        this.f27938a.m18872a(new RunnableC6599g(this, 0));
    }

    /* renamed from: t */
    public final C3430I m17559t() {
        return this.f27961x;
    }

    /* renamed from: u */
    public final int m17560u() {
        return this.f27960w;
    }

    /* renamed from: v */
    public final boolean m17561v() {
        return this.f27955r;
    }

    /* renamed from: w */
    public final boolean m17562w() {
        return this.f27951n;
    }

    /* renamed from: x */
    public final boolean m17563x() {
        return this.f27949l;
    }

    /* renamed from: y */
    public final boolean m17564y() {
        return this.f27948k;
    }

    /* renamed from: z */
    public final boolean m17565z() {
        return this.f27950m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m17512f(AbstractC3286A abstractC3286A) {
        abstractC3286A.m17485I();
    }

    /* renamed from: o */
    private final int m17521o() {
        Integer m18511f = m17548h().m18511f();
        return (m18511f == null || m18511f.intValue() <= 0) ? this.f27939b.m17678j().m18260h() : m18511f.intValue();
    }

    /* renamed from: a */
    public final void m17535a(C3415H2 c3415h2) {
        AbstractC10379bz0.m10865q(c3415h2, "value");
        this.f27939b.m17668a(c3415h2);
    }

    /* renamed from: b */
    public final void m17542b(boolean z) {
        this.f27952o = z;
    }

    /* renamed from: c */
    public void mo17543c() {
    }

    /* renamed from: d */
    public final IronSource.EnumC5137a m17544d() {
        return this.f27959v;
    }

    /* renamed from: g */
    public final BaseAdAdapter<?, ?> m17547g() {
        return this.f27944g;
    }

    /* renamed from: h */
    public final C3415H2 m17548h() {
        return this.f27939b.m17683o();
    }

    /* renamed from: i */
    public final AdData m17549i() {
        return this.f27953p;
    }

    /* renamed from: j */
    public final C3336Cd m17550j() {
        return this.f27939b.m17678j().mo17624b().m21762f();
    }

    /* renamed from: k */
    public final String m17551k() {
        return this.f27939b.m17678j().m18264m();
    }

    /* renamed from: l */
    public final Map<String, Object> m17552l() {
        return this.f27947j;
    }

    /* renamed from: m */
    public final C3415H2 m17553m() {
        return this.f27954q;
    }

    /* renamed from: n */
    public final C3304B m17554n() {
        return this.f27939b;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "extraData");
        this.f27938a.m18872a(new RunnableC6665h(this, map, 0));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "extraData");
        this.f27938a.m18872a(new RunnableC6665h(this, map, 1));
    }

    /* renamed from: p */
    public final String m17555p() {
        return this.f27956s;
    }

    /* renamed from: q */
    public final String m17556q() {
        return this.f27958u;
    }

    /* renamed from: r */
    public final int m17557r() {
        return this.f27957t;
    }

    /* renamed from: s */
    public final InterfaceC3358E m17558s() {
        return (InterfaceC3358E) this.f27942e.getValue(this, f27937z[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* renamed from: b */
    public static final Ti2 m17500b(AbstractC3286A abstractC3286A) {
        try {
            BaseAdAdapter<?, ?> baseAdAdapter = abstractC3286A.f27944g;
            AbstractC10379bz0.m10862n(baseAdAdapter);
            ?? networkAdapter = baseAdAdapter.getNetworkAdapter();
            if (networkAdapter != 0) {
                networkAdapter.init(abstractC3286A.f27939b.m17676h(), ContextProvider.getInstance().getApplicationContext(), abstractC3286A);
            } else {
                abstractC3286A.f27938a.m18872a(new RunnableC6599g(abstractC3286A, 2));
            }
        } catch (Throwable th) {
            abstractC3286A.f27938a.m18872a(new RunnableC6467e(th, abstractC3286A, 0));
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m17506c(AbstractC3286A abstractC3286A) {
        String m35202m = AbstractC8323vk.m35202m("loadAd - network adapter not available ", abstractC3286A.f27958u);
        IronLog.INTERNAL.error(abstractC3286A.m17531a(m35202m));
        abstractC3286A.m17505c(C3431I0.m18559c(abstractC3286A.f27939b.m17677i()), m35202m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final Ti2 m17509d(AbstractC3286A abstractC3286A) {
        try {
            abstractC3286A.mo17530D();
        } catch (Throwable th) {
            abstractC3286A.f27938a.m18872a(new RunnableC6467e(th, abstractC3286A, 1));
        }
        return Ti2.f14964a;
    }

    /* renamed from: a */
    public final void m17537a(C5449z0.a aVar) {
        AbstractC10379bz0.m10865q(aVar, "performance");
        this.f27939b.m17669a(aVar);
    }

    /* renamed from: a */
    public final void m17539a(boolean z) {
        this.f27938a.m24638f().m19304a().m19071a(z);
    }

    /* renamed from: a */
    private final BaseAdAdapter<?, ?> m17490a(C3304B c3304b) {
        if (c3304b.m17678j().m18257e().m18684r()) {
            return this.f27940c.m18496b();
        }
        return this.f27938a.m21162a(c3304b);
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m17534a(InterfaceC3376F interfaceC3376F) {
        AbstractC10379bz0.m10865q(interfaceC3376F, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        IronLog.INTERNAL.verbose(m17491a(this, (String) null, 1, (Object) null));
        this.f27943f = interfaceC3376F;
        this.f27948k = true;
        this.f27938a.m24638f().m19310e().m19351a(false, this.f27962y);
        this.f27945h = new C5399w5();
        m17486J();
        m17538a(new C6402d(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m17511e(AbstractC3286A abstractC3286A) {
        abstractC3286A.m17482F();
    }

    @InterfaceC3460Jb
    /* renamed from: b */
    public void mo17540b() {
        IronLog.INTERNAL.verbose(m17491a(this, (String) null, 1, (Object) null));
        m17487K();
        this.f27938a.m24638f().m19310e().m19338a(this.f27960w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m17508c(InterfaceC13254te0 interfaceC13254te0) {
        interfaceC13254te0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Ti2 m17501b(InterfaceC13254te0 interfaceC13254te0) {
        interfaceC13254te0.invoke();
        return Ti2.f14964a;
    }

    @InterfaceC3460Jb
    /* renamed from: c */
    private final void m17505c(int i, String str) {
        IronLog.INTERNAL.verbose(m17531a("error = " + i + ", " + str));
        m17487K();
        this.f27951n = true;
        m17497a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i, str, C5399w5.m24564a(this.f27945h));
        m17498a(new IronSourceError(i, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m17504b(Throwable th, AbstractC3286A abstractC3286A) {
        C3327C4.m17884d().m17887a(th);
        String m35202m = AbstractC8323vk.m35202m("unexpected error while calling adapter.loadAd() - ", th.getMessage());
        IronLog.INTERNAL.error(abstractC3286A.m17531a(m35202m));
        abstractC3286A.f27938a.m24638f().m19313h().m18477g(m35202m);
        abstractC3286A.m17496a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, m35202m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17499a(Throwable th, AbstractC3286A abstractC3286A) {
        C3327C4.m17884d().m17887a(th);
        String m35202m = AbstractC8323vk.m35202m("loadAd - exception = ", th.getLocalizedMessage());
        IronLog.INTERNAL.error(abstractC3286A.m17531a(m35202m));
        abstractC3286A.f27938a.m24638f().m19313h().m18477g(m35202m);
        abstractC3286A.m17505c(C3431I0.m18559c(abstractC3286A.f27939b.m17677i()), m35202m);
    }

    public /* synthetic */ AbstractC3286A(C4908b1 c4908b1, C3304B c3304b, C3412H c3412h, InterfaceC3697Wf interfaceC3697Wf, InterfaceC3358E interfaceC3358E, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4908b1, c3304b, c3412h, (i & 8) != 0 ? new C3679Vf(null, null, null, 7, null) : interfaceC3697Wf, (i & 16) != 0 ? null : interfaceC3358E);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m17503b(AbstractC3286A abstractC3286A, Map map) {
        abstractC3286A.f27947j.putAll(map);
        abstractC3286A.m17484H();
    }

    /* renamed from: a */
    public final void m17538a(InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(interfaceC13254te0, "block");
        InterfaceC3564P7 mo20259h = C4957dc.f34873x.m21537d().mo20259h();
        if (mo20259h.mo18091m()) {
            IronSourceThreadManager.postAdapterBackgroundTask$default(IronSourceThreadManager.INSTANCE, AbstractRunnableC4983a.f35023a.m21696a(new C6730i(interfaceC13254te0, 0)), 0L, 2, null);
        } else if (mo20259h.mo18070L()) {
            C4904ag.f34521a.m21156b(new RunnableC7441j(interfaceC13254te0, 0));
        } else {
            interfaceC13254te0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m17502b(AbstractC3286A abstractC3286A, int i, String str) {
        abstractC3286A.m17505c(i, str);
    }

    /* renamed from: a */
    public static /* synthetic */ String m17491a(AbstractC3286A abstractC3286A, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        return abstractC3286A.m17531a(str);
    }

    /* renamed from: a */
    public final String m17531a(String str) {
        return this.f27938a.m24628a(str, this.f27958u);
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    private final AbstractRunnableC4983a m17489a() {
        return AbstractRunnableC4983a.f35023a.m21696a(new C6402d(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m17488a(AbstractC3286A abstractC3286A) {
        long m24564a = C5399w5.m24564a(abstractC3286A.f27945h);
        IronLog.INTERNAL.verbose(abstractC3286A.m17531a("Load duration = " + m24564a + ", isBidder = " + abstractC3286A.f27955r));
        abstractC3286A.f27951n = true;
        abstractC3286A.f27938a.m24638f().m19310e().m19345a(m24564a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, false, abstractC3286A.f27962y);
        abstractC3286A.f27938a.m24638f().m19310e().m19343a(m24564a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, "time out", false, abstractC3286A.f27962y);
        IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("time out");
        AbstractC10379bz0.m10864p(buildLoadFailedError, "buildLoadFailedError(...)");
        abstractC3286A.m17498a(buildLoadFailedError);
        return Ti2.f14964a;
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    private final void m17498a(IronSourceError ironSourceError) {
        m17537a(C5449z0.a.f38317b);
        InterfaceC3376F interfaceC3376F = this.f27943f;
        if (interfaceC3376F != null) {
            interfaceC3376F.mo18247a(ironSourceError, this);
        } else {
            AbstractC10379bz0.m10851d0("loadListener");
            throw null;
        }
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    private final void m17496a(AdapterErrorType adapterErrorType, int i, String str) {
        long m24564a = C5399w5.m24564a(this.f27945h);
        IronLog.INTERNAL.verbose(m17531a("Load duration = " + m24564a + ", error = " + i + ", " + str));
        m17487K();
        this.f27948k = false;
        if (this.f27951n) {
            mo17543c();
            m17497a(adapterErrorType, i, str, m24564a);
        } else {
            if (this.f27949l) {
                m17495a(adapterErrorType);
                return;
            }
            this.f27951n = true;
            mo17543c();
            m17497a(adapterErrorType, i, str, m24564a);
            m17498a(new IronSourceError(i, str));
        }
    }

    @InterfaceC3460Jb
    /* renamed from: a */
    public final void m17532a(int i, String str) {
        AbstractC10379bz0.m10865q(str, "errorMessage");
        IronLog.INTERNAL.verbose(m17531a("Show error = " + i + ", " + str));
        if (this.f27950m) {
            this.f27938a.m24638f().m19313h().m18490t("show failed after ad opened - error = " + i + ", " + str);
            mo17541b(i, str);
            return;
        }
        this.f27951n = true;
        this.f27938a.m24638f().m19304a().m19066a(m17551k(), i, str, null);
        m17537a(C5449z0.a.f38319d);
        InterfaceC3358E m17558s = m17558s();
        if (m17558s != null) {
            m17558s.mo18168a(this, new IronSourceError(i, str));
        }
        mo17543c();
    }

    /* renamed from: a */
    private final void m17495a(AdapterErrorType adapterErrorType) {
        if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
            this.f27938a.m24638f().m19313h().m18458a("");
        } else {
            this.f27938a.m24638f().m19313h().m18476f("instance load failed after it was already loaded");
        }
    }

    /* renamed from: a */
    private final void m17497a(AdapterErrorType adapterErrorType, int i, String str, long j) {
        if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
            this.f27938a.m24638f().m19310e().m19354b(j, i, this.f27962y);
        } else if (str != null && str.length() != 0) {
            this.f27938a.m24638f().m19310e().m19343a(j, i, str, false, this.f27962y);
        } else {
            this.f27938a.m24638f().m19310e().m19345a(j, i, false, this.f27962y);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17494a(AbstractC3286A abstractC3286A, Map map) {
        abstractC3286A.f27947j.putAll(map);
        abstractC3286A.m17483G();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17493a(AbstractC3286A abstractC3286A, AdapterErrorType adapterErrorType, int i, String str) {
        abstractC3286A.m17496a(adapterErrorType, i, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m17492a(AbstractC3286A abstractC3286A, int i, String str) {
        abstractC3286A.m17532a(i, str);
    }
}
