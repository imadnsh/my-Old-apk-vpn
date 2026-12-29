package com.ironsource;

import android.content.Context;
import android.content.IntentFilter;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.ironsource.AbstractC5452z3;
import com.ironsource.C3452J3;
import com.ironsource.C3503M0;
import com.ironsource.C3646U0;
import com.ironsource.C5285s2;
import com.ironsource.InterfaceC4934c8;
import com.ironsource.InterfaceC4935c9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.NetworkStateReceiver;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.C5161e;
import com.ironsource.mediationsdk.C5162f;
import com.ironsource.mediationsdk.C5164h;
import com.ironsource.mediationsdk.C5168l;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.y3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC5434y3<Smash extends AbstractC5452z3<?>, Listener extends AdapterAdListener> implements InterfaceC3700X0, InterfaceC5083k2, InterfaceC3485L0, InterfaceC3729Yb, InterfaceC3730Yc, InterfaceC5206o, InterfaceC5003fh, InterfaceC3416H3, InterfaceC3534Nd {

    /* renamed from: A */
    private Boolean f38223A;

    /* renamed from: B */
    private AdInfo f38224B;

    /* renamed from: C */
    private C3387Fa f38225C;

    /* renamed from: D */
    final InterfaceC4935c9 f38226D;

    /* renamed from: E */
    final InterfaceC4935c9.a f38227E;

    /* renamed from: F */
    protected final InterfaceC4934c8 f38228F;

    /* renamed from: G */
    private final InterfaceC4934c8.a f38229G;

    /* renamed from: H */
    private boolean f38230H;

    /* renamed from: I */
    private C5097kg f38231I;

    /* renamed from: J */
    private AtomicBoolean f38232J;

    /* renamed from: K */
    private HandlerThreadC5110la f38233K;

    /* renamed from: a */
    protected C4981eh<Smash> f38234a;

    /* renamed from: b */
    protected ConcurrentHashMap<String, C5285s2.a> f38235b;

    /* renamed from: c */
    private final ConcurrentHashMap<String, BaseAdAdapter<?, Listener>> f38236c;

    /* renamed from: d */
    protected C5161e f38237d;

    /* renamed from: e */
    protected C5285s2 f38238e;

    /* renamed from: f */
    protected int f38239f;

    /* renamed from: g */
    protected String f38240g;

    /* renamed from: h */
    protected JSONObject f38241h;

    /* renamed from: i */
    protected C3415H2 f38242i;

    /* renamed from: j */
    protected C3336Cd f38243j;

    /* renamed from: k */
    protected boolean f38244k;

    /* renamed from: l */
    private NetworkStateReceiver f38245l;

    /* renamed from: m */
    protected C5279rf f38246m;

    /* renamed from: n */
    protected C5399w5 f38247n;

    /* renamed from: o */
    protected C5399w5 f38248o;

    /* renamed from: p */
    protected C3663V f38249p;

    /* renamed from: q */
    protected f f38250q;

    /* renamed from: r */
    protected C3682W0 f38251r;

    /* renamed from: s */
    protected C4951d6 f38252s;

    /* renamed from: t */
    protected C3503M0 f38253t;

    /* renamed from: u */
    protected AbstractC3610S0 f38254u;

    /* renamed from: v */
    protected C5263r f38255v;

    /* renamed from: w */
    protected C5366ua f38256w;

    /* renamed from: x */
    protected UUID f38257x;

    /* renamed from: y */
    protected final Object f38258y;

    /* renamed from: z */
    private long f38259z;

    /* renamed from: com.ironsource.y3$a */
    public class a extends AbstractRunnableC4983a {
        public a() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5434y3.this.m24755y();
        }
    }

    /* renamed from: com.ironsource.y3$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ NetworkSettings f38261a;

        public b(NetworkSettings networkSettings) {
            this.f38261a = networkSettings;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC5434y3.this.m24745d(this.f38261a);
        }
    }

    /* renamed from: com.ironsource.y3$c */
    public class c extends TimerTask {
        public c() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AbstractC5434y3.this.m24724A();
        }
    }

    /* renamed from: com.ironsource.y3$d */
    public class d implements Runnable {
        public d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC5434y3.this.f38241h = IronSourceNetworkBridge.jsonObjectInit();
            AbstractC5434y3.this.f38253t.f28917h.m22075a((Double) null);
            HashMap hashMap = new HashMap();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList2 = new ArrayList();
            AbstractC5434y3.this.m24738b(hashMap, arrayList, sb, arrayList2);
            AbstractC5434y3.this.m24734a(hashMap, arrayList, sb, arrayList2);
        }
    }

    /* renamed from: com.ironsource.y3$e */
    public class e implements C3452J3.b {

        /* renamed from: a */
        final /* synthetic */ Map f38265a;

        /* renamed from: b */
        final /* synthetic */ StringBuilder f38266b;

        /* renamed from: c */
        final /* synthetic */ List f38267c;

        public e(Map map, StringBuilder sb, List list) {
            this.f38265a = map;
            this.f38266b = sb;
            this.f38267c = list;
        }

        @Override // com.ironsource.C3452J3.b
        /* renamed from: a */
        public void mo18689a(List<C3470K3> list, long j, List<String> list2) {
            AbstractC5434y3.this.f38253t.f28916g.m17953b(j);
            for (C3470K3 c3470k3 : list) {
                NetworkSettings m19875a = AbstractC5434y3.this.f38249p.m19875a(c3470k3.m18788c());
                Map<String, Object> m24736b = AbstractC5434y3.this.m24736b(m19875a, C5141c.m22536c().m22553b(m19875a, AbstractC5434y3.this.f38249p.m19878b(), AbstractC5434y3.this.m24780h()));
                if (c3470k3.m18786a() != null) {
                    this.f38265a.put(c3470k3.m18788c(), c3470k3.m18786a());
                    StringBuilder sb = this.f38266b;
                    sb.append(c3470k3.m18789d());
                    sb.append(c3470k3.m18788c());
                    sb.append(",");
                    AbstractC5434y3.this.f38253t.f28916g.m17951a(m24736b, c3470k3.m18790e());
                } else {
                    AbstractC5434y3.this.f38253t.f28916g.m17952a(m24736b, c3470k3.m18790e(), c3470k3.m18787b());
                }
            }
            Iterator<String> it = list2.iterator();
            while (it.hasNext()) {
                NetworkSettings m19875a2 = AbstractC5434y3.this.f38249p.m19875a(it.next());
                AbstractC5434y3.this.f38253t.f28916g.m17955b(AbstractC5434y3.this.m24736b(m19875a2, C5141c.m22536c().m22553b(m19875a2, AbstractC5434y3.this.f38249p.m19878b(), AbstractC5434y3.this.m24780h())), j);
            }
            AbstractC5434y3.this.m24733a((Map<String, Object>) this.f38265a, (List<String>) this.f38267c, this.f38266b.toString());
        }

        @Override // com.ironsource.C3452J3.b
        public void onFailure(String str) {
            AbstractC5434y3.this.f38253t.f28916g.m17949a(str);
            AbstractC5434y3.this.m24733a((Map<String, Object>) this.f38265a, (List<String>) this.f38267c, this.f38266b.toString());
        }
    }

    /* renamed from: com.ironsource.y3$f */
    public enum f {
        NONE,
        READY_TO_LOAD,
        AUCTION,
        LOADING,
        READY_TO_SHOW,
        SHOWING
    }

    public AbstractC5434y3(C3663V c3663v, C3387Fa c3387Fa, C5366ua c5366ua) {
        this(C4957dc.m21521o0(), C4957dc.m21509f0(), c3663v, c3387Fa, c5366ua);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A */
    public void m24724A() {
        IronLog.INTERNAL.verbose(m24778f());
        AsyncTask.execute(new d());
    }

    /* renamed from: B */
    private C5117lh<Smash> m24725B() {
        IronLog.INTERNAL.verbose();
        return new C5098kh(this.f38249p).m22220d(this.f38234a.m21662b());
    }

    /* renamed from: C */
    private void m24726C() {
        this.f38255v.mo23497a(this.f38249p.m19878b(), false);
    }

    /* renamed from: H */
    private void m24727H() {
        IronLog.INTERNAL.verbose(m24778f());
        synchronized (this.f38258y) {
            try {
                f fVar = this.f38250q;
                f fVar2 = f.AUCTION;
                if (fVar == fVar2) {
                    return;
                }
                m24769a(fVar2);
                this.f38232J.set(false);
                long m18677k = this.f38249p.m19881d().m18677k() - C5399w5.m24564a(this.f38247n);
                if (m18677k > 0) {
                    new Timer().schedule(new c(), m18677k);
                } else {
                    m24724A();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: I */
    private void m24728I() {
        IronLog.INTERNAL.verbose(m24778f());
        m24731a(m24750g(), m24783j());
    }

    /* renamed from: m */
    private int m24752m() {
        return 1;
    }

    /* renamed from: o */
    private void m24753o() {
        IronLog.INTERNAL.verbose(m24778f());
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f38249p.mo19887j()) {
            if (m24746d(networkSettings, C5141c.m22536c().m22553b(networkSettings, this.f38249p.m19878b(), m24780h()))) {
                arrayList.add(new b(networkSettings));
            }
        }
        IronSourceThreadManager.INSTANCE.executeTasks(this.f38249p.m19888k(), this.f38249p.m19893p(), arrayList);
    }

    /* renamed from: p */
    private void m24754p() {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings networkSettings : this.f38249p.mo19887j()) {
            arrayList.add(new C5260qf(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f38249p.m19878b())));
        }
        C5279rf c5279rf = new C5279rf();
        this.f38246m = c5279rf;
        c5279rf.mo21201a(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m24755y() {
        f fVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24778f());
        synchronized (this.f38258y) {
            try {
                if (this.f38249p.m19885h().m19823e() && this.f38246m.mo21198a()) {
                    ironLog.verbose(m24773b("all smashes are capped"));
                    m24763a(C3431I0.m18557a(this.f38249p.m19878b()), "all smashes are capped", false);
                    return;
                }
                if (!m24786q() && this.f38250q == f.SHOWING) {
                    IronLog.API.error(m24773b("load cannot be invoked while showing an ad"));
                    mo24404a(new IronSourceError(C3431I0.m18560d(this.f38249p.m19878b()), "load cannot be invoked while showing an ad"));
                    return;
                }
                if (this.f38249p.m19885h().m19819a() != C3646U0.a.AUTOMATIC_LOAD_WHILE_SHOW && this.f38249p.m19885h().m19819a() != C3646U0.a.MANUAL_WITH_LOAD_ON_SHOW && (((fVar = this.f38250q) != f.READY_TO_LOAD && fVar != f.READY_TO_SHOW) || C5168l.m22815a().m22821b(this.f38249p.m19878b()))) {
                    IronLog.API.error(m24773b("load is already in progress"));
                    return;
                }
                this.f38241h = IronSourceNetworkBridge.jsonObjectInit();
                m24726C();
                if (mo24411s()) {
                    this.f38253t.f28915f.m19356d();
                } else {
                    this.f38253t.f28915f.m19349a(m24785n());
                }
                this.f38248o = new C5399w5();
                if (this.f38249p.m19894q()) {
                    if (!this.f38235b.isEmpty()) {
                        this.f38238e.m23656a(this.f38235b);
                        this.f38235b.clear();
                    }
                    m24727H();
                } else {
                    m24769a(f.LOADING);
                }
                if (this.f38249p.m19894q()) {
                    return;
                }
                ironLog.verbose(m24773b("auction disabled"));
                m24728I();
                m24756z();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: z */
    private void m24756z() {
        C5117lh<Smash> m24725B = m24725B();
        if (m24725B.m22349c()) {
            m24763a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill", false);
        }
        Iterator<Smash> it = m24725B.m22347a().iterator();
        while (it.hasNext()) {
            it.next().m24897E();
        }
    }

    /* renamed from: D */
    public void mo24398D() {
        C5168l.m22815a().m22819a(this.f38249p.m19878b(), this.f38249p.m19883f());
    }

    /* renamed from: E */
    public boolean mo24399E() {
        return true;
    }

    /* renamed from: F */
    public boolean m24757F() {
        return true;
    }

    /* renamed from: G */
    public void m24758G() {
        Iterator<NetworkSettings> it = this.f38249p.mo19887j().iterator();
        while (it.hasNext()) {
            C5141c.m22536c().m22553b(it.next(), this.f38249p.m19878b(), m24780h());
        }
    }

    /* renamed from: a */
    public abstract Smash mo24401a(NetworkSettings networkSettings, BaseAdAdapter<?, Listener> baseAdAdapter, int i, String str, C3415H2 c3415h2);

    /* renamed from: c */
    public abstract JSONObject mo24407c(NetworkSettings networkSettings);

    /* renamed from: d */
    public abstract AbstractC3610S0 mo24408d();

    /* renamed from: h */
    public void m24781h(AbstractC5452z3<?> abstractC5452z3) {
        if (this.f38249p.m19885h().m19824f()) {
            mo24405a(abstractC5452z3, abstractC5452z3.m24906f());
        } else {
            m24770a(true, false, abstractC5452z3);
        }
    }

    /* renamed from: i */
    public abstract String mo24409i();

    /* renamed from: i */
    public void m24782i(AbstractC5452z3<?> abstractC5452z3) {
        if (this.f38249p.m19894q() && this.f38232J.compareAndSet(false, true)) {
            C3415H2 m24909i = abstractC5452z3.m24909i();
            this.f38237d.m22708a(m24909i, abstractC5452z3.m24912l(), this.f38242i);
            ArrayList<String> arrayList = new ArrayList<>();
            ConcurrentHashMap<String, C3415H2> concurrentHashMap = new ConcurrentHashMap<>();
            for (Smash smash : this.f38234a.m21662b()) {
                arrayList.add(smash.mo21203c());
                concurrentHashMap.put(smash.mo21203c(), smash.m24909i());
            }
            this.f38237d.m22710a(arrayList, concurrentHashMap, abstractC5452z3.m24912l(), this.f38242i, m24909i);
        }
    }

    /* renamed from: j */
    public String m24783j() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* renamed from: k */
    public String m24784k() {
        C3336Cd c3336Cd = this.f38243j;
        return c3336Cd == null ? "" : c3336Cd.m18020c();
    }

    /* renamed from: l */
    public abstract String mo24410l();

    /* renamed from: n */
    public boolean m24785n() {
        return false;
    }

    /* renamed from: q */
    public boolean m24786q() {
        return false;
    }

    /* renamed from: r */
    public boolean m24787r() {
        return false;
    }

    /* renamed from: s */
    public abstract boolean mo24411s();

    /* renamed from: t */
    public boolean m24788t() {
        boolean z;
        synchronized (this.f38258y) {
            try {
                f fVar = this.f38250q;
                z = fVar == f.LOADING || fVar == f.READY_TO_SHOW;
            } finally {
            }
        }
        return z;
    }

    /* renamed from: u */
    public boolean m24789u() {
        boolean z;
        synchronized (this.f38258y) {
            z = this.f38250q == f.READY_TO_SHOW;
        }
        return z;
    }

    /* renamed from: v */
    public boolean m24790v() {
        boolean z;
        synchronized (this.f38258y) {
            z = this.f38250q == f.AUCTION;
        }
        return z;
    }

    /* renamed from: w */
    public boolean m24791w() {
        boolean z;
        synchronized (this.f38258y) {
            z = this.f38250q == f.LOADING;
        }
        return z;
    }

    /* renamed from: x */
    public void m24792x() {
        if (mo19189c()) {
            mo19188a(new a());
        } else {
            m24755y();
        }
    }

    /* renamed from: a */
    private HandlerThreadC5110la m24729a(C3663V c3663v) {
        return null;
    }

    /* renamed from: c */
    private boolean m24743c(boolean z) {
        Boolean bool = this.f38223A;
        if (bool == null) {
            return false;
        }
        if (z && !bool.booleanValue() && m24787r()) {
            return true;
        }
        return !z && this.f38223A.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m24745d(NetworkSettings networkSettings) {
        IronLog.INTERNAL.verbose(m24773b("Start initializing provider " + networkSettings.getProviderInstanceName() + " on thread " + Thread.currentThread().getName()));
        AdData m24761a = m24761a(networkSettings, this.f38249p.mo19892o());
        AdapterBaseInterface m22553b = C5141c.m22536c().m22553b(networkSettings, this.f38249p.m19878b(), m24780h());
        if (m22553b != null) {
            try {
                m22553b.init(m24761a, ContextProvider.getInstance().getApplicationContext(), null);
            } catch (Exception e2) {
                C3327C4.m17884d().m17887a(e2);
                this.f38253t.f28919j.m18477g("initProvider - exception while calling networkAdapter.init with " + networkSettings.getProviderName() + " - " + e2);
            }
        }
        IronLog.INTERNAL.verbose(m24773b("Done initializing provider " + networkSettings.getProviderInstanceName() + " on thread " + Thread.currentThread().getName()));
    }

    /* renamed from: g */
    private List<C3415H2> m24750g() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (NetworkSettings networkSettings : this.f38249p.mo19887j()) {
            if (!networkSettings.isBidder(this.f38249p.m19878b()) && m24748e(networkSettings)) {
                C5260qf c5260qf = new C5260qf(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f38249p.m19878b()));
                if (!this.f38246m.mo21199b(c5260qf)) {
                    copyOnWriteArrayList.add(new C3415H2(c5260qf.mo21203c()));
                }
            }
        }
        return copyOnWriteArrayList;
    }

    /* renamed from: b */
    public void m24775b(boolean z) {
        m24770a(false, z, (AbstractC5452z3<?>) null);
    }

    /* renamed from: e */
    public C3682W0 m24777e() {
        return new C3682W0(this.f38249p.m19885h(), this);
    }

    /* renamed from: f */
    public String m24778f() {
        return m24773b((String) null);
    }

    /* renamed from: e */
    private boolean m24748e(NetworkSettings networkSettings) {
        AdapterBaseInterface m22553b = C5141c.m22536c().m22553b(networkSettings, this.f38249p.m19878b(), m24780h());
        if (m22553b instanceof AdapterSettingsInterface) {
            return this.f38234a.m21660a(this.f38249p.m19885h().m19819a(), networkSettings.getProviderInstanceName(), networkSettings.getProviderTypeForReflection(), m24759a(networkSettings, m22553b), m22553b, this.f38249p.m19878b());
        }
        return false;
    }

    /* renamed from: a */
    public void m24765a(Context context, boolean z) {
        IronLog.INTERNAL.verbose(m24773b("track = " + z));
        try {
            this.f38244k = z;
            if (z) {
                if (this.f38245l == null) {
                    this.f38245l = new NetworkStateReceiver(context, this);
                }
                context.getApplicationContext().registerReceiver(this.f38245l, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            } else if (this.f38245l != null) {
                context.getApplicationContext().unregisterReceiver(this.f38245l);
            }
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error("Got an error from receiver with message: " + e2.getMessage());
        }
    }

    @Override // com.ironsource.InterfaceC3729Yb
    /* renamed from: b */
    public void mo20278b() {
        IronLog.INTERNAL.verbose(m24778f());
        m24792x();
    }

    public AbstractC5434y3(InterfaceC3725Y7 interfaceC3725Y7, InterfaceC3707X7 interfaceC3707X7, C3663V c3663v, C3387Fa c3387Fa, C5366ua c5366ua) {
        this.f38236c = new ConcurrentHashMap<>();
        this.f38240g = "";
        this.f38244k = false;
        this.f38258y = new Object();
        this.f38259z = 0L;
        this.f38232J = new AtomicBoolean(false);
        this.f38257x = UUID.randomUUID();
        this.f38226D = interfaceC3725Y7.mo20265s();
        this.f38227E = interfaceC3707X7.mo20166i();
        this.f38228F = interfaceC3725Y7.mo20269x();
        this.f38229G = interfaceC3707X7.mo20173z();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("adUnit = " + c3663v.m19878b() + ", loading mode = " + c3663v.m19885h().m19819a());
        StringBuilder sb = new StringBuilder();
        sb.append(c3663v.m19878b());
        sb.append(" initiated object per waterfall mode");
        IronSourceUtils.m23073i(sb.toString());
        C5399w5 c5399w5 = new C5399w5();
        this.f38233K = m24729a(c3663v);
        this.f38256w = c5366ua;
        this.f38249p = c3663v;
        this.f38253t = new C3503M0(c3663v.m19878b(), C3503M0.b.MEDIATION, this);
        this.f38254u = mo24408d();
        this.f38251r = m24777e();
        m24769a(f.NONE);
        this.f38225C = c3387Fa;
        this.f38234a = new C4981eh<>(this.f38249p.m19881d().m18672f(), this.f38249p.m19881d().m18675i(), this);
        this.f38253t.f28914e.m23465a(mo24410l(), this.f38249p.m19885h().m19819a().toString());
        this.f38235b = new ConcurrentHashMap<>();
        this.f38243j = null;
        mo24398D();
        this.f38241h = IronSourceNetworkBridge.jsonObjectInit();
        if (this.f38249p.m19894q()) {
            this.f38237d = new C5161e(new C5162f(this.f38249p.m19881d(), IronSourceUtils.m23056d()));
        }
        this.f38238e = new C5285s2(this.f38249p.mo19887j(), this.f38249p.m19881d().m18669c());
        m24754p();
        m24753o();
        this.f38247n = new C5399w5();
        m24769a(f.READY_TO_LOAD);
        this.f38252s = new C4951d6(c3663v.m19874a(), this);
        this.f38255v = new C5263r();
        this.f38253t.f28914e.m23464a(C5399w5.m24564a(c5399w5));
        if (this.f38249p.m19885h().m19823e()) {
            ironLog.verbose("first automatic load");
            m24792x();
        }
    }

    /* renamed from: h */
    public UUID m24780h() {
        return this.f38257x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m24738b(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC3398G3> list2) {
        this.f38236c.clear();
        for (NetworkSettings networkSettings : this.f38249p.mo19887j()) {
            C5097kg c5097kg = this.f38231I;
            if (c5097kg == null || c5097kg.m22213a(networkSettings, this.f38249p.m19878b())) {
                if (!this.f38246m.mo21199b(new C5260qf(networkSettings.getProviderInstanceName(), networkSettings.getMaxAdsPerSession(this.f38249p.m19878b()))) && m24748e(networkSettings)) {
                    AdData m24761a = m24761a(networkSettings, (String) null);
                    if (networkSettings.isBidder(this.f38249p.m19878b())) {
                        AdapterBaseInterface m22553b = C5141c.m22536c().m22553b(networkSettings, this.f38249p.m19878b(), m24780h());
                        InterfaceC3434I3 m24776c = m24776c(networkSettings, m22553b);
                        if (m24776c != null) {
                            list2.add(new CallableC3398G3(networkSettings.getInstanceType(this.f38249p.m19878b()), networkSettings.getProviderInstanceName(), m24761a, m24776c, this, networkSettings));
                        } else {
                            this.f38253t.f28919j.m18477g(m22553b == null ? "prepareAuctionCandidates - could not load network adapter " + networkSettings.getProviderName() : "network adapter " + networkSettings.getProviderName() + " does not implementing BiddingDataInterface");
                        }
                    } else {
                        list.add(networkSettings.getProviderInstanceName());
                        sb.append(networkSettings.getInstanceType(this.f38249p.m19878b()));
                        sb.append(networkSettings.getProviderInstanceName());
                        sb.append(",");
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public InterfaceC3434I3 m24776c(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface instanceof InterfaceC3434I3) {
            return (InterfaceC3434I3) adapterBaseInterface;
        }
        BaseAdAdapter<?, Listener> m24760a = m24760a(networkSettings, this.f38249p.m19878b());
        if (!(m24760a instanceof InterfaceC3434I3)) {
            return null;
        }
        this.f38236c.put(networkSettings.getProviderInstanceName(), m24760a);
        return (InterfaceC3434I3) m24760a;
    }

    /* renamed from: g */
    public void m24779g(AbstractC5452z3<?> abstractC5452z3) {
        this.f38254u.mo19519d(abstractC5452z3.m24906f());
    }

    /* renamed from: c */
    private boolean m24742c(EnumC3449J0 enumC3449J0) {
        return new ArrayList(Arrays.asList(EnumC3449J0.LOAD_AD_SUCCESS, EnumC3449J0.LOAD_AD_FAILED, EnumC3449J0.LOAD_AD_FAILED_WITH_REASON, EnumC3449J0.AUCTION_SUCCESS, EnumC3449J0.AUCTION_FAILED, EnumC3449J0.AUCTION_FAILED_NO_CANDIDATES, EnumC3449J0.AD_FORMAT_CAPPED, EnumC3449J0.AD_OPENED, EnumC3449J0.SHOW_AD, EnumC3449J0.SHOW_AD_FAILED, EnumC3449J0.AD_CLICKED, EnumC3449J0.RELOAD_AD_FAILED_WITH_REASON, EnumC3449J0.RELOAD_AD_SUCCESS, EnumC3449J0.AD_LEFT_APPLICATION)).contains(enumC3449J0);
    }

    /* renamed from: a */
    public void m24769a(f fVar) {
        synchronized (this.f38258y) {
            IronLog.INTERNAL.verbose("set current state to = " + fVar);
            this.f38250q = fVar;
        }
    }

    @Override // com.ironsource.InterfaceC3700X0
    /* renamed from: e */
    public void mo20154e(AbstractC5452z3<?> abstractC5452z3) {
        IronLog.INTERNAL.verbose(m24773b(abstractC5452z3.m24911k()));
        this.f38253t.f28918i.m19065a(m24784k());
        this.f38254u.mo19509a(this.f38243j, abstractC5452z3.m24906f());
    }

    @Override // com.ironsource.InterfaceC3534Nd
    /* renamed from: c */
    public boolean mo19189c() {
        HandlerThreadC5110la handlerThreadC5110la = this.f38233K;
        if (handlerThreadC5110la == null || handlerThreadC5110la == Thread.currentThread()) {
            return false;
        }
        return this.f38249p.m19889l();
    }

    /* renamed from: a */
    public boolean m24771a(f fVar, f fVar2) {
        boolean z;
        synchronized (this.f38258y) {
            try {
                if (this.f38250q == fVar) {
                    IronLog.INTERNAL.verbose("expected state = " + fVar + ", state to set = " + fVar2);
                    this.f38250q = fVar2;
                    z = true;
                } else {
                    IronLog.INTERNAL.verbose("wrong state, current state = " + this.f38250q + ", expected state = " + fVar);
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* renamed from: d */
    private boolean m24746d(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (this.f38234a.m21661a(adapterBaseInterface, this.f38249p.m19878b(), networkSettings.getProviderInstanceName())) {
            return false;
        }
        return networkSettings.shouldEarlyInit(networkSettings.isBidder(this.f38249p.m19878b()));
    }

    /* renamed from: a */
    public void m24766a(AbstractC3610S0 abstractC3610S0) {
        this.f38254u = abstractC3610S0;
    }

    /* renamed from: a */
    public BaseAdAdapter<?, Listener> m24760a(NetworkSettings networkSettings, IronSource.EnumC5137a enumC5137a) {
        BaseAdAdapter<?, Listener> baseAdAdapter = (BaseAdAdapter<?, Listener>) C5141c.m22536c().m22548a(networkSettings, enumC5137a, m24780h());
        if (baseAdAdapter != null) {
            return baseAdAdapter;
        }
        return null;
    }

    @Override // com.ironsource.InterfaceC3700X0
    /* renamed from: d */
    public void mo20153d(AbstractC5452z3<?> abstractC5452z3) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24773b(abstractC5452z3.m24911k()));
        if (!abstractC5452z3.m24908h().equals(this.f38234a.m21664c())) {
            ironLog.error(m24773b("invoked from " + abstractC5452z3.mo21203c() + " with state = " + this.f38250q + " auctionId: " + abstractC5452z3.m24908h() + " and the current id is " + this.f38234a.m21664c()));
            C3411Gg c3411Gg = this.f38253t.f28919j;
            StringBuilder sb = new StringBuilder("onAdLoadSuccess invoked with state = ");
            sb.append(this.f38250q);
            c3411Gg.m18486p(sb.toString());
            return;
        }
        if (this.f38249p.m19890m()) {
            List<Smash> m21662b = this.f38234a.m21662b();
            C5098kh c5098kh = new C5098kh(this.f38249p);
            boolean m22216a = c5098kh.m22216a(abstractC5452z3, m21662b);
            synchronized (this.f38258y) {
                if (m22216a) {
                    try {
                        if (m24788t()) {
                            m24782i(abstractC5452z3);
                        }
                    } finally {
                    }
                }
                if (c5098kh.m22217a(m21662b)) {
                    m24782i(c5098kh.m22219c(m21662b));
                }
            }
        }
        this.f38235b.put(abstractC5452z3.mo21203c(), C5285s2.a.ISAuctionPerformanceLoadedSuccessfully);
        if (m24771a(f.LOADING, f.READY_TO_SHOW)) {
            long m24564a = C5399w5.m24564a(this.f38248o);
            if (mo24411s()) {
                this.f38253t.f28915f.m19339a(m24564a);
            } else {
                this.f38253t.f28915f.m19346a(m24564a, m24785n());
            }
            if (this.f38249p.m19885h().m19823e()) {
                this.f38252s.m21415a(0L);
            }
            if (!this.f38249p.m19890m()) {
                m24782i(abstractC5452z3);
            }
            m24781h(abstractC5452z3);
        }
    }

    /* renamed from: a */
    public void m24770a(boolean z, boolean z2, AbstractC5452z3<?> abstractC5452z3) {
        synchronized (this.f38258y) {
            try {
                Boolean bool = this.f38223A;
                if (bool != null) {
                    if (bool.booleanValue() != z) {
                    }
                }
                this.f38223A = Boolean.valueOf(z);
                long j = 0;
                if (this.f38259z != 0) {
                    j = new Date().getTime() - this.f38259z;
                }
                this.f38259z = new Date().getTime();
                this.f38253t.f28915f.m19350a(z, j, z2);
                AdInfo m24906f = abstractC5452z3 != null ? abstractC5452z3.m24906f() : this.f38224B;
                this.f38224B = m24906f;
                AbstractC3610S0 abstractC3610S0 = this.f38254u;
                if (!z) {
                    m24906f = null;
                }
                abstractC3610S0.mo19514a(z, m24906f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public BaseAdAdapter<?, Listener> m24772b(NetworkSettings networkSettings) {
        BaseAdAdapter<?, Listener> remove = this.f38236c.remove(networkSettings.getProviderInstanceName());
        return remove != null ? remove : m24760a(networkSettings, this.f38249p.m19878b());
    }

    @Override // com.ironsource.InterfaceC5206o
    /* renamed from: a */
    public void mo23188a() {
        if (this.f38249p.m19885h().m19823e()) {
            m24769a(f.READY_TO_LOAD);
            m24775b(true);
            m24792x();
        }
    }

    /* renamed from: b */
    private boolean m24740b(EnumC3449J0 enumC3449J0) {
        return !new ArrayList(Arrays.asList(EnumC3449J0.INIT_STARTED, EnumC3449J0.LOAD_AD, EnumC3449J0.AUCTION_REQUEST, EnumC3449J0.AUCTION_REQUEST_WATERFALL, EnumC3449J0.AUCTION_FAILED_NO_CANDIDATES, EnumC3449J0.COLLECT_TOKEN, EnumC3449J0.COLLECT_TOKENS_COMPLETED, EnumC3449J0.COLLECT_TOKENS_FAILED, EnumC3449J0.INSTANCE_COLLECT_TOKEN, EnumC3449J0.INSTANCE_COLLECT_TOKEN_SUCCESS, EnumC3449J0.INSTANCE_COLLECT_TOKEN_FAILED, EnumC3449J0.INSTANCE_COLLECT_TOKEN_TIMED_OUT)).contains(enumC3449J0);
    }

    @Override // com.ironsource.InterfaceC3730Yc
    /* renamed from: a */
    public void mo20279a(boolean z) {
        if (!this.f38244k || this.f38249p.m19885h().m19824f()) {
            return;
        }
        IronLog.INTERNAL.verbose("network availability changed to - " + z);
        if (m24743c(z)) {
            m24770a(z, false, (AbstractC5452z3<?>) null);
        }
    }

    /* renamed from: b */
    public void m24774b(C3415H2 c3415h2, String str) {
        if (c3415h2 != null) {
            C5216o9 m18505a = c3415h2.m18505a(str);
            if (m18505a != null) {
                Iterator it = new HashSet(this.f38225C.m18353a()).iterator();
                while (it.hasNext()) {
                    ImpressionDataListener impressionDataListener = (ImpressionDataListener) it.next();
                    IronLog.CALLBACK.info(m24773b("onImpressionSuccess " + impressionDataListener.getClass().getSimpleName() + ": " + m18505a));
                    impressionDataListener.onImpressionSuccess(m18505a);
                }
                return;
            }
            return;
        }
        IronLog.INTERNAL.error(m24773b("reportImpressionDataToPublisher - no auctionResponseItem or listener"));
        C3503M0 c3503m0 = this.f38253t;
        if (c3503m0 != null) {
            c3503m0.f28919j.m18477g("reportImpressionDataToPublisher - no auctionResponseItem or listener");
        }
    }

    /* renamed from: a */
    public LoadWhileShowSupportState m24759a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return LoadWhileShowSupportState.NONE;
    }

    /* renamed from: a */
    private String m24731a(List<C3415H2> list, String str) {
        IronLog.INTERNAL.verbose(m24773b("waterfall.size() = " + list.size()));
        this.f38235b.clear();
        StringBuilder sb = new StringBuilder();
        CopyOnWriteArrayList<Smash> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            C3415H2 c3415h2 = list.get(i);
            Smash m24730a = m24730a(c3415h2, str);
            if (m24730a != null) {
                copyOnWriteArrayList.add(m24730a);
                sb.append(m24762a(c3415h2, m24730a.m24912l()));
            }
            if (i != list.size() - 1) {
                sb.append(",");
            }
        }
        this.f38234a.m21658a(this.f38249p.m19885h().m19819a(), copyOnWriteArrayList, str);
        this.f38236c.clear();
        IronLog.INTERNAL.verbose(m24773b("updateWaterfall() - next waterfall is " + ((Object) sb)));
        return sb.toString();
    }

    /* renamed from: b */
    private void m24739b(JSONObject jSONObject) {
        int i;
        try {
            if (jSONObject == null) {
                this.f38249p.m19879b(false);
                IronLog.INTERNAL.verbose(m24773b("loading configuration from auction response is null, using the following: " + this.f38249p.m19895r()));
                return;
            }
            try {
                if (jSONObject.has(C5142d.f36206x) && (i = jSONObject.getInt(C5142d.f36206x)) > 0) {
                    this.f38249p.m19876a(i);
                }
                if (jSONObject.has(C5142d.f36207y)) {
                    this.f38249p.m19877a(jSONObject.getBoolean(C5142d.f36207y));
                }
                this.f38249p.m19879b(jSONObject.optBoolean(C5142d.f36208z, false));
                IronLog.INTERNAL.verbose(m24773b(this.f38249p.m19895r()));
            } catch (JSONException e2) {
                C3327C4.m17884d().m17887a(e2);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.f38249p.m19878b() + " Error: " + e2.getMessage());
                ironLog.verbose(m24773b(this.f38249p.m19895r()));
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(m24773b(this.f38249p.m19895r()));
            throw th;
        }
    }

    @Override // com.ironsource.InterfaceC5003fh
    /* renamed from: a */
    public void mo21754a(int i) {
        this.f38253t.f28919j.m18492v("waterfalls hold too many with size = " + i);
    }

    /* renamed from: a */
    private Smash m24730a(C3415H2 c3415h2, String str) {
        NetworkSettings m19875a = this.f38249p.m19875a(c3415h2.m18508c());
        if (m19875a != null) {
            C5141c.m22536c().m22553b(m19875a, this.f38249p.m19878b(), m24780h());
            BaseAdAdapter<?, Listener> m24772b = m24772b(m19875a);
            if (m24772b != null) {
                Smash mo24401a = mo24401a(m19875a, m24772b, this.f38226D.mo21297a(this.f38249p.m19878b()), str, c3415h2);
                this.f38235b.put(c3415h2.m18508c(), C5285s2.a.ISAuctionPerformanceDidntAttemptToLoad);
                return mo24401a;
            }
            IronLog.INTERNAL.error(m24773b("addSmashToWaterfall - could not load ad adapter for " + m19875a.getProviderInstanceName()));
            return null;
        }
        String str2 = "could not find matching provider settings for auction response item - item = " + c3415h2.m18508c() + " state = " + this.f38250q;
        IronLog.INTERNAL.error(m24773b(str2));
        this.f38253t.f28919j.m18479i(str2);
        return null;
    }

    /* renamed from: b */
    public String m24773b(String str) {
        String str2 = this.f38249p.m19878b().name() + " state:" + this.f38250q;
        return TextUtils.isEmpty(str) ? str2 : AbstractC8323vk.m35212w(str2, " - ", str);
    }

    /* renamed from: a */
    public void m24763a(int i, String str, boolean z) {
        int i2;
        String str2;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        m24769a(f.READY_TO_LOAD);
        ironLog.verbose(m24773b("errorCode = " + i + ", errorReason = " + str));
        if (this.f38249p.m19885h().m19824f()) {
            if (z) {
                i2 = i;
                str2 = str;
            } else {
                i2 = i;
                str2 = str;
                this.f38253t.f28915f.m19342a(C5399w5.m24564a(this.f38248o), i2, str2, m24785n());
            }
            mo24404a(new IronSourceError(i2, str2));
        } else {
            if (!z) {
                this.f38253t.f28919j.m18469b(i, str);
            }
            m24775b(false);
        }
        this.f38251r.m20009e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public Map<String, Object> m24736b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        HashMap hashMap = new HashMap();
        try {
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER, networkSettings.getProviderDefaultInstance());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface.getAdapterVersion());
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface.getNetworkSDKVersion());
            hashMap.put("spId", networkSettings.getSubProviderId());
            hashMap.put("instanceType", Integer.valueOf(networkSettings.getInstanceType(this.f38249p.m19878b())));
            hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(m24752m()));
            return hashMap;
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "getProviderEventData " + networkSettings.getProviderDefaultInstance(), e2);
            return hashMap;
        }
    }

    /* renamed from: a */
    public void mo24405a(AbstractC5452z3<?> abstractC5452z3, AdInfo adInfo) {
        this.f38254u.mo19518c(adInfo);
    }

    /* renamed from: a */
    public void mo24404a(IronSourceError ironSourceError) {
        C5168l.m22815a().m22820b(this.f38249p.m19878b(), ironSourceError);
    }

    /* renamed from: a */
    public AdData m24761a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(mo24407c(networkSettings), this.f38249p.m19878b(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24734a(Map<String, Object> map, List<String> list, StringBuilder sb, List<CallableC3398G3> list2) {
        if (list2.isEmpty()) {
            m24733a(map, list, sb.toString());
            return;
        }
        C3452J3 c3452j3 = new C3452J3();
        e eVar = new e(map, sb, list);
        this.f38253t.f28916g.m17947a();
        c3452j3.m18688a(list2, eVar, this.f38249p.m19882e(), TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24733a(Map<String, Object> map, List<String> list, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24773b("auction waterfallString = " + str));
        boolean z = false;
        if (map.size() == 0 && list.size() == 0) {
            ironLog.verbose(m24773b("auction failed - no candidates"));
            this.f38253t.f28917h.m22071a(1005, "No candidates available for auctioning");
            m24763a(C3431I0.m18561e(this.f38249p.m19878b()), "no available ad to load", false);
            return;
        }
        this.f38253t.f28917h.m22077b(str);
        if (this.f38237d != null) {
            int mo21297a = this.f38226D.mo21297a(this.f38249p.m19878b());
            C5164h c5164h = new C5164h(this.f38249p.m19878b());
            c5164h.m22747b(IronSourceUtils.m23071g());
            c5164h.m22743a(map);
            c5164h.m22742a(list);
            c5164h.m22737a(this.f38238e);
            c5164h.m22733a(mo21297a);
            c5164h.m22738a(this.f38256w);
            c5164h.m22753d(this.f38230H);
            C5097kg c5097kg = this.f38231I;
            if (c5097kg != null && c5097kg.m22215c()) {
                z = true;
            }
            c5164h.m22756e(z);
            m24764a(ContextProvider.getInstance().getApplicationContext(), c5164h, this);
            return;
        }
        ironLog.error(m24773b("mAuctionHandler is null"));
    }

    /* renamed from: a */
    public void m24764a(Context context, C5164h c5164h, InterfaceC5083k2 interfaceC5083k2) {
        C5161e c5161e = this.f38237d;
        if (c5161e != null) {
            c5161e.m22705a(context, c5164h, interfaceC5083k2);
        } else {
            IronLog.INTERNAL.error(m24773b("mAuctionHandler is null"));
        }
    }

    @Override // com.ironsource.InterfaceC5083k2
    /* renamed from: a */
    public void mo19015a(List<C3415H2> list, String str, C3415H2 c3415h2, JSONObject jSONObject, JSONObject jSONObject2, int i, long j, int i2, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24778f());
        if (m24790v()) {
            this.f38240g = "";
            this.f38239f = i;
            this.f38242i = c3415h2;
            this.f38241h = jSONObject;
            if (!TextUtils.isEmpty(str2)) {
                this.f38253t.f28919j.m18449a(i2, str2);
            }
            m24735a(jSONObject2);
            if (this.f38255v.mo23498a(this.f38249p.m19878b())) {
                this.f38253t.f28917h.m22076a(str);
                m24763a(IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped", true);
                return;
            }
            String m24731a = m24731a(list, str);
            this.f38253t.f28917h.m22073a(j, this.f38249p.m19895r() + ";wtf=" + list.size());
            this.f38253t.f28917h.m22078c(m24731a);
            m24769a(f.LOADING);
            m24756z();
            return;
        }
        StringBuilder m4597n = AbstractC0804Lz.m4597n("unexpected auction success for auctionId - ", str, " state = ");
        m4597n.append(this.f38250q);
        ironLog.error(m24773b(m4597n.toString()));
        this.f38253t.f28919j.m18481k("unexpected auction success, state = " + this.f38250q);
    }

    @Override // com.ironsource.InterfaceC5083k2
    /* renamed from: a */
    public void mo19014a(int i, String str, int i2, String str2, long j) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24778f());
        if (m24790v()) {
            String str3 = "Auction failed (error " + i + " - " + str + ")";
            ironLog.verbose(m24773b(str3));
            IronSourceUtils.m23073i(mo24409i() + ": " + str3);
            this.f38239f = i2;
            this.f38240g = str2;
            this.f38241h = IronSourceNetworkBridge.jsonObjectInit();
            if (this.f38249p.m19881d().m18680n()) {
                ironLog.verbose(m24773b("Moving to fallback waterfall"));
                m24728I();
            }
            this.f38253t.f28917h.m22072a(j, i, str);
            m24769a(f.LOADING);
            m24756z();
            return;
        }
        String str4 = "unexpected auction fail - error = " + i + ", " + str + " state = " + this.f38250q;
        ironLog.error(m24773b(str4));
        this.f38253t.f28919j.m18480j(str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c1 A[ORIG_RETURN, RETURN] */
    @Override // com.ironsource.InterfaceC3700X0
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo20151a(com.ironsource.mediationsdk.logger.IronSourceError r7, com.ironsource.AbstractC5452z3<?> r8) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.AbstractC5434y3.mo20151a(com.ironsource.mediationsdk.logger.IronSourceError, com.ironsource.z3):void");
    }

    @Override // com.ironsource.InterfaceC3700X0
    /* renamed from: a */
    public void mo20152a(AbstractC5452z3<?> abstractC5452z3) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24773b(abstractC5452z3.m24911k()));
        this.f38253t.f28918i.m19078g(m24784k());
        this.f38234a.m21659a(abstractC5452z3);
        this.f38234a.m21663b(abstractC5452z3);
        this.f38246m.mo21200a(abstractC5452z3);
        if (this.f38246m.mo21199b(abstractC5452z3)) {
            ironLog.verbose(m24773b(abstractC5452z3.mo21203c() + " was session capped"));
            abstractC5452z3.m24899N();
            IronSourceUtils.m23073i(abstractC5452z3.mo21203c() + " was session capped");
        }
        this.f38229G.mo18443a(ContextProvider.getInstance().getApplicationContext(), m24784k(), this.f38249p.m19878b());
        if (this.f38228F.mo18445c(ContextProvider.getInstance().getApplicationContext(), this.f38243j, this.f38249p.m19878b())) {
            ironLog.verbose(m24773b("placement " + m24784k() + " is capped"));
            this.f38253t.f28918i.m19073b(m24784k(), null);
        }
        this.f38227E.mo21299b(this.f38249p.m19878b());
        if (this.f38249p.m19894q()) {
            C3415H2 m24909i = abstractC5452z3.m24909i();
            this.f38237d.m22709a(m24909i, abstractC5452z3.m24912l(), this.f38242i, m24784k());
            this.f38235b.put(abstractC5452z3.mo21203c(), C5285s2.a.ISAuctionPerformanceShowedSuccessfully);
            if (mo24399E()) {
                m24774b(m24909i, m24784k());
            }
        }
        m24779g(abstractC5452z3);
        if (this.f38249p.m19885h().m19823e()) {
            m24775b(false);
        }
        this.f38251r.m20012h();
    }

    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        HashMap m34594l = AbstractC13186t92.m34594l(IronSourceConstants.EVENTS_PROVIDER, "Mediation");
        m34594l.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        JSONObject jSONObject = this.f38241h;
        if (jSONObject != null && jSONObject.length() > 0) {
            m34594l.put("genericParams", this.f38241h);
        }
        m34594l.put("sessionDepth", Integer.valueOf(this.f38226D.mo21297a(this.f38249p.m19878b())));
        if (m24742c(enumC3449J0)) {
            m34594l.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f38239f));
            if (!TextUtils.isEmpty(this.f38240g)) {
                m34594l.put(IronSourceConstants.AUCTION_FALLBACK, this.f38240g);
            }
        }
        if (m24740b(enumC3449J0) && !TextUtils.isEmpty(this.f38234a.m21664c())) {
            m34594l.put("auctionId", this.f38234a.m21664c());
        }
        return m34594l;
    }

    /* renamed from: a */
    public void m24768a(C5366ua c5366ua) {
        this.f38256w = c5366ua;
    }

    /* renamed from: a */
    private void m24735a(JSONObject jSONObject) {
        this.f38255v.mo23497a(this.f38249p.m19878b(), jSONObject != null ? jSONObject.optBoolean(C5142d.f36188f, false) : false);
        m24739b(jSONObject);
    }

    /* renamed from: a */
    public String m24762a(C3415H2 c3415h2, int i) {
        return AbstractC8323vk.m35198i(i, c3415h2.m18508c());
    }

    /* renamed from: a */
    public void m24767a(C5097kg c5097kg) {
        this.f38231I = c5097kg;
        if (c5097kg != null) {
            this.f38230H = true;
        } else {
            this.f38230H = false;
        }
        this.f38223A = null;
    }

    @Override // com.ironsource.InterfaceC3416H3
    /* renamed from: a */
    public void mo18520a(NetworkSettings networkSettings) {
        AdapterBaseInterface m22553b = C5141c.m22536c().m22553b(networkSettings, this.f38249p.m19878b(), m24780h());
        if (m22553b != null) {
            this.f38253t.f28916g.m17954b(m24736b(networkSettings, m22553b));
        }
    }

    @Override // com.ironsource.InterfaceC3416H3
    /* renamed from: a */
    public void mo18521a(String str) {
        this.f38253t.f28919j.m18477g(str);
    }

    @Override // com.ironsource.InterfaceC3534Nd
    /* renamed from: a */
    public void mo19188a(Runnable runnable) {
        HandlerThreadC5110la handlerThreadC5110la = this.f38233K;
        if (handlerThreadC5110la != null) {
            handlerThreadC5110la.m22259a(runnable);
        }
    }
}
