package com.ironsource;

import android.text.TextUtils;
import com.ironsource.C3503M0;
import com.ironsource.C3607Rf;
import com.ironsource.InterfaceC3700X0;
import com.ironsource.InterfaceC4916b9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.mediationsdk.C5142d;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;

/* renamed from: com.ironsource.z3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC5452z3<Listener extends InterfaceC3700X0> implements NetworkInitializationListener, C3607Rf.a, InterfaceC3485L0, AdapterAdListener, InterfaceC4916b9.b {

    /* renamed from: a */
    protected C5375v0 f38329a;

    /* renamed from: b */
    protected Listener f38330b;

    /* renamed from: c */
    protected BaseAdAdapter<?, AdapterAdListener> f38331c;

    /* renamed from: d */
    protected C3503M0 f38332d;

    /* renamed from: e */
    protected h f38333e;

    /* renamed from: g */
    protected C3336Cd f38335g;

    /* renamed from: h */
    protected C5082k1 f38336h;

    /* renamed from: i */
    protected JSONObject f38337i;

    /* renamed from: j */
    protected String f38338j;

    /* renamed from: k */
    protected AdData f38339k;

    /* renamed from: l */
    protected Long f38340l;

    /* renamed from: m */
    protected C5399w5 f38341m;

    /* renamed from: o */
    private final C3415H2 f38343o;

    /* renamed from: p */
    private final InterfaceC3534Nd f38344p;

    /* renamed from: f */
    private AtomicBoolean f38334f = new AtomicBoolean(false);

    /* renamed from: n */
    private C3607Rf f38342n = new C3607Rf(TimeUnit.SECONDS.toMillis(m24893s()));

    /* renamed from: q */
    protected final Object f38345q = new Object();

    /* renamed from: com.ironsource.z3$a */
    public class a extends AbstractRunnableC4983a {
        public a() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5452z3.this.m24880L();
        }
    }

    /* renamed from: com.ironsource.z3$b */
    public class b extends AbstractRunnableC4983a {
        public b() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5452z3.this.m24879K();
        }
    }

    /* renamed from: com.ironsource.z3$c */
    public class c extends AbstractRunnableC4983a {

        /* renamed from: b */
        final /* synthetic */ int f38348b;

        /* renamed from: c */
        final /* synthetic */ String f38349c;

        public c(int i, String str) {
            this.f38348b = i;
            this.f38349c = str;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5452z3.this.m24881a(this.f38348b, this.f38349c);
        }
    }

    /* renamed from: com.ironsource.z3$d */
    public class d extends AbstractRunnableC4983a {
        public d() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5452z3.this.m24877I();
        }
    }

    /* renamed from: com.ironsource.z3$e */
    public class e extends AbstractRunnableC4983a {

        /* renamed from: b */
        final /* synthetic */ AdapterErrorType f38352b;

        /* renamed from: c */
        final /* synthetic */ int f38353c;

        /* renamed from: d */
        final /* synthetic */ String f38354d;

        public e(AdapterErrorType adapterErrorType, int i, String str) {
            this.f38352b = adapterErrorType;
            this.f38353c = i;
            this.f38354d = str;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5452z3.this.m24882a(this.f38352b, this.f38353c, this.f38354d);
        }
    }

    /* renamed from: com.ironsource.z3$f */
    public class f extends AbstractRunnableC4983a {
        public f() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5452z3.this.m24878J();
        }
    }

    /* renamed from: com.ironsource.z3$g */
    public class g extends AbstractRunnableC4983a {
        public g() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            AbstractC5452z3.this.m24876H();
        }
    }

    /* renamed from: com.ironsource.z3$h */
    public enum h {
        NONE,
        INIT_IN_PROGRESS,
        READY_TO_LOAD,
        LOADING,
        LOADED,
        SHOWING,
        FAILED
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC5452z3(InterfaceC3534Nd interfaceC3534Nd, C5375v0 c5375v0, BaseAdAdapter<?, ?> baseAdAdapter, C5082k1 c5082k1, C3415H2 c3415h2, Listener listener) {
        this.f38329a = c5375v0;
        this.f38330b = listener;
        this.f38332d = new C3503M0(c5375v0.m24428a(), C3503M0.b.PROVIDER, this);
        this.f38336h = c5082k1;
        this.f38337i = c5082k1.m22140c();
        this.f38331c = baseAdAdapter;
        this.f38343o = c3415h2;
        this.f38344p = interfaceC3534Nd;
        m24901a(h.NONE);
    }

    /* renamed from: D */
    private boolean m24874D() {
        return this.f38333e == h.INIT_IN_PROGRESS;
    }

    /* renamed from: F */
    private void m24875F() {
        IronLog.INTERNAL.verbose(m24904d());
        m24901a(h.LOADING);
        m24902a(false);
        try {
            this.f38342n.m19505a((C3607Rf.a) this);
            mo21181G();
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage() + " - state = " + this.f38333e;
            IronLog.INTERNAL.error(m24900a(str));
            C3503M0 c3503m0 = this.f38332d;
            if (c3503m0 != null) {
                c3503m0.f28919j.m18477g(str);
            }
            onAdLoadFailed(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H */
    public void m24876H() {
        IronLog.INTERNAL.verbose(m24904d());
        C3503M0 c3503m0 = this.f38332d;
        if (c3503m0 != null) {
            c3503m0.f28918i.m19065a(m24910j());
        }
        this.f38330b.mo20154e(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I */
    public void m24877I() {
        boolean z;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24904d());
        C3607Rf c3607Rf = this.f38342n;
        if (c3607Rf != null) {
            c3607Rf.m19506e();
        }
        synchronized (this.f38345q) {
            try {
                h hVar = this.f38333e;
                z = false;
                if (hVar == h.LOADING) {
                    long m24564a = C5399w5.m24564a(this.f38341m);
                    ironLog.verbose(m24900a("Load duration = " + m24564a));
                    if (this.f38332d != null) {
                        if (mo21188v()) {
                            this.f38332d.f28915f.m19339a(m24564a);
                        } else {
                            this.f38332d.f28915f.m19346a(m24564a, false);
                        }
                    }
                    m24901a(h.LOADED);
                    z = mo21182O();
                } else if (hVar != h.FAILED) {
                    ironLog.error(m24900a("unexpected load success for " + m24911k() + ", state - " + this.f38333e));
                    h hVar2 = this.f38333e;
                    StringBuilder sb = new StringBuilder("unexpected load success, state - ");
                    sb.append(hVar2);
                    String sb2 = sb.toString();
                    if (this.f38332d != null) {
                        if (mo21188v()) {
                            this.f38332d.f28919j.m18489s(sb2);
                        } else {
                            this.f38332d.f28919j.m18486p(sb2);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            this.f38330b.mo20153d(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m24878J() {
        IronLog.INTERNAL.verbose(m24904d());
        m24901a(h.SHOWING);
        C3503M0 c3503m0 = this.f38332d;
        if (c3503m0 != null) {
            c3503m0.f28918i.m19078g(m24910j());
        }
        this.f38330b.mo20152a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K */
    public void m24879K() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24904d());
        if (m24874D()) {
            C3607Rf c3607Rf = this.f38342n;
            if (c3607Rf != null) {
                c3607Rf.m19506e();
            }
            m24901a(h.READY_TO_LOAD);
            m24875F();
            return;
        }
        if (this.f38333e == h.FAILED) {
            return;
        }
        ironLog.error(m24900a("unexpected init success for " + m24911k() + ", state - " + this.f38333e));
        if (this.f38332d != null) {
            this.f38332d.f28919j.m18484n("unexpected init success, state - " + this.f38333e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L */
    public void m24880L() {
        long m24564a = C5399w5.m24564a(this.f38341m);
        IronLog ironLog = IronLog.INTERNAL;
        StringBuilder m4815v = AbstractC9327Mm1.m4815v(m24564a, "Load duration = ", ", state = ");
        m4815v.append(this.f38333e);
        m4815v.append(", isBidder = ");
        m4815v.append(m24920w());
        ironLog.verbose(m24900a(m4815v.toString()));
        synchronized (this.f38345q) {
            try {
                if (m24923z()) {
                    m24901a(h.FAILED);
                    C3503M0 c3503m0 = this.f38332d;
                    if (c3503m0 != null) {
                        c3503m0.f28915f.m19344a(m24564a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, false);
                        this.f38332d.f28915f.m19342a(m24564a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, "time out", false);
                    }
                    this.f38330b.mo20151a(ErrorBuilder.buildLoadFailedError("time out"), this);
                    return;
                }
                ironLog.error(m24900a("unexpected timeout for " + m24911k() + ", state - " + this.f38333e + ", error - 1025"));
                if (this.f38332d != null) {
                    this.f38332d.f28919j.m18491u("unexpected timeout, state - " + this.f38333e + ", error - 1025");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: o */
    private int m24892o() {
        return 1;
    }

    /* renamed from: s */
    private int m24893s() {
        C3415H2 c3415h2 = this.f38343o;
        if (c3415h2 == null) {
            return this.f38329a.m24433f();
        }
        Integer m18511f = c3415h2.m18511f();
        int m24433f = (m18511f == null || m18511f.intValue() <= 0) ? this.f38329a.m24433f() : m18511f.intValue();
        IronLog.INTERNAL.verbose(m24900a("Load timeout for " + this.f38343o.m18508c() + " - " + m24433f + " seconds"));
        return m24433f;
    }

    /* renamed from: A */
    public AtomicBoolean m24894A() {
        return this.f38334f;
    }

    /* renamed from: B */
    public boolean m24895B() {
        return m24922y();
    }

    /* renamed from: C */
    public boolean m24896C() {
        return this.f38333e == h.SHOWING;
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* renamed from: E */
    public void m24897E() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24904d());
        C3415H2 m24909i = m24909i();
        String m18516k = m24909i.m18516k();
        Map<String, Object> m17840a = C3315Ba.m17840a(m24909i.m18506a());
        m17840a.put("adUnit", this.f38329a.m24428a());
        m24903b(m18516k);
        try {
            boolean z = false;
            if (mo21188v()) {
                this.f38332d.f28915f.m19356d();
            } else {
                this.f38332d.f28915f.m19349a(false);
            }
            this.f38340l = null;
            this.f38341m = new C5399w5();
            this.f38339k = mo21186a(m18516k, m17840a);
            synchronized (this.f38345q) {
                if (this.f38333e != h.NONE) {
                    z = true;
                } else {
                    m24901a(h.INIT_IN_PROGRESS);
                }
            }
            if (z) {
                String str = "loadAd - incorrect state while loading, state = " + this.f38333e;
                ironLog.error(m24900a(str));
                this.f38332d.f28919j.m18477g(str);
                onInitFailed(C3431I0.m18559c(this.f38329a.m24428a()), str);
                return;
            }
            this.f38342n.m19505a((C3607Rf.a) this);
            ?? networkAdapter = this.f38331c.getNetworkAdapter();
            if (networkAdapter != 0) {
                networkAdapter.init(this.f38339k, ContextProvider.getInstance().getApplicationContext(), this);
                return;
            }
            String str2 = "loadAd - network adapter not available " + m24911k();
            ironLog.error(m24900a(str2));
            onInitFailed(C3431I0.m18559c(this.f38329a.m24428a()), str2);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String str3 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m24900a(str3));
            C3503M0 c3503m0 = this.f38332d;
            if (c3503m0 != null) {
                c3503m0.f28919j.m18477g(str3);
            }
            onInitFailed(C3431I0.m18559c(this.f38329a.m24428a()), str3);
        }
    }

    /* renamed from: G */
    public void mo21181G() {
        Object obj = this.f38331c;
        if (obj instanceof AdapterAdFullScreenInterface) {
            ((AdapterAdFullScreenInterface) obj).loadAd(this.f38339k, ContextProvider.getInstance().getCurrentActiveActivity(), this);
        } else {
            IronLog.INTERNAL.error(m24900a("adapter not instance of AdapterAdFullScreenInterface"));
        }
    }

    /* renamed from: M */
    public void m24898M() {
        synchronized (this) {
            if (this.f38331c != null) {
                try {
                    this.f38331c = null;
                } catch (Exception e2) {
                    C3327C4.m17884d().m17887a(e2);
                    String str = "Exception while calling adapter.releaseMemory() from " + this.f38336h.m22143f() + " - " + e2.getMessage() + " - state = " + this.f38333e;
                    IronLog.INTERNAL.error(m24900a(str));
                    if (this.f38332d != null) {
                        this.f38332d.f28919j.m18477g(str);
                    }
                }
            }
            C3503M0 c3503m0 = this.f38332d;
            if (c3503m0 != null) {
                c3503m0.m18990f();
                this.f38332d = null;
            }
            C3607Rf c3607Rf = this.f38342n;
            if (c3607Rf != null) {
                c3607Rf.m21707d();
                this.f38342n = null;
            }
        }
    }

    /* renamed from: N */
    public void m24899N() {
        IronLog.INTERNAL.verbose(m24904d());
        C3503M0 c3503m0 = this.f38332d;
        if (c3503m0 != null) {
            c3503m0.f28918i.m19063a();
        }
    }

    /* renamed from: O */
    public boolean mo21182O() {
        return true;
    }

    /* renamed from: h */
    public String m24908h() {
        return this.f38329a.m24430c();
    }

    /* renamed from: i */
    public C3415H2 m24909i() {
        return this.f38343o;
    }

    /* renamed from: j */
    public String m24910j() {
        C3336Cd c3336Cd = this.f38335g;
        return c3336Cd == null ? "" : c3336Cd.m18020c();
    }

    /* renamed from: k */
    public String m24911k() {
        return mo21203c() + " " + hashCode();
    }

    /* renamed from: l */
    public int m24912l() {
        return this.f38336h.m22141d();
    }

    /* renamed from: m */
    public String m24913m() {
        return this.f38336h.m22145h().isMultipleInstances() ? this.f38336h.m22145h().getProviderTypeForReflection() : this.f38336h.m22143f();
    }

    /* renamed from: n */
    public String m24914n() {
        return this.f38336h.m22144g();
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        if (this.f38344p.mo19189c()) {
            this.f38344p.mo19188a(new g());
        } else {
            m24876H();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(AdapterErrorType adapterErrorType, int i, String str) {
        if (this.f38344p.mo19189c()) {
            this.f38344p.mo19188a(new e(adapterErrorType, i, str));
        } else {
            m24882a(adapterErrorType, i, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        if (this.f38344p.mo19189c()) {
            this.f38344p.mo19188a(new d());
        } else {
            m24877I();
        }
    }

    public void onAdOpened() {
        if (this.f38344p.mo19189c()) {
            this.f38344p.mo19188a(new f());
        } else {
            m24878J();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitFailed(int i, String str) {
        if (this.f38344p.mo19189c()) {
            this.f38344p.mo19188a(new c(i, str));
        } else {
            m24881a(i, str);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
    public void onInitSuccess() {
        if (this.f38344p.mo19189c()) {
            this.f38344p.mo19188a(new b());
        } else {
            m24879K();
        }
    }

    /* renamed from: p */
    public NetworkSettings m24915p() {
        return this.f38329a.m24434g();
    }

    /* renamed from: q */
    public Map<String, Object> m24916q() {
        HashMap hashMap = new HashMap();
        hashMap.putAll(C3315Ba.m17840a(this.f38337i));
        return hashMap;
    }

    /* renamed from: r */
    public Integer m24917r() {
        C5375v0 c5375v0 = this.f38329a;
        if (c5375v0 != null) {
            return Integer.valueOf(c5375v0.m24435h());
        }
        return null;
    }

    /* renamed from: t */
    public h m24918t() {
        return this.f38333e;
    }

    /* renamed from: u */
    public InterfaceC3534Nd m24919u() {
        return this.f38344p;
    }

    /* renamed from: v */
    public boolean mo21188v() {
        return false;
    }

    /* renamed from: w */
    public boolean m24920w() {
        return this.f38336h.m22147j();
    }

    /* renamed from: x */
    public boolean m24921x() {
        return this.f38333e == h.FAILED;
    }

    /* renamed from: y */
    public boolean m24922y() {
        return this.f38333e == h.LOADED;
    }

    /* renamed from: z */
    public boolean m24923z() {
        h hVar = this.f38333e;
        return hVar == h.INIT_IN_PROGRESS || hVar == h.LOADING;
    }

    /* JADX WARN: Type inference failed for: r2v16, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* JADX WARN: Type inference failed for: r2v17, types: [com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface] */
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        HashMap hashMap = new HashMap();
        try {
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f38331c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, baseAdAdapter != null ? baseAdAdapter.getNetworkAdapter().getAdapterVersion() : "");
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter2 = this.f38331c;
            hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, baseAdAdapter2 != null ? baseAdAdapter2.getNetworkAdapter().getNetworkSDKVersion() : "");
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(m24900a("could not get adapter version for event data" + m24911k()));
        }
        hashMap.put("spId", this.f38336h.m22146i());
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, this.f38336h.m22138a());
        hashMap.put("instanceType", Integer.valueOf(m24912l()));
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, Integer.valueOf(m24892o()));
        if (!TextUtils.isEmpty(this.f38338j)) {
            hashMap.put("dynamicDemandSource", this.f38338j);
        }
        hashMap.put("sessionDepth", m24917r());
        if (this.f38329a.m24432e() != null && this.f38329a.m24432e().length() > 0) {
            hashMap.put("genericParams", this.f38329a.m24432e());
        }
        if (!TextUtils.isEmpty(this.f38329a.m24430c())) {
            hashMap.put("auctionId", this.f38329a.m24430c());
        }
        if (m24886b(enumC3449J0)) {
            hashMap.put(IronSourceConstants.AUCTION_TRIALS, Integer.valueOf(this.f38329a.m24431d()));
            if (!TextUtils.isEmpty(this.f38329a.m24429b())) {
                hashMap.put(IronSourceConstants.AUCTION_FALLBACK, this.f38329a.m24429b());
            }
        }
        if (!TextUtils.isEmpty(this.f38329a.m24434g().getCustomNetwork())) {
            hashMap.put(IronSourceConstants.EVENTS_CUSTOM_NETWORK_FIELD, this.f38329a.m24434g().getCustomNetwork());
        }
        return hashMap;
    }

    /* renamed from: b */
    public void m24903b(String str) {
        this.f38338j = C5142d.m22568b().m22577c(str);
    }

    @Override // com.ironsource.InterfaceC4916b9.b
    /* renamed from: c */
    public String mo21203c() {
        return this.f38336h.m22143f();
    }

    /* renamed from: d */
    public String m24904d() {
        return m24900a((String) null);
    }

    /* renamed from: e */
    public Long m24905e() {
        return this.f38340l;
    }

    /* renamed from: f */
    public AdInfo m24906f() {
        return new AdInfo(this.f38343o.m18505a(m24910j()), this.f38343o.m18509d());
    }

    /* renamed from: g */
    public IronSource.EnumC5137a m24907g() {
        return this.f38329a.m24428a();
    }

    @Override // com.ironsource.InterfaceC4916b9.b
    /* renamed from: b */
    public int mo21202b() {
        return this.f38336h.m22142e();
    }

    /* renamed from: b */
    private boolean m24886b(EnumC3449J0 enumC3449J0) {
        return new ArrayList(Arrays.asList(EnumC3449J0.LOAD_AD, EnumC3449J0.LOAD_AD_SUCCESS, EnumC3449J0.LOAD_AD_FAILED, EnumC3449J0.LOAD_AD_FAILED_WITH_REASON, EnumC3449J0.LOAD_AD_NO_FILL, EnumC3449J0.RELOAD_AD, EnumC3449J0.RELOAD_AD_SUCCESS, EnumC3449J0.RELOAD_AD_FAILED_WITH_REASON, EnumC3449J0.RELOAD_AD_NO_FILL, EnumC3449J0.DESTROY_AD, EnumC3449J0.AD_PRESENT_SCREEN, EnumC3449J0.AD_DISMISS_SCREEN, EnumC3449J0.AD_LEFT_APPLICATION, EnumC3449J0.AD_OPENED, EnumC3449J0.AD_CLOSED, EnumC3449J0.SHOW_AD, EnumC3449J0.SHOW_AD_FAILED, EnumC3449J0.AD_CLICKED, EnumC3449J0.AD_REWARDED)).contains(enumC3449J0);
    }

    /* renamed from: a */
    public void m24901a(h hVar) {
        IronLog.INTERNAL.verbose(m24904d());
        this.f38333e = hVar;
    }

    /* renamed from: a */
    public void m24902a(boolean z) {
        this.f38334f.set(z);
    }

    /* renamed from: a */
    public Map<String, Object> mo21187a(Map<String, Object> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("userId", this.f38329a.m24436i());
        return map;
    }

    /* renamed from: a */
    public AdData mo21186a(String str, Map<String, Object> map) {
        return new AdData(str, m24916q(), mo21187a(map));
    }

    /* renamed from: a */
    public String m24900a(String str) {
        String str2 = this.f38329a.m24428a().name() + " - " + m24911k() + " - state = " + this.f38333e;
        return TextUtils.isEmpty(str) ? str2 : AbstractC8323vk.m35212w(str2, " - ", str);
    }

    @Override // com.ironsource.C3607Rf.a
    /* renamed from: a */
    public void mo19507a() {
        if (!this.f38344p.mo19189c()) {
            m24880L();
        } else {
            this.f38344p.mo19188a(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24881a(int i, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24900a("error = " + i + ", " + str));
        if (m24874D()) {
            C3607Rf c3607Rf = this.f38342n;
            if (c3607Rf != null) {
                c3607Rf.m19506e();
            }
            m24901a(h.FAILED);
            m24883a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, i, str, C5399w5.m24564a(this.f38341m));
            this.f38330b.mo20151a(new IronSourceError(i, str), this);
            return;
        }
        if (this.f38333e == h.FAILED) {
            return;
        }
        ironLog.error(m24900a("unexpected init failed for " + m24911k() + ", state - " + this.f38333e + ", error - " + i + ", " + str));
        if (this.f38332d != null) {
            this.f38332d.f28919j.m18483m("unexpected init failed, state - " + this.f38333e + ", error - " + i + ", " + str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m24882a(AdapterErrorType adapterErrorType, int i, String str) {
        long m24564a = C5399w5.m24564a(this.f38341m);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24900a("Load duration = " + m24564a + ", error = " + i + ", " + str));
        C3607Rf c3607Rf = this.f38342n;
        if (c3607Rf != null) {
            c3607Rf.m19506e();
        }
        synchronized (this.f38345q) {
            h hVar = this.f38333e;
            if (hVar == h.LOADING) {
                m24883a(adapterErrorType, i, str, m24564a);
                m24901a(h.FAILED);
                this.f38330b.mo20151a(new IronSourceError(i, str), this);
                return;
            }
            if (hVar == h.FAILED) {
                m24883a(adapterErrorType, i, str, m24564a);
                return;
            }
            if (hVar == h.LOADED && adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_AD_EXPIRED) {
                this.f38340l = Long.valueOf(System.currentTimeMillis());
                ironLog.error(m24900a("ad expired for " + this.f38336h.m22143f() + ", state = " + this.f38333e));
                C3503M0 c3503m0 = this.f38332d;
                if (c3503m0 != null) {
                    c3503m0.f28919j.m18458a("ad expired, state = " + this.f38333e);
                }
                return;
            }
            ironLog.error(m24900a("unexpected load failed for " + m24911k() + ", state - " + this.f38333e + ", error - " + i + ", " + str));
            h hVar2 = this.f38333e;
            StringBuilder sb = new StringBuilder("unexpected load failed, state - ");
            sb.append(hVar2);
            sb.append(", error - ");
            sb.append(i);
            sb.append(", ");
            sb.append(str);
            String sb2 = sb.toString();
            if (this.f38332d != null) {
                if (mo21188v()) {
                    this.f38332d.f28919j.m18488r(sb2);
                } else if (this.f38329a.m24428a() != IronSource.EnumC5137a.REWARDED_VIDEO || this.f38333e != h.SHOWING) {
                    this.f38332d.f28919j.m18485o(sb2);
                }
            }
        }
    }

    /* renamed from: a */
    private void m24883a(AdapterErrorType adapterErrorType, int i, String str, long j) {
        if (this.f38332d != null) {
            if (adapterErrorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
                if (mo21188v()) {
                    this.f38332d.f28915f.m19340a(j, i);
                    return;
                } else {
                    this.f38332d.f28915f.m19354b(j, i, false);
                    return;
                }
            }
            if (!TextUtils.isEmpty(str)) {
                if (mo21188v()) {
                    this.f38332d.f28915f.m19341a(j, i, str);
                    return;
                } else {
                    this.f38332d.f28915f.m19342a(j, i, str, false);
                    return;
                }
            }
            this.f38332d.f28915f.m19344a(j, i, false);
        }
    }
}
