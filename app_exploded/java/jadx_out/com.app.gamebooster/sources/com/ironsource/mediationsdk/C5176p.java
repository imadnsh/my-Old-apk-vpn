package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.AbstractC3308B3;
import com.ironsource.C3292A5;
import com.ironsource.C3300Ad;
import com.ironsource.C3301Ae;
import com.ironsource.C3327C4;
import com.ironsource.C3332C9;
import com.ironsource.C3336Cd;
import com.ironsource.C3375Eg;
import com.ironsource.C3387Fa;
import com.ironsource.C3393Fg;
import com.ironsource.C3408Gd;
import com.ironsource.C3524N3;
import com.ironsource.C3526N5;
import com.ironsource.C3550Ob;
import com.ironsource.C3661Uf;
import com.ironsource.C3709X9;
import com.ironsource.C3737Z1;
import com.ironsource.C3745Z9;
import com.ironsource.C3750Ze;
import com.ironsource.C4911b4;
import com.ironsource.C4928c2;
import com.ironsource.C4936ca;
import com.ironsource.C4949d4;
import com.ironsource.C4957dc;
import com.ironsource.C4970e6;
import com.ironsource.C4976ec;
import com.ironsource.C4978ee;
import com.ironsource.C4980eg;
import com.ironsource.C4994f8;
import com.ironsource.C5002fg;
import com.ironsource.C5031h7;
import com.ironsource.C5062j0;
import com.ironsource.C5076je;
import com.ironsource.C5085k4;
import com.ironsource.C5100l0;
import com.ironsource.C5103l3;
import com.ironsource.C5105l5;
import com.ironsource.C5112lc;
import com.ironsource.C5115lf;
import com.ironsource.C5198na;
import com.ironsource.C5203nf;
import com.ironsource.C5290s7;
import com.ironsource.C5293sa;
import com.ironsource.C5366ua;
import com.ironsource.C5368uc;
import com.ironsource.C5378v3;
import com.ironsource.C5406wc;
import com.ironsource.C5440y9;
import com.ironsource.C5445ye;
import com.ironsource.C5462zd;
import com.ironsource.EnumC3544O5;
import com.ironsource.EnumC3732Ye;
import com.ironsource.InterfaceC3294A7;
import com.ironsource.InterfaceC3528N7;
import com.ironsource.InterfaceC3744Z8;
import com.ironsource.InterfaceC3748Zc;
import com.ironsource.InterfaceC4934c8;
import com.ironsource.InterfaceC4950d5;
import com.ironsource.InterfaceC4969e5;
import com.ironsource.InterfaceC5037hd;
import com.ironsource.InterfaceC5132ma;
import com.ironsource.InterfaceC5196n8;
import com.ironsource.RunnableC3761a7;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.C5177q;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.adquality.C5139a;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.demandOnly.C5146c;
import com.ironsource.mediationsdk.demandOnly.C5149f;
import com.ironsource.mediationsdk.demandOnly.C5154k;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5151h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.metadata.C5173a;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC8432xM;

/* renamed from: com.ironsource.mediationsdk.p */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5176p implements InterfaceC5132ma, InterfaceC5037hd, InterfaceC4950d5, InterfaceC4950d5.b, InterfaceC4950d5.c, InterfaceC4950d5.a {

    /* renamed from: Z */
    private static boolean f36503Z;

    /* renamed from: A */
    private int f36504A;

    /* renamed from: B */
    private boolean f36505B;

    /* renamed from: C */
    private boolean f36506C;

    /* renamed from: D */
    private boolean f36507D;

    /* renamed from: E */
    private boolean f36508E;

    /* renamed from: F */
    private boolean f36509F;

    /* renamed from: G */
    private boolean f36510G;

    /* renamed from: H */
    private Boolean f36511H;

    /* renamed from: I */
    private InterfaceC3748Zc f36512I;

    /* renamed from: J */
    private boolean f36513J;

    /* renamed from: K */
    private boolean f36514K;

    /* renamed from: L */
    private boolean f36515L;

    /* renamed from: M */
    private final ConcurrentHashMap<String, InterfaceC5151h.d> f36516M;

    /* renamed from: N */
    private final ConcurrentHashMap<String, InterfaceC5151h.b> f36517N;

    /* renamed from: O */
    private final ConcurrentHashMap<String, InterfaceC5151h.d> f36518O;

    /* renamed from: P */
    private C5149f f36519P;

    /* renamed from: Q */
    private C5154k f36520Q;

    /* renamed from: R */
    private C5146c f36521R;

    /* renamed from: S */
    private C4970e6 f36522S;

    /* renamed from: T */
    private C5198na f36523T;

    /* renamed from: U */
    private C5031h7 f36524U;

    /* renamed from: V */
    private boolean f36525V;

    /* renamed from: W */
    private AdQualityBridge f36526W;

    /* renamed from: X */
    InterfaceC5196n8<ISDemandOnlyInterstitialListener> f36527X;

    /* renamed from: Y */
    InterfaceC5196n8<ISDemandOnlyRewardedVideoListener> f36528Y;

    /* renamed from: a */
    private final String f36529a;

    /* renamed from: b */
    private final String f36530b;

    /* renamed from: c */
    private final InterfaceC3528N7 f36531c;

    /* renamed from: d */
    private final InterfaceC3528N7.a f36532d;

    /* renamed from: e */
    private final InterfaceC4934c8 f36533e;

    /* renamed from: f */
    private final InterfaceC3294A7 f36534f;

    /* renamed from: g */
    private final InterfaceC3744Z8.a f36535g;

    /* renamed from: h */
    private IronSourceLoggerManager f36536h;

    /* renamed from: i */
    private C3550Ob f36537i;

    /* renamed from: j */
    private AtomicBoolean f36538j;

    /* renamed from: k */
    private final Object f36539k;

    /* renamed from: l */
    private C5115lf f36540l;

    /* renamed from: m */
    private String f36541m;

    /* renamed from: n */
    private String f36542n;

    /* renamed from: o */
    private String f36543o;

    /* renamed from: p */
    private Map<String, String> f36544p;

    /* renamed from: q */
    private String f36545q;

    /* renamed from: r */
    private AtomicBoolean f36546r;

    /* renamed from: s */
    private boolean f36547s;

    /* renamed from: t */
    private List<IronSource.EnumC5137a> f36548t;

    /* renamed from: u */
    private String f36549u;

    /* renamed from: v */
    private Set<IronSource.EnumC5137a> f36550v;

    /* renamed from: w */
    private Set<IronSource.EnumC5137a> f36551w;

    /* renamed from: x */
    private boolean f36552x;

    /* renamed from: y */
    private C5366ua f36553y;

    /* renamed from: z */
    private final String f36554z;

    /* renamed from: com.ironsource.mediationsdk.p$a */
    public class a extends AbstractRunnableC4983a {

        /* renamed from: b */
        final /* synthetic */ Context f36555b;

        /* renamed from: com.ironsource.mediationsdk.p$a$a, reason: collision with other inner class name */
        public class C8635a extends AbstractRunnableC4983a {

            /* renamed from: b */
            final /* synthetic */ Boolean f36557b;

            public C8635a(Boolean bool) {
                this.f36557b = bool;
            }

            @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
            /* renamed from: a */
            public void mo20287a() {
                C5002fg c5002fg = new C5002fg();
                a aVar = a.this;
                Context context = aVar.f36555b;
                String m22928h = C5176p.this.m22928h();
                JSONObject m22340j = C5176p.this.f36540l.m22340j();
                LevelPlay.m27288a();
                c5002fg.m21752a(context, m22928h, m22340j, "9.8.0", C5176p.this.f36540l.m22334c().m21367g().m23589b(), this.f36557b, C5176p.this.f36513J);
                C5176p.this.f36525V = true;
                C4980eg.f34986a.m21654c();
            }
        }

        public a(Context context) {
            this.f36555b = context;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new C8635a(C5141c.m22536c().m22554b()));
        }
    }

    /* renamed from: com.ironsource.mediationsdk.p$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f36559a;

        /* renamed from: b */
        static final /* synthetic */ int[] f36560b;

        static {
            int[] iArr = new int[C5177q.d.values().length];
            f36560b = iArr;
            try {
                iArr[C5177q.d.NOT_INIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f36560b[C5177q.d.INIT_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f36560b[C5177q.d.INIT_IN_PROGRESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f36560b[C5177q.d.INITIATED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[IronSource.EnumC5137a.values().length];
            f36559a = iArr2;
            try {
                iArr2[IronSource.EnumC5137a.REWARDED_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f36559a[IronSource.EnumC5137a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f36559a[IronSource.EnumC5137a.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f36559a[IronSource.EnumC5137a.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* renamed from: com.ironsource.mediationsdk.p$c */
    public interface c {
        /* renamed from: a */
        void mo22937a(String str);
    }

    /* renamed from: com.ironsource.mediationsdk.p$d */
    public static class d {

        /* renamed from: a */
        static volatile C5176p f36561a = new C5176p(0);

        private d() {
        }
    }

    public /* synthetic */ C5176p(int i) {
        this();
    }

    /* renamed from: A */
    private boolean m22840A() {
        return m22901z() && m22841B();
    }

    /* renamed from: B */
    private boolean m22841B() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22341k() == null || this.f36540l.m22341k().m21245c() == null || this.f36540l.m22341k().m21245c().isEmpty()) ? false : true;
    }

    /* renamed from: C */
    private boolean m22842C() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22334c() == null || this.f36540l.m22334c().m21366f() == null) ? false : true;
    }

    /* renamed from: D */
    private boolean m22843D() {
        return m22842C() && m22844E();
    }

    /* renamed from: E */
    private boolean m22844E() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22341k() == null || this.f36540l.m22341k().m21247d() == null || this.f36540l.m22341k().m21247d().size() <= 0) ? false : true;
    }

    /* renamed from: I */
    private void m22845I() {
        ConcurrentHashMap<String, List<String>> m18357c = C3387Fa.m18352b().m18357c();
        if (m18357c.containsKey(C5173a.f36466c)) {
            if (TextUtils.isEmpty(m18357c.get(C5173a.f36466c).get(0))) {
                return;
            }
            C5105l5.f35448a.m22243b(!MetaDataUtils.getMetaDataBooleanValue(r0));
        }
    }

    /* renamed from: J */
    private void m22846J() {
        if (this.f36507D) {
            m22847K();
        }
    }

    /* renamed from: K */
    private void m22847K() {
        this.f36536h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f36540l.m22341k().m21241a().size(); i++) {
            String str = this.f36540l.m22341k().m21241a().get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f36540l.m22342l().m21543b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject m23031a = IronSourceUtils.m23031a(false, false, 1);
            m22868a(m23031a, new Object[][]{new Object[]{"errorCode", 1010}});
            m22859a(EnumC3544O5.f29489x6, m23031a);
            m22865a(IronSource.EnumC5137a.BANNER, false);
            return;
        }
        synchronized (this.f36517N) {
            try {
                C5103l3 m21363c = this.f36540l.m22334c().m21363c();
                InterfaceC4969e5.a aVar = new InterfaceC4969e5.a("Mediation");
                if (m21363c.m22236k()) {
                    aVar.m21571a("isOneFlow", 1);
                }
                this.f36521R = new C5146c(arrayList, m21363c, m22928h(), m22930i(), new InterfaceC4969e5.b(C3745Z9.m20353i(), aVar));
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC5151h.b bVar : this.f36517N.values()) {
            this.f36521R.mo22602a(bVar.m22648g(), bVar.mo22645e());
        }
        this.f36517N.clear();
    }

    /* renamed from: L */
    private void m22848L() {
        this.f36536h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f36540l.m22341k().m21243b().size(); i++) {
            String str = this.f36540l.m22341k().m21243b().get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f36540l.m22342l().m21543b(str));
            }
        }
        if (arrayList.isEmpty()) {
            JSONObject m23031a = IronSourceUtils.m23031a(false, false, 1);
            m22868a(m23031a, new Object[][]{new Object[]{"errorCode", 1010}});
            m22859a(EnumC3544O5.f29129G5, m23031a);
            m22865a(IronSource.EnumC5137a.INTERSTITIAL, false);
            return;
        }
        synchronized (this.f36516M) {
            this.f36519P = m22853a((List<NetworkSettings>) arrayList);
        }
        Iterator<InterfaceC5151h.d> it = this.f36516M.values().iterator();
        while (it.hasNext()) {
            this.f36519P.mo22625a(it.next());
        }
        this.f36516M.clear();
    }

    /* renamed from: M */
    private void m22849M() {
        this.f36536h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.f36540l.m22341k().m21247d().size(); i++) {
            String str = this.f36540l.m22341k().m21247d().get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.f36540l.m22342l().m21543b(str));
            }
        }
        if (arrayList.isEmpty()) {
            m22865a(IronSource.EnumC5137a.REWARDED_VIDEO, false);
            return;
        }
        synchronized (this.f36518O) {
            this.f36520Q = m22876b(arrayList);
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            m22865a(IronSource.EnumC5137a.REWARDED_VIDEO, false);
            return;
        }
        Iterator<InterfaceC5151h.d> it = this.f36518O.values().iterator();
        while (it.hasNext()) {
            this.f36520Q.mo22658a(it.next());
        }
        this.f36518O.clear();
    }

    /* renamed from: N */
    private void m22850N() {
        if (this.f36506C) {
            m22848L();
        }
    }

    /* renamed from: O */
    private void m22851O() {
        if (this.f36505B) {
            m22849M();
        }
    }

    /* renamed from: d */
    private void m22884d(Context context) {
        AtomicBoolean atomicBoolean = this.f36538j;
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(false, true)) {
            return;
        }
        C3661Uf.m19861a().m19862a(new RunnableC3761a7(context));
        C4957dc.m21521o0().mo20263q().m17759a(context, this.f36553y);
        C3745Z9.m20353i().m17759a(context, this.f36553y);
        C3301Ae.m17652i().m17759a(context, this.f36553y);
        C5462zd.f38386P.m17759a(context, this.f36553y);
    }

    /* renamed from: g */
    public static C5176p m22887g() {
        return d.f36561a;
    }

    /* renamed from: k */
    private synchronized InterfaceC3748Zc m22888k() {
        return this.f36512I;
    }

    /* renamed from: o */
    private void m22891o() {
        this.f36536h = IronSourceLoggerManager.getLogger();
        this.f36537i = new C3550Ob();
    }

    /* renamed from: p */
    private boolean m22892p() {
        try {
            IronLog.INTERNAL.verbose("AdQuality SDK exist: ".concat(IronSourceAdQuality.class.getName()));
            return true;
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    /* renamed from: q */
    private boolean m22893q() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22334c() == null || this.f36540l.m22334c().m21362b() == null || this.f36540l.m22334c().m21362b().m19524b() == null) ? false : true;
    }

    /* renamed from: r */
    private boolean m22894r() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22334c() == null || this.f36540l.m22334c().m21363c() == null) ? false : true;
    }

    /* renamed from: s */
    private boolean m22895s() {
        return m22894r() && m22896t();
    }

    /* renamed from: t */
    private boolean m22896t() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22341k() == null || this.f36540l.m22341k().m21241a() == null || this.f36540l.m22341k().m21241a().size() <= 0) ? false : true;
    }

    /* renamed from: v */
    private synchronized boolean m22897v() {
        return this.f36547s;
    }

    /* renamed from: w */
    private boolean m22898w() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22334c() == null || this.f36540l.m22334c().m21364d() == null) ? false : true;
    }

    /* renamed from: x */
    private boolean m22899x() {
        return m22898w() && m22900y();
    }

    /* renamed from: y */
    private boolean m22900y() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22341k() == null || this.f36540l.m22341k().m21243b() == null || this.f36540l.m22341k().m21243b().size() <= 0) ? false : true;
    }

    /* renamed from: z */
    private boolean m22901z() {
        C5115lf c5115lf = this.f36540l;
        return (c5115lf == null || c5115lf.m22334c() == null || this.f36540l.m22334c().m21365e() == null) ? false : true;
    }

    /* renamed from: F */
    public boolean m22902F() {
        return m22897v();
    }

    /* renamed from: G */
    public void m22903G() {
        this.f36525V = false;
    }

    /* renamed from: H */
    public void m22904H() {
        if (f36503Z) {
            return;
        }
        f36503Z = true;
        JSONObject m23043b = IronSourceUtils.m23043b(false);
        try {
            m23043b.put("status", "false");
            m23043b.put("errorCode", 1);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29163L, m23043b));
    }

    @Override // com.ironsource.InterfaceC4950d5.a
    /* renamed from: e */
    public void mo21402e(String str) {
        this.f36536h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            C5146c c5146c = this.f36521R;
            if (c5146c != null) {
                c5146c.mo22604a(str);
            }
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            this.f36536h.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", th);
        }
    }

    @Override // com.ironsource.InterfaceC5132ma
    /* renamed from: f */
    public void mo22418f(String str) {
        try {
            String str2 = this.f36529a + ":setMediationType(mediationType:" + str + ")";
            IronSourceLoggerManager ironSourceLoggerManager = this.f36536h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            ironSourceLoggerManager.log(ironSourceTag, str2, 1);
            if (!m22873a(str, 1, 64) || !m22889k(str)) {
                this.f36536h.log(ironSourceTag, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
            } else {
                this.f36545q = str;
                this.f36523T.m23142f(str);
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            this.f36536h.logException(IronSourceLogger.IronSourceTag.API, AbstractC8432xM.m35722h(new StringBuilder(), this.f36529a, ":setMediationType(mediationType:", str, ")"), e);
        }
    }

    @Override // com.ironsource.InterfaceC4950d5.c
    /* renamed from: h */
    public synchronized boolean mo21412h(String str) {
        boolean z;
        C5154k c5154k = this.f36520Q;
        if (c5154k != null) {
            z = c5154k.mo22659a(str);
        }
        return z;
    }

    /* renamed from: i */
    public String m22930i() {
        return this.f36542n;
    }

    /* renamed from: j */
    public String m22931j() {
        return this.f36545q;
    }

    /* renamed from: l */
    public Map<String, String> m22933l() {
        return this.f36544p;
    }

    /* renamed from: m */
    public C5366ua m22934m() {
        return this.f36553y;
    }

    /* renamed from: n */
    public String m22935n() {
        return this.f36549u;
    }

    /* renamed from: u */
    public boolean m22936u() {
        return this.f36505B || this.f36506C || this.f36507D;
    }

    private C5176p() {
        this(C4957dc.m21521o0().mo20255a(), C4957dc.m21509f0().mo20164c(), C4957dc.m21521o0().mo20269x(), C4957dc.m21521o0().mo20260k(), C4957dc.m21509f0().mo20160H());
    }

    /* renamed from: b */
    private void m22879b(IronSource.EnumC5137a enumC5137a) {
        int i = b.f36559a[enumC5137a.ordinal()];
        if (i == 1) {
            m22851O();
        } else if (i == 2) {
            m22850N();
        } else {
            if (i != 3) {
                return;
            }
            m22846J();
        }
    }

    /* renamed from: c */
    private synchronized void m22882c(boolean z) {
        this.f36547s = z;
    }

    /* renamed from: k */
    private boolean m22889k(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    /* renamed from: l */
    private C4911b4 m22890l(String str) {
        C4911b4 c4911b4 = new C4911b4();
        if (str == null) {
            c4911b4.m21190a(new IronSourceError(IronSourceError.ERROR_CODE_INVALID_KEY_VALUE, "Init Fail - appKey is missing"));
            return c4911b4;
        }
        if (!m22873a(str, 5, 10)) {
            c4911b4.m21190a(ErrorBuilder.buildInvalidCredentialsError("appKey", str, "length should be between 5-10 characters"));
            return c4911b4;
        }
        if (!m22889k(str)) {
            c4911b4.m21190a(ErrorBuilder.buildInvalidCredentialsError("appKey", str, "should contain only english characters and numbers"));
        }
        return c4911b4;
    }

    /* renamed from: a */
    public void m22909a(long j, C5115lf.a aVar) {
        JSONObject m23043b = IronSourceUtils.m23043b(m22936u());
        try {
            m23043b.put("duration", j);
            m23043b.put("sessionDepth", this.f36504A);
            m23043b.put(IronSourceConstants.EVENTS_EXT1, aVar.m22346b());
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29203Q, m23043b));
    }

    @Override // com.ironsource.InterfaceC5037hd
    /* renamed from: g */
    public void mo21576g(String str) {
        try {
            this.f36536h.log(IronSourceLogger.IronSourceTag.API, "onInitFailed(reason:" + str + ")", 1);
            IronSourceUtils.m23073i("Mediation init failed");
            if (this.f36537i != null) {
                Iterator<IronSource.EnumC5137a> it = this.f36550v.iterator();
                while (it.hasNext()) {
                    m22865a(it.next(), true);
                }
            }
            InterfaceC3748Zc m22888k = m22888k();
            if (m22888k != null) {
                m22888k.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_FAILED, "Legacy init failed"));
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
    }

    /* renamed from: h */
    public String m22928h() {
        return this.f36541m;
    }

    /* renamed from: i */
    public C5406wc m22929i(String str) {
        C5112lc m21365e = this.f36540l.m22334c().m21365e();
        if (m21365e == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return m21365e.m22287e();
        }
        C5406wc m22272a = m21365e.m22272a(str);
        return m22272a != null ? m22272a : m21365e.m22287e();
    }

    /* renamed from: j */
    public void m22932j(String str) {
        IronLog.API.verbose("userId = " + str);
        this.f36542n = str;
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29372k, IronSourceUtils.m23030a(false)));
        AdQualityBridge adQualityBridge = this.f36526W;
        if (adQualityBridge != null) {
            adQualityBridge.changeUserId(str);
        }
    }

    /* renamed from: c */
    public C5368uc m22924c() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> m22856a = m22856a(this.f36540l.m22341k().m21245c());
        if (m22856a.size() > 0) {
            return new C5368uc(m22856a, this.f36540l.m22334c().m21365e(), IronSourceUtils.m23066f(), C3387Fa.m18352b(), this.f36553y);
        }
        JSONObject m23031a = IronSourceUtils.m23031a(false, true, 1);
        m22868a(m23031a, new Object[][]{new Object[]{"errorCode", 1010}});
        m22859a(EnumC3544O5.f29234T6, m23031a);
        return null;
    }

    /* renamed from: b */
    private C5154k m22876b(List<NetworkSettings> list) {
        C5445ye m21366f = this.f36540l.m22334c().m21366f();
        InterfaceC4969e5.a aVar = new InterfaceC4969e5.a("Mediation");
        if (m21366f.m24848d()) {
            aVar.m21571a("isOneFlow", 1);
        }
        return new C5154k(list, m21366f, C5141c.m22536c(), this.f36528Y, m22928h(), m22930i(), new InterfaceC4969e5.b(C3301Ae.m17652i(), aVar));
    }

    /* renamed from: e */
    private InterfaceC4969e5 m22886e() {
        return new InterfaceC4969e5.b(C4957dc.m21521o0().mo20263q(), new InterfaceC4969e5.a("IronSource"));
    }

    @Override // com.ironsource.InterfaceC4950d5.b
    /* renamed from: d */
    public synchronized boolean mo21407d(String str) {
        boolean z;
        C5149f c5149f = this.f36519P;
        if (c5149f != null) {
            z = c5149f.mo22627b(str);
        }
        return z;
    }

    public C5176p(InterfaceC3528N7 interfaceC3528N7, InterfaceC3528N7.a aVar, InterfaceC4934c8 interfaceC4934c8, InterfaceC3294A7 interfaceC3294A7, InterfaceC3744Z8.a aVar2) {
        this.f36529a = getClass().getName();
        this.f36530b = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:\u200b9.8.0";
        this.f36539k = new Object();
        this.f36540l = null;
        this.f36541m = null;
        this.f36542n = "";
        this.f36543o = null;
        this.f36544p = null;
        this.f36545q = null;
        this.f36547s = false;
        this.f36552x = true;
        this.f36554z = "sessionDepth";
        this.f36525V = false;
        this.f36531c = interfaceC3528N7;
        this.f36532d = aVar;
        this.f36533e = interfaceC4934c8;
        this.f36534f = interfaceC3294A7;
        this.f36535g = aVar2;
        m22891o();
        this.f36538j = new AtomicBoolean();
        this.f36550v = new HashSet();
        this.f36551w = new HashSet();
        this.f36506C = false;
        this.f36505B = false;
        this.f36507D = false;
        this.f36546r = new AtomicBoolean(true);
        this.f36504A = 0;
        this.f36508E = false;
        this.f36509F = false;
        this.f36510G = false;
        this.f36549u = IronSourceUtils.m23056d();
        this.f36511H = Boolean.FALSE;
        this.f36515L = false;
        this.f36512I = null;
        this.f36513J = true;
        this.f36516M = new ConcurrentHashMap<>();
        this.f36518O = new ConcurrentHashMap<>();
        this.f36517N = new ConcurrentHashMap<>();
        this.f36519P = null;
        this.f36520Q = null;
        this.f36521R = null;
        this.f36522S = new C4970e6();
        C5198na c5198na = new C5198na();
        this.f36523T = c5198na;
        this.f36524U = new C5031h7(c5198na);
        this.f36526W = null;
        this.f36527X = new InterfaceC5196n8.a();
        this.f36528Y = new InterfaceC5196n8.b();
    }

    /* renamed from: d */
    public C5115lf m22926d() {
        return this.f36540l;
    }

    /* renamed from: d */
    private boolean m22885d(C5115lf c5115lf) {
        C5139a m21361a = c5115lf.m22334c().m21361a();
        return this.f36526W == null && m21361a != null && m21361a.m22469c() && AdQualityBridge.adQualityAvailable();
    }

    /* renamed from: a */
    public synchronized IronSourceError m22907a(Context context, String str, boolean z, InterfaceC3748Zc interfaceC3748Zc, IronSource.EnumC5137a... enumC5137aArr) {
        Throwable th;
        boolean z2;
        C5176p c5176p;
        boolean z3;
        try {
            try {
                IronLog.INTERNAL.verbose("GitHash: e91a995");
                try {
                    if (!C5293sa.m23705a((Object) context, "Init Failed - provided context is null")) {
                        mo21576g("Provided context is null");
                        return new IronSourceError(2000, "Provided context is null");
                    }
                    this.f36535g.mo20352a(context);
                    boolean z4 = context instanceof Activity;
                    if (z4) {
                        m22857a((Activity) context);
                    }
                    AtomicBoolean atomicBoolean = this.f36546r;
                    if (atomicBoolean != null && atomicBoolean.compareAndSet(true, false)) {
                        C3750Ze.f30345a.m20360a(interfaceC3748Zc == null);
                        if ((enumC5137aArr == null || enumC5137aArr.length == 0) && interfaceC3748Zc == null) {
                            for (IronSource.EnumC5137a enumC5137a : IronSource.EnumC5137a.values()) {
                                this.f36550v.add(enumC5137a);
                            }
                            this.f36508E = true;
                            this.f36509F = true;
                            this.f36510G = true;
                        } else {
                            for (IronSource.EnumC5137a enumC5137a2 : enumC5137aArr) {
                                this.f36550v.add(enumC5137a2);
                                this.f36551w.add(enumC5137a2);
                                if (enumC5137a2.equals(IronSource.EnumC5137a.INTERSTITIAL)) {
                                    this.f36509F = true;
                                }
                                if (enumC5137a2.equals(IronSource.EnumC5137a.BANNER)) {
                                    this.f36510G = true;
                                }
                                if (enumC5137a2.equals(IronSource.EnumC5137a.REWARDED_VIDEO)) {
                                    this.f36508E = true;
                                }
                            }
                        }
                        IronLog.API.info("init(appKey:" + str + ")");
                        C4911b4 m22890l = m22890l(str);
                        if (m22890l.m21191b()) {
                            this.f36541m = str;
                        }
                        C5115lf m22906a = m22906a(context, this.f36541m);
                        if (m22906a != null) {
                            IronLog.INTERNAL.verbose("init cache exists");
                            m22861a(m22906a.m22334c().m21362b().m19528f());
                        } else {
                            IronLog.INTERNAL.verbose("init cache does not exist");
                        }
                        ContextProvider.getInstance().updateAppContext(context.getApplicationContext());
                        this.f36532d.mo19175a(context.getApplicationContext(), TimeUnit.HOURS.toMillis(C5105l5.f35448a.m22247d()));
                        C5198na c5198na = this.f36523T;
                        LevelPlay.m27288a();
                        c5198na.m23143g("9.8.0");
                        this.f36523T.m23127a(C4994f8.m21715a());
                        this.f36523T.m23124a(C5100l0.m22221a());
                        m22845I();
                        m22884d(context);
                        if (this.f36541m == null) {
                            C5177q.m22942c().m22972e();
                            if (this.f36550v.contains(IronSource.EnumC5137a.REWARDED_VIDEO)) {
                                C4978ee.m21604a().m21638a(false, (AdInfo) null);
                            }
                            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, m22890l.m21189a().toString(), 1);
                            return new IronSourceError(2010, "App key is null");
                        }
                        this.f36523T.m23125a(context);
                        this.f36523T.m23139c(this.f36541m);
                        this.f36523T.m23144h(this.f36549u);
                        if (this.f36552x) {
                            JSONObject m23043b = IronSourceUtils.m23043b(z);
                            if (enumC5137aArr != null) {
                                for (IronSource.EnumC5137a enumC5137a3 : enumC5137aArr) {
                                    try {
                                        m23043b.put(enumC5137a3.toString(), true);
                                    } catch (Exception e) {
                                        C3327C4.m17884d().m17887a(e);
                                    }
                                }
                            }
                            int i = this.f36504A + 1;
                            this.f36504A = i;
                            if (interfaceC3748Zc != null) {
                                z2 = true;
                                z3 = z;
                                c5176p = this;
                            } else {
                                z2 = false;
                                c5176p = this;
                                z3 = z;
                            }
                            try {
                                c5176p.m22869a(z4, z3, i, m23043b, z2);
                                c5176p.f36552x = false;
                            } catch (Throwable th2) {
                                th = th2;
                                th = th;
                                throw th;
                            }
                        }
                        return null;
                    }
                    if (enumC5137aArr != null) {
                        m22870a(z4, z, interfaceC3748Zc != null, enumC5137aArr);
                    } else {
                        this.f36536h.log(IronSourceLogger.IronSourceTag.API, "Multiple calls to init without ad units are not allowed", 3);
                    }
                    EnumC3732Ye m20361b = C3750Ze.f30345a.m20361b();
                    if (m22897v()) {
                        m22862a(this.f36540l);
                        return new IronSourceError(IronSourceError.ERROR_INIT_ALREADY_FINISHED, "Already finished init");
                    }
                    if (m20361b == EnumC3732Ye.f30281c) {
                        return new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_FAILED, "Legacy init failed");
                    }
                    if (m20361b != EnumC3732Ye.f30279a) {
                        if (interfaceC3748Zc != null) {
                            m22860a(interfaceC3748Zc);
                        }
                        return new IronSourceError(IronSourceError.ERROR_OLD_API_INIT_IN_PROGRESS, "Old Api init in progress");
                    }
                    return new IronSourceError(IronSourceError.ERROR_NEW_INIT_API_ALREADY_CALLED, "Already called new init");
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // com.ironsource.InterfaceC4950d5.b
    /* renamed from: c */
    public void mo21406c(String str) {
        this.f36536h.log(IronSourceLogger.IronSourceTag.API, "showDemandOnlyInterstitial() instanceId=" + str, 1);
        ISDemandOnlyInterstitialListener mo23118a = this.f36527X.mo23118a(str);
        try {
            if (!this.f36506C) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use showInterstitial instead");
                mo23118a.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was initialized in mediation mode. Use showInterstitial instead"));
                return;
            }
            C5149f c5149f = this.f36519P;
            if (c5149f == null) {
                IronLog.API.error("Interstitial was not initiated");
                mo23118a.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was not initiated"));
            } else {
                c5149f.mo22626a(str);
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.API.error(e.getMessage());
            if (mo23118a != null) {
                mo23118a.onInterstitialAdShowFailed(str, ErrorBuilder.buildInitFailedError("showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"));
            }
        }
    }

    @Override // com.ironsource.InterfaceC5132ma
    /* renamed from: b */
    public boolean mo22417b(String str) {
        try {
            C4911b4 c4911b4 = new C4911b4();
            m22867a(str, c4911b4);
            if (c4911b4.m21191b()) {
                this.f36543o = str;
                C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29372k, IronSourceUtils.m23030a(true)));
                return true;
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, c4911b4.m21189a().toString(), 2);
            return false;
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            this.f36536h.logException(IronSourceLogger.IronSourceTag.API, AbstractC8432xM.m35722h(new StringBuilder(), this.f36529a, ":setDynamicUserId(dynamicUserId:", str, ")"), e);
            return false;
        }
    }

    /* renamed from: f */
    public String m22927f() {
        return this.f36543o;
    }

    /* renamed from: c */
    public void m22925c(Context context) {
        C4980eg c4980eg = C4980eg.f34986a;
        c4980eg.m21653b();
        if (!m22897v()) {
            c4980eg.m21651a(IronSourceConstants.errorCode_TEST_SUITE_SDK_NOT_INITIALIZED);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
        } else if (!m22883c(this.f36540l)) {
            c4980eg.m21651a(IronSourceConstants.errorCode_TEST_SUITE_DISABLED);
            IronLog.API.error(IronSourceConstants.errorMessage_TEST_SUITE_DISABLED);
        } else if (!IronSourceUtils.m23069f(context)) {
            c4980eg.m21651a(IronSourceConstants.errorCode_TEST_SUITE_NO_NETWORK_CONNECTIVITY);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
        } else {
            IronSourceThreadManager.INSTANCE.postMediationBackgroundTask(new a(context));
        }
    }

    @Override // com.ironsource.InterfaceC4950d5.c
    /* renamed from: b */
    public synchronized void mo21411b(Activity activity, String str) {
        m22910a(new InterfaceC5151h.c().m22656b(str).m22651a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m22652a(IronSource.EnumC5137a.REWARDED_VIDEO).m22657b(), this.f36528Y.mo23118a(str));
    }

    /* renamed from: c */
    private boolean m22883c(C5115lf c5115lf) {
        return c5115lf != null && c5115lf.m22343p();
    }

    @Override // com.ironsource.InterfaceC4950d5.b
    /* renamed from: b */
    public synchronized void mo21405b(Activity activity, String str, String str2) {
        m22866a(new InterfaceC5151h.c().m22656b(str).m22651a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m22652a(IronSource.EnumC5137a.INTERSTITIAL).m22655a(true).m22654a(str2).m22657b(), this.f36527X.mo23118a(str));
    }

    /* renamed from: b */
    public C5175o m22918b(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f36536h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBanner()", 1);
        if (activity == null) {
            this.f36536h.log(ironSourceTag, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new C5175o(activity, iSBannerSize);
    }

    /* renamed from: b */
    private boolean m22880b(InterfaceC5151h.b bVar) {
        synchronized (this.f36517N) {
            try {
                if (this.f36521R != null) {
                    return false;
                }
                this.f36517N.put(bVar.mo22645e(), bVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public String m22919b() {
        C5177q m22942c = C5177q.m22942c();
        int i = b.f36560b[m22942c.m22966a().ordinal()];
        if (i != 1) {
            return i != 2 ? i != 3 ? (i == 4 && !m22840A()) ? "No Native Ad configurations found" : "" : m22942c.m22971d() ? "init() had failed" : "init() not finished yet" : "init() had failed";
        }
        return "init() must be called first";
    }

    /* renamed from: b */
    public C5115lf m22917b(Context context, String str, c cVar) {
        synchronized (this.f36539k) {
            try {
                C5115lf c5115lf = this.f36540l;
                if (c5115lf != null) {
                    return new C5115lf(c5115lf);
                }
                C5115lf m22852a = m22852a(context, str, cVar);
                if (m22852a == null || !m22852a.m22344q()) {
                    IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                    IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                    logger.log(ironSourceTag, "Null or invalid response. Trying to get cached response", 0);
                    m22852a = m22906a(context, m22928h());
                    if (m22852a != null) {
                        IronSourceError buildUsingCachedConfigurationError = ErrorBuilder.buildUsingCachedConfigurationError(m22928h(), str);
                        this.f36536h.log(ironSourceTag, buildUsingCachedConfigurationError.toString() + ": " + m22852a.toString(), 1);
                        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29179N, IronSourceUtils.m23043b(false)));
                    }
                }
                if (m22852a != null) {
                    this.f36540l = m22852a;
                    IronSourceUtils.m23064e(context, m22852a.toString());
                    m22920b(this.f36540l, context);
                    C3745Z9.m20353i().m17780c(true);
                    C3301Ae.m17652i().m17780c(true);
                    C5462zd.f38386P.m17780c(true);
                    C4957dc.m21521o0().mo20263q().m17780c(true);
                }
                return m22852a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private void m22861a(C4928c2 c4928c2) {
        C5105l5 c5105l5 = C5105l5.f35448a;
        c5105l5.m22245c(c4928c2.m21276h());
        c5105l5.m22241a(c4928c2.m21275g());
        c5105l5.m22240a(c4928c2.m21279k());
        this.f36534f.mo17598a(c4928c2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x004a A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0046, B:10:0x004a, B:12:0x0054, B:14:0x0058, B:15:0x005c, B:17:0x0064, B:18:0x0067, B:20:0x006f, B:22:0x0073, B:23:0x0077, B:25:0x007f, B:26:0x0082, B:28:0x008a, B:30:0x008e, B:33:0x0092, B:35:0x009a, B:32:0x009d, B:41:0x00a2, B:43:0x00a6, B:44:0x00ac, B:50:0x0012, B:52:0x0016, B:53:0x0023, B:55:0x0027, B:56:0x0034, B:58:0x0038, B:59:0x003e, B:60:0x002d, B:61:0x001c), top: B:2:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a2 A[Catch: all -> 0x000d, TryCatch #0 {all -> 0x000d, blocks: (B:3:0x0001, B:5:0x0009, B:8:0x0046, B:10:0x004a, B:12:0x0054, B:14:0x0058, B:15:0x005c, B:17:0x0064, B:18:0x0067, B:20:0x006f, B:22:0x0073, B:23:0x0077, B:25:0x007f, B:26:0x0082, B:28:0x008a, B:30:0x008e, B:33:0x0092, B:35:0x009a, B:32:0x009d, B:41:0x00a2, B:43:0x00a6, B:44:0x00ac, B:50:0x0012, B:52:0x0016, B:53:0x0023, B:55:0x0027, B:56:0x0034, B:58:0x0038, B:59:0x003e, B:60:0x002d, B:61:0x001c), top: B:2:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.List<com.ironsource.mediationsdk.IronSource.EnumC5137a> m22908a(android.content.Context r5, java.lang.String r6, boolean r7, com.ironsource.mediationsdk.IronSource.EnumC5137a... r8) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Ld
            r6.<init>()     // Catch: java.lang.Throwable -> Ld
            r0 = 1
            if (r8 == 0) goto L10
            int r1 = r8.length     // Catch: java.lang.Throwable -> Ld
            if (r1 != 0) goto L46
            goto L10
        Ld:
            r5 = move-exception
            goto Lb9
        L10:
            if (r7 == 0) goto L46
            boolean r7 = r4.f36508E     // Catch: java.lang.Throwable -> Ld
            if (r7 == 0) goto L1c
            com.ironsource.mediationsdk.IronSource$a r7 = com.ironsource.mediationsdk.IronSource.EnumC5137a.REWARDED_VIDEO     // Catch: java.lang.Throwable -> Ld
            r4.m22864a(r7)     // Catch: java.lang.Throwable -> Ld
            goto L23
        L1c:
            r4.f36505B = r0     // Catch: java.lang.Throwable -> Ld
            com.ironsource.mediationsdk.IronSource$a r7 = com.ironsource.mediationsdk.IronSource.EnumC5137a.REWARDED_VIDEO     // Catch: java.lang.Throwable -> Ld
            r6.add(r7)     // Catch: java.lang.Throwable -> Ld
        L23:
            boolean r7 = r4.f36509F     // Catch: java.lang.Throwable -> Ld
            if (r7 == 0) goto L2d
            com.ironsource.mediationsdk.IronSource$a r7 = com.ironsource.mediationsdk.IronSource.EnumC5137a.INTERSTITIAL     // Catch: java.lang.Throwable -> Ld
            r4.m22864a(r7)     // Catch: java.lang.Throwable -> Ld
            goto L34
        L2d:
            r4.f36506C = r0     // Catch: java.lang.Throwable -> Ld
            com.ironsource.mediationsdk.IronSource$a r7 = com.ironsource.mediationsdk.IronSource.EnumC5137a.INTERSTITIAL     // Catch: java.lang.Throwable -> Ld
            r6.add(r7)     // Catch: java.lang.Throwable -> Ld
        L34:
            boolean r7 = r4.f36510G     // Catch: java.lang.Throwable -> Ld
            if (r7 == 0) goto L3e
            com.ironsource.mediationsdk.IronSource$a r7 = com.ironsource.mediationsdk.IronSource.EnumC5137a.BANNER     // Catch: java.lang.Throwable -> Ld
            r4.m22864a(r7)     // Catch: java.lang.Throwable -> Ld
            goto La0
        L3e:
            r4.f36507D = r0     // Catch: java.lang.Throwable -> Ld
            com.ironsource.mediationsdk.IronSource$a r7 = com.ironsource.mediationsdk.IronSource.EnumC5137a.BANNER     // Catch: java.lang.Throwable -> Ld
            r6.add(r7)     // Catch: java.lang.Throwable -> Ld
            goto La0
        L46:
            int r7 = r8.length     // Catch: java.lang.Throwable -> Ld
            r1 = 0
        L48:
            if (r1 >= r7) goto La0
            r2 = r8[r1]     // Catch: java.lang.Throwable -> Ld
            com.ironsource.mediationsdk.IronSource$a r3 = com.ironsource.mediationsdk.IronSource.EnumC5137a.INTERSTITIAL     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r2.equals(r3)     // Catch: java.lang.Throwable -> Ld
            if (r3 == 0) goto L67
            boolean r3 = r4.f36509F     // Catch: java.lang.Throwable -> Ld
            if (r3 == 0) goto L5c
            r4.m22864a(r2)     // Catch: java.lang.Throwable -> Ld
            goto L67
        L5c:
            r4.f36506C = r0     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r6.contains(r2)     // Catch: java.lang.Throwable -> Ld
            if (r3 != 0) goto L67
            r6.add(r2)     // Catch: java.lang.Throwable -> Ld
        L67:
            com.ironsource.mediationsdk.IronSource$a r3 = com.ironsource.mediationsdk.IronSource.EnumC5137a.REWARDED_VIDEO     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r2.equals(r3)     // Catch: java.lang.Throwable -> Ld
            if (r3 == 0) goto L82
            boolean r3 = r4.f36508E     // Catch: java.lang.Throwable -> Ld
            if (r3 == 0) goto L77
            r4.m22864a(r2)     // Catch: java.lang.Throwable -> Ld
            goto L82
        L77:
            r4.f36505B = r0     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r6.contains(r2)     // Catch: java.lang.Throwable -> Ld
            if (r3 != 0) goto L82
            r6.add(r2)     // Catch: java.lang.Throwable -> Ld
        L82:
            com.ironsource.mediationsdk.IronSource$a r3 = com.ironsource.mediationsdk.IronSource.EnumC5137a.BANNER     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r2.equals(r3)     // Catch: java.lang.Throwable -> Ld
            if (r3 == 0) goto L9d
            boolean r3 = r4.f36510G     // Catch: java.lang.Throwable -> Ld
            if (r3 == 0) goto L92
            r4.m22864a(r2)     // Catch: java.lang.Throwable -> Ld
            goto L9d
        L92:
            r4.f36507D = r0     // Catch: java.lang.Throwable -> Ld
            boolean r3 = r6.contains(r2)     // Catch: java.lang.Throwable -> Ld
            if (r3 != 0) goto L9d
            r6.add(r2)     // Catch: java.lang.Throwable -> Ld
        L9d:
            int r1 = r1 + 1
            goto L48
        La0:
            if (r5 == 0) goto Lb7
            boolean r7 = r5 instanceof android.app.Activity     // Catch: java.lang.Throwable -> Ld
            if (r7 == 0) goto Lac
            r7 = r5
            android.app.Activity r7 = (android.app.Activity) r7     // Catch: java.lang.Throwable -> Ld
            r4.m22857a(r7)     // Catch: java.lang.Throwable -> Ld
        Lac:
            com.ironsource.environment.ContextProvider r7 = com.ironsource.environment.ContextProvider.getInstance()     // Catch: java.lang.Throwable -> Ld
            android.content.Context r5 = r5.getApplicationContext()     // Catch: java.lang.Throwable -> Ld
            r7.updateAppContext(r5)     // Catch: java.lang.Throwable -> Ld
        Lb7:
            monitor-exit(r4)
            return r6
        Lb9:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> Ld
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.C5176p.m22908a(android.content.Context, java.lang.String, boolean, com.ironsource.mediationsdk.IronSource$a[]):java.util.List");
    }

    /* renamed from: b */
    public void m22920b(C5115lf c5115lf, Context context) {
        m22878b(c5115lf);
        m22863a(c5115lf, context);
    }

    /* renamed from: b */
    private void m22878b(C5115lf c5115lf) {
        this.f36536h.setLoggerDebugLevel("console", c5115lf.m22334c().m21362b().m19530h().m21766a());
    }

    @Override // com.ironsource.InterfaceC5132ma
    /* renamed from: b */
    public String mo22416b(Context context) {
        String mo19119I = this.f36531c.mo19119I(context);
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29434r, IronSourceUtils.m23043b(false)));
        return !TextUtils.isEmpty(mo19119I) ? mo19119I : "";
    }

    /* renamed from: b */
    private void m22877b(EnumC3544O5 enumC3544O5, JSONObject jSONObject) {
        C3301Ae.m17652i().mo17760a(new C3526N5(enumC3544O5, jSONObject));
    }

    /* renamed from: b */
    public void m22923b(boolean z) {
        C5141c.m22536c().m22557b(z);
        this.f36523T.m23132a(z);
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(z ? EnumC3544O5.f29300c : EnumC3544O5.f29309d, IronSourceUtils.m23043b(false)));
    }

    /* renamed from: b */
    public void m22922b(String str, JSONObject jSONObject) {
        C5141c.m22536c().m22555b(new C5180t(str, jSONObject));
    }

    @Override // com.ironsource.InterfaceC5197n9
    /* renamed from: b */
    public void mo22921b(ImpressionDataListener impressionDataListener) {
        if (C5293sa.m23705a((Object) impressionDataListener, "addImpressionDataListener - listener is null")) {
            C3387Fa.m18352b().m18354a(impressionDataListener);
            IronLog.API.info("add impression data listener to ".concat(impressionDataListener.getClass().getSimpleName()));
        }
    }

    /* renamed from: a */
    private void m22864a(IronSource.EnumC5137a enumC5137a) {
        String str = enumC5137a + " ad unit has already been initialized";
        this.f36536h.log(IronSourceLogger.IronSourceTag.API, str, 3);
        IronSourceUtils.m23073i(str);
    }

    /* renamed from: a */
    private synchronized void m22870a(boolean z, boolean z2, boolean z3, IronSource.EnumC5137a... enumC5137aArr) {
        Throwable th;
        try {
            try {
                int i = 0;
                for (IronSource.EnumC5137a enumC5137a : enumC5137aArr) {
                    try {
                        if (enumC5137a.equals(IronSource.EnumC5137a.INTERSTITIAL)) {
                            this.f36509F = true;
                        } else if (enumC5137a.equals(IronSource.EnumC5137a.BANNER)) {
                            this.f36510G = true;
                        } else if (enumC5137a.equals(IronSource.EnumC5137a.REWARDED_VIDEO)) {
                            this.f36508E = true;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                }
                if (C5177q.m22942c().m22966a() == C5177q.d.INIT_FAILED) {
                    try {
                        if (this.f36537i != null) {
                            int length = enumC5137aArr.length;
                            while (i < length) {
                                IronSource.EnumC5137a enumC5137a2 = enumC5137aArr[i];
                                if (!this.f36550v.contains(enumC5137a2)) {
                                    m22865a(enumC5137a2, true);
                                }
                                i++;
                            }
                        }
                    } catch (Exception e) {
                        C3327C4.m17884d().m17887a(e);
                        IronLog.INTERNAL.error(e.toString());
                    }
                }
                if (!m22897v()) {
                    JSONObject m23043b = IronSourceUtils.m23043b(z2);
                    int length2 = enumC5137aArr.length;
                    while (i < length2) {
                        IronSource.EnumC5137a enumC5137a3 = enumC5137aArr[i];
                        if (!this.f36550v.contains(enumC5137a3)) {
                            this.f36550v.add(enumC5137a3);
                            this.f36551w.add(enumC5137a3);
                            try {
                                m23043b.put(enumC5137a3.toString(), true);
                            } catch (Exception e2) {
                                C3327C4.m17884d().m17887a(e2);
                                IronLog.INTERNAL.error(e2.toString());
                            }
                        } else {
                            this.f36536h.log(IronSourceLogger.IronSourceTag.API, enumC5137a3 + " ad unit has started initializing.", 3);
                        }
                        i++;
                    }
                    int i2 = this.f36504A + 1;
                    this.f36504A = i2;
                    m22869a(z, z2, i2, m23043b, z3);
                } else {
                    if (this.f36548t == null) {
                        return;
                    }
                    try {
                        new C4976ec().m21601a(this.f36540l.m22334c().m21362b().m19527e().m21176b(), m22936u());
                    } catch (Exception e3) {
                        C3327C4.m17884d().m17887a(e3);
                        IronLog.INTERNAL.error(e3.toString());
                    }
                    JSONObject m23043b2 = IronSourceUtils.m23043b(z2);
                    for (IronSource.EnumC5137a enumC5137a4 : enumC5137aArr) {
                        if (!this.f36550v.contains(enumC5137a4)) {
                            this.f36550v.add(enumC5137a4);
                            this.f36551w.add(enumC5137a4);
                            try {
                                m23043b2.put(enumC5137a4.toString(), true);
                            } catch (Exception e4) {
                                C3327C4.m17884d().m17887a(e4);
                                IronLog.INTERNAL.error(e4.toString());
                            }
                            List<IronSource.EnumC5137a> list = this.f36548t;
                            if (list != null && list.contains(enumC5137a4)) {
                                m22879b(enumC5137a4);
                            } else {
                                m22865a(enumC5137a4, false);
                            }
                        } else {
                            m22864a(enumC5137a4);
                        }
                    }
                    int i3 = this.f36504A + 1;
                    this.f36504A = i3;
                    try {
                        m22869a(z, z2, i3, m23043b2, z3);
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    /* renamed from: a */
    private void m22869a(boolean z, boolean z2, int i, JSONObject jSONObject, boolean z3) {
        try {
            StringBuilder sb = new StringBuilder();
            if (z2) {
                sb.append(",Activity=" + (ContextProvider.getInstance().getCurrentActiveActivity() != null));
            } else if (!z) {
                sb.append(",init_context_flow");
            }
            sb.append(",cachedUserAgent=" + this.f36531c.mo19156n());
            jSONObject.put(IronSourceConstants.EVENTS_EXT1, sb.toString());
            jSONObject.put("sessionDepth", i);
            if (z3) {
                if (z2) {
                    jSONObject.put("isMultipleAdObjects", 1);
                } else {
                    jSONObject.put("isMultipleAdUnits", 1);
                }
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        }
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29291b, jSONObject));
    }

    /* renamed from: a */
    private synchronized void m22860a(InterfaceC3748Zc interfaceC3748Zc) {
        this.f36512I = interfaceC3748Zc;
    }

    /* renamed from: a */
    public boolean m22915a(C5076je c5076je, C5115lf c5115lf) {
        m22862a(c5115lf);
        if (m22897v()) {
            return true;
        }
        synchronized (this.f36539k) {
            this.f36540l = c5115lf;
        }
        return m22874a(c5115lf.m22338h(), c5076je, c5115lf.m22334c());
    }

    @Override // com.ironsource.InterfaceC5037hd
    /* renamed from: a */
    public void mo21575a(List<IronSource.EnumC5137a> list, boolean z, C4949d4 c4949d4) {
        m22862a(this.f36540l);
        m22874a(list, z ? new C5076je() : null, c4949d4);
    }

    /* renamed from: a */
    private boolean m22874a(List<IronSource.EnumC5137a> list, C5076je c5076je, C4949d4 c4949d4) {
        IronLog.INTERNAL.verbose();
        try {
            this.f36548t = list;
            m22882c(true);
            this.f36536h.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", 1);
            IronSourceUtils.m23073i("init success");
            if (c5076je != null) {
                JSONObject m23043b = IronSourceUtils.m23043b(false);
                try {
                    m23043b.put("revived", true);
                    if (!TextUtils.isEmpty(c5076je.m22125a())) {
                        m23043b.put("reason", c5076je.m22125a());
                    }
                    if (c5076je.m22126b() != null) {
                        m23043b.put(IronSourceConstants.EVENTS_EXT1, "retryCount=" + c5076je.m22126b());
                    }
                } catch (JSONException e) {
                    C3327C4.m17884d().m17887a(e);
                    IronLog.INTERNAL.error(e.toString());
                }
                C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(EnumC3544O5.f29163L, m23043b));
            }
            int m21270b = c4949d4.m21362b().m19528f().m21270b();
            if (m21270b >= 0) {
                C5085k4 c5085k4 = new C5085k4();
                c5085k4.m22170a(m21270b);
                c5085k4.m22171a(m21270b, this.f36540l.m22342l().m21546d());
            }
            C3745Z9.m20353i().m17787h();
            C3301Ae.m17652i().m17787h();
            C4957dc.m21521o0().mo20263q().m17787h();
            C5141c.m22536c().m22556b(m22928h(), m22930i());
            for (IronSource.EnumC5137a enumC5137a : IronSource.EnumC5137a.values()) {
                if (this.f36550v.contains(enumC5137a)) {
                    if (list.contains(enumC5137a)) {
                        m22879b(enumC5137a);
                    } else {
                        m22865a(enumC5137a, false);
                    }
                }
            }
            InterfaceC3748Zc m22888k = m22888k();
            if (m22888k != null) {
                m22888k.mo20212a(this.f36540l);
            }
            return true;
        } catch (Exception e2) {
            C3327C4.m17884d().m17887a(e2);
            IronLog.INTERNAL.error(e2.toString());
            InterfaceC3748Zc m22888k2 = m22888k();
            if (m22888k2 != null) {
                m22888k2.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "onInitSuccess() had failed"));
            }
            return false;
        }
    }

    /* renamed from: a */
    private void m22862a(C5115lf c5115lf) {
        if (m22892p() && m22885d(c5115lf)) {
            AdQualityBridge adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), m22928h(), m22930i(), new C5062j0(), c5115lf.m22334c().m21362b().m19530h().m21766a());
            this.f36526W = adQualityBridge;
            C5366ua c5366ua = this.f36553y;
            if (c5366ua != null) {
                adQualityBridge.setSegment(c5366ua);
            }
        }
    }

    /* renamed from: a */
    private C5149f m22853a(List<NetworkSettings> list) {
        C3709X9 m21364d = this.f36540l.m22334c().m21364d();
        InterfaceC4969e5.a aVar = new InterfaceC4969e5.a("Mediation");
        if (m21364d.m20185j()) {
            aVar.m21571a("isOneFlow", 1);
        }
        return new C5149f(list, m21364d, C5141c.m22536c(), this.f36527X, m22928h(), m22930i(), new InterfaceC4969e5.b(C3745Z9.m20353i(), aVar));
    }

    /* renamed from: a */
    private List<NetworkSettings> m22856a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            String str = arrayList.get(i);
            if (!TextUtils.isEmpty(str)) {
                arrayList2.add(this.f36540l.m22342l().m21543b(str));
            }
        }
        return arrayList2;
    }

    @Override // com.ironsource.InterfaceC5037hd
    /* renamed from: a */
    public void mo21573a() {
        if (this.f36511H.booleanValue()) {
            this.f36511H = Boolean.FALSE;
            C5168l.m22815a().m22820b(IronSource.EnumC5137a.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, "init() had failed"));
        }
        if (this.f36515L) {
            this.f36515L = false;
            C5168l.m22815a().m22820b(IronSource.EnumC5137a.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.f36514K) {
            this.f36514K = false;
            C5168l.m22815a().m22820b(IronSource.EnumC5137a.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        synchronized (this.f36516M) {
            try {
                Iterator<InterfaceC5151h.d> it = this.f36516M.values().iterator();
                while (it.hasNext()) {
                    String mo22645e = it.next().mo22645e();
                    this.f36527X.mo23118a(mo22645e).onInterstitialAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                }
                this.f36516M.clear();
            } finally {
            }
        }
        synchronized (this.f36518O) {
            try {
                Iterator<InterfaceC5151h.d> it2 = this.f36518O.values().iterator();
                while (it2.hasNext()) {
                    String mo22645e2 = it2.next().mo22645e();
                    this.f36528Y.mo23118a(mo22645e2).onRewardedVideoAdLoadFailed(mo22645e2, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                }
                this.f36518O.clear();
            } finally {
            }
        }
        synchronized (this.f36517N) {
            try {
                for (InterfaceC5151h.b bVar : this.f36517N.values()) {
                    ISDemandOnlyBannerLayout m22648g = bVar.m22648g();
                    if (m22648g != null) {
                        m22648g.getListener().m19222a(bVar.mo22645e(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
                    }
                }
                this.f36517N.clear();
            } finally {
            }
        }
    }

    /* renamed from: a */
    private void m22865a(IronSource.EnumC5137a enumC5137a, boolean z) {
        int i = b.f36559a[enumC5137a.ordinal()];
        if (i == 1) {
            if (this.f36505B) {
                Iterator<InterfaceC5151h.d> it = this.f36518O.values().iterator();
                while (it.hasNext()) {
                    String mo22645e = it.next().mo22645e();
                    this.f36528Y.mo23118a(mo22645e).onRewardedVideoAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                }
                this.f36518O.clear();
                return;
            }
            return;
        }
        if (i != 2) {
            if (i == 3 && this.f36507D) {
                for (InterfaceC5151h.b bVar : this.f36517N.values()) {
                    ISDemandOnlyBannerLayout m22648g = bVar.m22648g();
                    if (m22648g != null) {
                        m22648g.getListener().m19222a(bVar.mo22645e(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                    }
                }
                this.f36517N.clear();
                return;
            }
            return;
        }
        if (this.f36506C) {
            Iterator<InterfaceC5151h.d> it2 = this.f36516M.values().iterator();
            while (it2.hasNext()) {
                String mo22645e2 = it2.next().mo22645e();
                this.f36527X.mo23118a(mo22645e2).onInterstitialAdLoadFailed(mo22645e2, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
            }
            this.f36516M.clear();
        }
    }

    /* renamed from: a */
    public void m22912a(C5366ua c5366ua) {
        this.f36553y = c5366ua;
        AdQualityBridge adQualityBridge = this.f36526W;
        if (adQualityBridge != null) {
            adQualityBridge.setSegment(c5366ua);
        }
        C3745Z9.m20353i().m17763a(this.f36553y);
        C3301Ae.m17652i().m17763a(this.f36553y);
        C5462zd.f38386P.m17763a(this.f36553y);
        C4957dc.m21521o0().mo20263q().m17763a(this.f36553y);
    }

    @Override // com.ironsource.InterfaceC5132ma
    /* renamed from: a */
    public void mo22415a(boolean z) {
        C5141c.m22536c().m22551a(z);
    }

    @Override // com.ironsource.InterfaceC4950d5.c
    /* renamed from: a */
    public synchronized void mo21408a(Activity activity, String str, String str2) {
        m22910a(new InterfaceC5151h.c().m22656b(str).m22654a(str2).m22651a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m22655a(true).m22652a(IronSource.EnumC5137a.REWARDED_VIDEO).m22657b(), this.f36528Y.mo23118a(str));
    }

    /* renamed from: a */
    public void m22910a(InterfaceC5151h.d dVar, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        String mo22645e = dVar.mo22645e();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + mo22645e);
        try {
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.API.error(th.getMessage());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, new IronSourceError(510, th.getMessage()));
        }
        if (!this.f36508E) {
            ironLog.error("initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, new IronSourceError(510, "initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()"));
            return;
        }
        if (!this.f36505B) {
            ironLog.error("Rewarded video was initialized in mediation mode");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, new IronSourceError(510, "Rewarded video was initialized in mediation mode"));
            return;
        }
        C5177q.d m22966a = C5177q.m22942c().m22966a();
        if (m22966a == C5177q.d.INIT_FAILED) {
            ironLog.error("init() had failed");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        IronSourceError mo22646a = dVar.mo22646a();
        if (mo22646a != null) {
            if (mo22646a.getErrorCode() == 1060) {
                m22877b(EnumC3544O5.f29216R4, IronSourceUtils.m23031a(true, !TextUtils.isEmpty(dVar.mo22643b()), 1));
            }
            ironLog.error(mo22646a.toString());
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, mo22646a);
            return;
        }
        m22857a(dVar.mo22068d());
        if (m22966a == C5177q.d.INIT_IN_PROGRESS) {
            if (C5177q.m22942c().m22971d()) {
                ironLog.error("init() had failed");
                iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            synchronized (this.f36518O) {
                this.f36518O.put(mo22645e, dVar);
            }
            if (TextUtils.isEmpty(dVar.mo22643b())) {
                return;
            }
            m22877b(EnumC3544O5.f29201P5, IronSourceUtils.m23031a(true, !TextUtils.isEmpty(dVar.mo22643b()), 1));
            return;
        }
        if (!m22843D()) {
            ironLog.error("No rewarded video configurations found");
            iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            return;
        }
        synchronized (this.f36518O) {
            try {
                C5154k c5154k = this.f36520Q;
                if (c5154k == null) {
                    this.f36518O.put(mo22645e, dVar);
                    if (!TextUtils.isEmpty(dVar.mo22643b())) {
                        m22877b(EnumC3544O5.f29201P5, IronSourceUtils.m23031a(true, !TextUtils.isEmpty(dVar.mo22643b()), 1));
                    }
                    return;
                }
                c5154k.mo22658a(dVar);
                return;
            } finally {
            }
        }
        C3327C4.m17884d().m17887a(th);
        IronLog.API.error(th.getMessage());
        iSDemandOnlyRewardedVideoListener.onRewardedVideoAdLoadFailed(mo22645e, new IronSourceError(510, th.getMessage()));
    }

    @Override // com.ironsource.InterfaceC4950d5.c
    /* renamed from: a */
    public synchronized void mo21410a(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + str);
        ISDemandOnlyRewardedVideoListener mo23118a = this.f36528Y.mo23118a(str);
        try {
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.API.error(e.getMessage());
            if (mo23118a != null) {
                mo23118a.onRewardedVideoAdShowFailed(str, new IronSourceError(510, e.getMessage()));
            }
        }
        if (!this.f36505B) {
            ironLog.error("Rewarded video was initialized in mediation mode. Use showRewardedVideo instead");
            mo23118a.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"));
            return;
        }
        C5154k c5154k = this.f36520Q;
        if (c5154k == null) {
            ironLog.error("Rewarded video was not initiated");
            mo23118a.onRewardedVideoAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Rewarded video was not initiated"));
        } else {
            c5154k.mo22660b(str);
        }
    }

    @Override // com.ironsource.InterfaceC4950d5.c
    /* renamed from: a */
    public void mo21409a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        this.f36528Y.mo23119a((InterfaceC5196n8<ISDemandOnlyRewardedVideoListener>) iSDemandOnlyRewardedVideoListener);
    }

    @Override // com.ironsource.InterfaceC4950d5.b
    /* renamed from: a */
    public synchronized void mo21403a(Activity activity, String str) {
        m22866a(new InterfaceC5151h.c().m22656b(str).m22651a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).m22652a(IronSource.EnumC5137a.INTERSTITIAL).m22657b(), this.f36527X.mo23118a(str));
    }

    /* renamed from: a */
    private synchronized void m22866a(InterfaceC5151h.d dVar, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        String mo22645e = dVar.mo22645e();
        IronLog ironLog = IronLog.API;
        ironLog.info("instanceId=" + mo22645e);
        try {
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.API.error(th.getMessage());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(mo22645e, new IronSourceError(510, th.getMessage()));
        }
        if (!this.f36509F) {
            ironLog.error("initISDemandOnly() must be called before loadISDemandOnlyInterstitial()");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(mo22645e, new IronSourceError(510, "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"));
            return;
        }
        if (!this.f36506C) {
            ironLog.error("Interstitial was initialized in mediation mode. Use loadInterstitial instead");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(mo22645e, new IronSourceError(510, "Interstitial was initialized in mediation mode. Use loadInterstitial instead"));
            return;
        }
        C5177q.d m22966a = C5177q.m22942c().m22966a();
        if (m22966a == C5177q.d.INIT_FAILED) {
            ironLog.error("init() had failed");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            return;
        }
        IronSourceError mo22646a = dVar.mo22646a();
        if (mo22646a != null) {
            if (mo22646a.getErrorCode() == 1060) {
                m22877b(EnumC3544O5.f29145I5, IronSourceUtils.m23031a(true, !TextUtils.isEmpty(dVar.mo22643b()), 1));
            }
            ironLog.error(mo22646a.toString());
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(mo22645e, mo22646a);
            return;
        }
        m22857a(dVar.mo22068d());
        if (m22966a == C5177q.d.INIT_IN_PROGRESS) {
            if (C5177q.m22942c().m22971d()) {
                ironLog.error("init() had failed");
                iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
            } else {
                synchronized (this.f36516M) {
                    this.f36516M.put(dVar.mo22645e(), dVar);
                }
                if (!TextUtils.isEmpty(dVar.mo22645e())) {
                    m22859a(EnumC3544O5.f29209Q5, IronSourceUtils.m23031a(true, !TextUtils.isEmpty(dVar.mo22643b()), 1));
                }
            }
            return;
        }
        if (!m22899x()) {
            ironLog.error("No interstitial configurations found");
            iSDemandOnlyInterstitialListener.onInterstitialAdLoadFailed(mo22645e, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
            return;
        }
        synchronized (this.f36516M) {
            try {
                C5149f c5149f = this.f36519P;
                if (c5149f == null) {
                    this.f36516M.put(dVar.mo22645e(), dVar);
                    if (!TextUtils.isEmpty(dVar.mo22643b())) {
                        m22859a(EnumC3544O5.f29209Q5, IronSourceUtils.m23031a(true, !TextUtils.isEmpty(dVar.mo22643b()), 1));
                    }
                    return;
                }
                c5149f.mo22625a(dVar);
            } finally {
            }
        }
    }

    @Override // com.ironsource.InterfaceC4950d5.b
    /* renamed from: a */
    public void mo21404a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        this.f36527X.mo23119a((InterfaceC5196n8<ISDemandOnlyInterstitialListener>) iSDemandOnlyInterstitialListener);
    }

    @Override // com.ironsource.InterfaceC4950d5.a
    /* renamed from: a */
    public ISDemandOnlyBannerLayout mo21400a(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.f36536h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            this.f36536h.log(ironSourceTag, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    @Override // com.ironsource.InterfaceC4950d5.a
    /* renamed from: a */
    public synchronized void mo21401a(Activity activity, ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        InterfaceC5151h.b m22649a = new InterfaceC5151h.c().m22656b(str).m22650a(activity).m22653a(iSDemandOnlyBannerLayout).m22652a(IronSource.EnumC5137a.BANNER).m22649a();
        IronSourceError mo22646a = m22649a.mo22646a();
        if (mo22646a != null) {
            this.f36536h.log(IronSourceLogger.IronSourceTag.API, mo22646a.getErrorMessage(), 3);
            if (iSDemandOnlyBannerLayout != null) {
                iSDemandOnlyBannerLayout.getListener().m19222a(str, mo22646a);
            }
            return;
        }
        IronSourceError m22854a = m22854a(C5177q.m22942c().m22966a());
        if (m22854a != null) {
            this.f36536h.log(IronSourceLogger.IronSourceTag.API, m22854a.getErrorMessage(), 3);
            iSDemandOnlyBannerLayout.getListener().m19222a(str, m22854a);
            return;
        }
        ContextProvider.getInstance().updateActivity(activity);
        if (m22871a(m22649a)) {
            return;
        }
        if (!m22895s()) {
            this.f36536h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
            iSDemandOnlyBannerLayout.getListener().m19222a(str, ErrorBuilder.buildInitFailedError("the server response does not contain banner data", "Banner"));
        } else {
            if (m22880b(m22649a)) {
                return;
            }
            this.f36521R.mo22602a(iSDemandOnlyBannerLayout, str);
        }
    }

    /* renamed from: a */
    private boolean m22871a(InterfaceC5151h.b bVar) {
        if (C5177q.m22942c().m22966a() != C5177q.d.INIT_IN_PROGRESS) {
            return false;
        }
        synchronized (this.f36517N) {
            this.f36517N.put(bVar.mo22645e(), bVar);
        }
        return true;
    }

    /* renamed from: a */
    private IronSourceError m22854a(C5177q.d dVar) {
        if (!this.f36510G) {
            return new IronSourceError(510, "ironSource SDK was not initialized");
        }
        if (!this.f36507D) {
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        if (dVar == C5177q.d.INIT_FAILED) {
            return new IronSourceError(510, "ironSource initialization failed");
        }
        if (dVar == C5177q.d.INIT_IN_PROGRESS && C5177q.m22942c().m22971d()) {
            return new IronSourceError(510, "ironSource initialization in progress");
        }
        return null;
    }

    /* renamed from: a */
    public C5115lf m22906a(Context context, String str) {
        if (!C3332C9.m17910a(context)) {
            return null;
        }
        C3524N3 m17912c = C3332C9.m17912c(context);
        String m19097d = m17912c.m19097d();
        String m19099f = m17912c.m19099f();
        String m19098e = m17912c.m19098e();
        if (!m19097d.equals(str)) {
            return null;
        }
        C5115lf c5115lf = new C5115lf(context, m19097d, m19099f, m19098e);
        c5115lf.m22333a(C5115lf.a.CACHE);
        return c5115lf;
    }

    /* renamed from: a */
    private C5115lf m22852a(Context context, String str, c cVar) {
        Exception exc;
        C5115lf c5115lf = null;
        if (!IronSourceUtils.m23069f(context)) {
            return null;
        }
        try {
            String mo22416b = mo22416b(context);
            if (TextUtils.isEmpty(mo22416b)) {
                mo22416b = this.f36531c.mo19127a(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str2 = mo22416b;
            C5366ua c5366ua = this.f36553y;
            String m23676a = C5290s7.m23676a(C5203nf.m23159a(context, m22928h(), str, str2, m22931j(), this.f36513J, c5366ua != null ? c5366ua.m24389f() : null, m22936u()), C5440y9.m24804a().toString(), cVar);
            if (m23676a == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.m23071g()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(m23676a);
                String optString = jsonObjectInit.optString(C5115lf.f35640n, null);
                if (TextUtils.isEmpty(optString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return null;
                }
                m23676a = m22855a(optString, Boolean.valueOf(jsonObjectInit.optBoolean("compression", false)));
                if (TextUtils.isEmpty(m23676a)) {
                    ironLog.warning("encoded response invalid - return null");
                    m22904H();
                    return null;
                }
            }
            C5115lf c5115lf2 = new C5115lf(context, m22928h(), str, m23676a);
            try {
                c5115lf2.m22333a(C5115lf.a.SERVER);
                if (c5115lf2.m22344q()) {
                    return c5115lf2;
                }
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            } catch (Exception e) {
                exc = e;
                c5115lf = c5115lf2;
                C3327C4.m17884d().m17887a(exc);
                IronLog.INTERNAL.warning("exception = " + exc);
                return c5115lf;
            }
        } catch (Exception e2) {
            exc = e2;
        }
    }

    /* renamed from: a */
    private String m22855a(String str, Boolean bool) {
        if (bool.booleanValue()) {
            return C4936ca.m21307d(C3292A5.m17585b().m17587c(), str);
        }
        return C4936ca.m21304b(C3292A5.m17585b().m17587c(), str);
    }

    /* renamed from: a */
    private void m22863a(C5115lf c5115lf, Context context) {
        boolean m20333l = m22893q() ? c5115lf.m22334c().m21362b().m19524b().m20333l() : false;
        boolean m20333l2 = m22842C() ? c5115lf.m22334c().m21366f().m24857m().m20333l() : false;
        boolean m20333l3 = m22898w() ? c5115lf.m22334c().m21364d().m20184i().m20333l() : false;
        boolean m20333l4 = m22894r() ? c5115lf.m22334c().m21363c().m22232g().m20333l() : false;
        boolean m20333l5 = m22901z() ? c5115lf.m22334c().m21365e().m22289g().m20333l() : false;
        C3300Ad m19531i = c5115lf.m22334c().m21362b().m19531i();
        boolean m17648i = m19531i.m17648i();
        if (m20333l) {
            m22858a((AbstractC3308B3) C4957dc.m21521o0().mo20263q(), c5115lf.m22334c().m21362b().m19524b(), context, c5115lf, true);
        }
        if (m20333l2) {
            m22858a((AbstractC3308B3) C3301Ae.m17652i(), c5115lf.m22334c().m21366f().m24857m(), context, c5115lf, true);
        } else {
            C3301Ae.m17652i().mo17770a(false);
        }
        if (m20333l3) {
            m22858a((AbstractC3308B3) C3745Z9.m20353i(), c5115lf.m22334c().m21364d().m20184i(), context, c5115lf, true);
        } else if (m20333l4) {
            m22858a((AbstractC3308B3) C3745Z9.m20353i(), c5115lf.m22334c().m21363c().m22232g(), context, c5115lf, true);
        } else if (m20333l5) {
            m22858a((AbstractC3308B3) C3745Z9.m20353i(), c5115lf.m22334c().m21365e().m22289g(), context, c5115lf, true);
        } else {
            C3745Z9.m20353i().mo17770a(false);
        }
        C5462zd c5462zd = C5462zd.f38386P;
        c5462zd.mo17770a(m17648i);
        if (m17648i) {
            c5462zd.mo17774b(m19531i.m17649j(), context);
            c5462zd.mo17777b(m19531i.m17651l(), context);
            c5462zd.mo17781c(m19531i.m17650k(), context);
            c5462zd.mo17776b(m19531i.m17646g());
            c5462zd.mo17779c(m19531i.m17647h());
        }
    }

    /* renamed from: a */
    private void m22858a(AbstractC3308B3 abstractC3308B3, C3737Z1 c3737z1, Context context, C5115lf c5115lf, boolean z) {
        abstractC3308B3.mo17770a(z);
        abstractC3308B3.mo17766a(c3737z1.m20324c(), context);
        abstractC3308B3.mo17774b(c3737z1.m20325d(), context);
        abstractC3308B3.mo17758a(c3737z1.m20327f());
        abstractC3308B3.mo17782d(c3737z1.m20326e());
        abstractC3308B3.mo17773b(c3737z1.m20322a());
        abstractC3308B3.mo17777b(c3737z1.m20330i(), context);
        abstractC3308B3.mo17781c(c3737z1.m20329h(), context);
        abstractC3308B3.mo17771a(c3737z1.m20331j(), context);
        abstractC3308B3.mo17783d(c3737z1.m20328g(), context);
        abstractC3308B3.m17762a(c5115lf.m22334c().m21362b().m19532j());
        abstractC3308B3.mo17776b(c3737z1.m20332k());
        abstractC3308B3.mo17779c(c3737z1.m20323b());
    }

    /* renamed from: a */
    private void m22867a(String str, C4911b4 c4911b4) {
        if (m22873a(str, 1, 128)) {
            return;
        }
        c4911b4.m21190a(ErrorBuilder.buildInvalidKeyValueError(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, "dynamicUserId is invalid, should be between 1-128 chars in length."));
    }

    /* renamed from: a */
    private boolean m22873a(String str, int i, int i2) {
        return str != null && str.length() >= i && str.length() <= i2;
    }

    /* renamed from: a */
    public boolean m22916a(C5378v3 c5378v3) {
        return this.f36533e.mo18445c(ContextProvider.getInstance().getApplicationContext(), c5378v3, IronSource.EnumC5137a.BANNER);
    }

    /* renamed from: a */
    public C3408Gd.b m22905a(C3336Cd c3336Cd) {
        return this.f36533e.mo18442a(ContextProvider.getInstance().getApplicationContext(), c3336Cd, IronSource.EnumC5137a.REWARDED_VIDEO);
    }

    /* renamed from: a */
    private void m22859a(EnumC3544O5 enumC3544O5, JSONObject jSONObject) {
        C3745Z9.m20353i().mo17760a(new C3526N5(enumC3544O5, jSONObject));
    }

    /* renamed from: a */
    private void m22868a(JSONObject jSONObject, Object[][] objArr) {
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    jSONObject.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IronSourceObject addToDictionary: " + Log.getStackTraceString(e), 3);
            }
        }
    }

    /* renamed from: a */
    public void m22913a(String str, List<String> list) {
        String checkMetaDataKeyValidity = MetaDataUtils.checkMetaDataKeyValidity(str);
        String checkMetaDataValueValidity = MetaDataUtils.checkMetaDataValueValidity(list);
        if (checkMetaDataKeyValidity.length() > 0) {
            IronLog.API.verbose(checkMetaDataKeyValidity);
            return;
        }
        if (checkMetaDataValueValidity.length() > 0) {
            IronLog.API.verbose(checkMetaDataValueValidity);
            return;
        }
        MetaData formatMetaData = MetaDataUtils.formatMetaData(str, list);
        String metaDataKey = formatMetaData.getMetaDataKey();
        List<String> metaDataValue = formatMetaData.getMetaDataValue();
        if (MetaDataUtils.isMediationOnlyKey(metaDataKey)) {
            if (m22897v() && MetaDataUtils.isMediationKeysBeforeInit(metaDataKey)) {
                IronLog.API.error("setMetaData with key = " + metaDataKey + " must to be called before init");
            } else {
                C3387Fa.m18352b().m18355a(metaDataKey, metaDataValue);
            }
        } else {
            C5141c.m22536c().m22558c(metaDataKey, metaDataValue);
        }
        try {
            ConcurrentHashMap<String, List<String>> m22562e = C5141c.m22536c().m22562e();
            m22562e.putAll(C3387Fa.m18352b().m18357c());
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit();
            for (Map.Entry<String, List<String>> entry : m22562e.entrySet()) {
                jsonObjectInit.put(entry.getKey(), entry.getValue());
            }
            this.f36524U.m21875a(jsonObjectInit);
            this.f36523T.m23131a(jsonObjectInit);
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error("got the following error " + e.getMessage());
        }
        C4957dc.m21521o0().mo20263q().mo17760a(new C3526N5(m22897v() ? EnumC3544O5.f29363j : EnumC3544O5.f29354i, IronSourceUtils.m23028a(str, list, metaDataValue)));
    }

    @Override // com.ironsource.InterfaceC4950d5
    /* renamed from: a */
    public String mo21399a(Context context) {
        String str;
        EnumC3732Ye enumC3732Ye;
        String str2;
        C3393Fg m19533k;
        InterfaceC4969e5 m22886e = m22886e();
        EnumC3732Ye enumC3732Ye2 = null;
        try {
            enumC3732Ye = C3750Ze.f30345a.m20358a();
        } catch (Exception unused) {
            str = null;
        }
        try {
            m22886e.mo21568a(EnumC3544O5.f29217R5, enumC3732Ye);
        } catch (Exception unused2) {
            str = null;
            enumC3732Ye2 = enumC3732Ye;
            m22886e.mo21568a(EnumC3544O5.f29233T5, enumC3732Ye2);
            enumC3732Ye = enumC3732Ye2;
            str2 = str;
            m22886e.mo21568a(EnumC3544O5.f29257W5, enumC3732Ye);
            return str2;
        }
        if (context == null) {
            IronLog.API.error("bidding data cannot be retrieved, context required");
            m22886e.mo21568a(EnumC3544O5.f29241U5, (EnumC3732Ye) null);
            return null;
        }
        if (enumC3732Ye == EnumC3732Ye.f30279a) {
            IronLog.API.error("bidding data cannot be retrieved, SDK not initialized");
            m22886e.mo21568a(EnumC3544O5.f29265X5, (EnumC3732Ye) null);
            return null;
        }
        C5177q.m22942c().m22973f();
        C5115lf c5115lf = this.f36540l;
        boolean m18385e = (c5115lf == null || (m19533k = c5115lf.m22334c().m21362b().m19533k()) == null) ? true : m19533k.m18385e();
        this.f36523T.m23135b(context);
        JSONObject m18246a = new C3375Eg().m18246a(context);
        C5142d.m22568b().m22575a(m18246a, true);
        if (m18385e) {
            str2 = C4936ca.m21300a(m18246a.toString());
        } else {
            str2 = C4936ca.m21305c(m18246a.toString());
        }
        if (enumC3732Ye == EnumC3732Ye.f30282d) {
            IronLog.INTERNAL.verbose("external token parameters: " + m18246a);
        }
        if (TextUtils.isEmpty(str2)) {
            m22886e.mo21568a(EnumC3544O5.f29225S5, enumC3732Ye);
        }
        m22886e.mo21568a(EnumC3544O5.f29257W5, enumC3732Ye);
        return str2;
    }

    @Override // com.ironsource.InterfaceC5197n9
    /* renamed from: a */
    public void mo22911a(ImpressionDataListener impressionDataListener) {
        if (C5293sa.m23705a((Object) impressionDataListener, "removeImpressionDataListener - listener is null")) {
            C3387Fa.m18352b().m18356b(impressionDataListener);
        }
    }

    /* renamed from: a */
    public void m22914a(String str, JSONObject jSONObject) {
        if (C5293sa.m23705a((Object) jSONObject, "setAdRevenueData - impressionData is null") && C5293sa.m23705a((Object) str, "setAdRevenueData - dataSource is null")) {
            this.f36522S.m21574a(str, jSONObject);
        }
    }

    /* renamed from: a */
    private void m22857a(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog.INTERNAL.verbose("activity is updated to: " + activity.hashCode());
    }
}
