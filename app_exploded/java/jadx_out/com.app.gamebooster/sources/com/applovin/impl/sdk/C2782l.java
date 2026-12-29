package com.applovin.impl.sdk;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Log;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2501a4;
import com.applovin.impl.AbstractC2702o2;
import com.applovin.impl.AbstractC2713p3;
import com.applovin.impl.AbstractC2747s0;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2538b5;
import com.applovin.impl.C2542c;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2556d3;
import com.applovin.impl.C2557d4;
import com.applovin.impl.C2558d5;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2572f;
import com.applovin.impl.C2574f1;
import com.applovin.impl.C2578f5;
import com.applovin.impl.C2584g1;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2597h4;
import com.applovin.impl.C2599h6;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2612j;
import com.applovin.impl.C2624k1;
import com.applovin.impl.C2640l7;
import com.applovin.impl.C2651m8;
import com.applovin.impl.C2703o3;
import com.applovin.impl.C2704o4;
import com.applovin.impl.C2735q8;
import com.applovin.impl.C2737r0;
import com.applovin.impl.C2744r7;
import com.applovin.impl.C2748s1;
import com.applovin.impl.C2749s2;
import com.applovin.impl.C2754s7;
import com.applovin.impl.C2813t3;
import com.applovin.impl.C2830v0;
import com.applovin.impl.C2831v1;
import com.applovin.impl.C2854x6;
import com.applovin.impl.C2860y3;
import com.applovin.impl.C2862y5;
import com.applovin.impl.C2869z3;
import com.applovin.impl.SharedPreferencesOnSharedPreferenceChangeListenerC2580f7;
import com.applovin.impl.mediation.C2676d;
import com.applovin.impl.mediation.C2680e;
import com.applovin.impl.mediation.C2681f;
import com.applovin.impl.mediation.C2682g;
import com.applovin.impl.mediation.MaxSegmentCollectionImpl;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.privacy.cmp.CmpServiceImpl;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdService;
import com.applovin.impl.sdk.network.C2798b;
import com.applovin.impl.sdk.network.PostbackServiceImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxSegmentCollection;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import io.sentry.android.core.RunnableC6909J0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC8432xM;
import p000.GD0;
import p000.RunnableC0399G6;
import p000.RunnableC11719kA2;
import p000.RunnableC11882lA2;

/* renamed from: com.applovin.impl.sdk.l */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2782l {

    /* renamed from: E0 */
    public static C2782l f25691E0;

    /* renamed from: F0 */
    protected static Context f25692F0;

    /* renamed from: G0 */
    private static boolean f25693G0;

    /* renamed from: I0 */
    private static final boolean f25695I0;

    /* renamed from: J0 */
    private static volatile C2542c f25696J0;

    /* renamed from: A0 */
    private AppLovinSdk.SdkInitializationListener f25699A0;

    /* renamed from: B0 */
    private AppLovinSdk.SdkInitializationListener f25701B0;

    /* renamed from: a */
    private String f25728a;

    /* renamed from: b */
    private String f25730b;

    /* renamed from: c */
    private WeakReference f25732c;

    /* renamed from: d */
    private final long f25734d;

    /* renamed from: e */
    private long f25736e;

    /* renamed from: f */
    private long f25738f;

    /* renamed from: g */
    private Long f25740g;

    /* renamed from: h */
    private long f25742h;

    /* renamed from: j */
    private final AppLovinSdkSettings f25746j;

    /* renamed from: j0 */
    private C2680e f25747j0;

    /* renamed from: k */
    private MaxSegmentCollection f25748k;

    /* renamed from: l */
    private String f25750l;

    /* renamed from: m0 */
    private List f25753m0;

    /* renamed from: q */
    private volatile AppLovinSdk f25760q;

    /* renamed from: r0 */
    private boolean f25763r0;

    /* renamed from: w0 */
    private String f25773w0;

    /* renamed from: x0 */
    private AppLovinSdkInitializationConfiguration f25775x0;

    /* renamed from: K0 */
    private static final Object f25697K0 = new Object();

    /* renamed from: H0 */
    private static final long f25694H0 = System.currentTimeMillis();

    /* renamed from: i */
    private final AtomicBoolean f25744i = new AtomicBoolean();

    /* renamed from: m */
    private final AtomicReference f25752m = new AtomicReference();

    /* renamed from: n */
    private final AtomicReference f25754n = new AtomicReference();

    /* renamed from: o */
    private final AtomicReference f25756o = new AtomicReference();

    /* renamed from: p */
    private final AtomicReference f25758p = new AtomicReference();

    /* renamed from: r */
    private final C2803p f25762r = new C2803p(this);

    /* renamed from: s */
    private final C2572f f25764s = new C2572f(this);

    /* renamed from: t */
    private final C2556d3 f25766t = new C2556d3(this);

    /* renamed from: u */
    private final C2748s1 f25768u = new C2748s1(this);

    /* renamed from: v */
    private final C2744r7 f25770v = new C2744r7(this);

    /* renamed from: w */
    private final AtomicReference f25772w = new AtomicReference();

    /* renamed from: x */
    private final AtomicReference f25774x = new AtomicReference();

    /* renamed from: y */
    private final AtomicReference f25776y = new AtomicReference();

    /* renamed from: z */
    private final AtomicReference f25778z = new AtomicReference();

    /* renamed from: A */
    private final AtomicReference f25698A = new AtomicReference();

    /* renamed from: B */
    private final AtomicReference f25700B = new AtomicReference();

    /* renamed from: C */
    private final AtomicReference f25702C = new AtomicReference();

    /* renamed from: D */
    private final AtomicReference f25704D = new AtomicReference();

    /* renamed from: E */
    private final AtomicReference f25706E = new AtomicReference();

    /* renamed from: F */
    private final AtomicReference f25707F = new AtomicReference();

    /* renamed from: G */
    private final AtomicReference f25708G = new AtomicReference();

    /* renamed from: H */
    private final AtomicReference f25709H = new AtomicReference();

    /* renamed from: I */
    private final AtomicReference f25710I = new AtomicReference();

    /* renamed from: J */
    private final AtomicReference f25711J = new AtomicReference();

    /* renamed from: K */
    private final AtomicReference f25712K = new AtomicReference();

    /* renamed from: L */
    private final AtomicReference f25713L = new AtomicReference();

    /* renamed from: M */
    private final AtomicReference f25714M = new AtomicReference();

    /* renamed from: N */
    private final AtomicReference f25715N = new AtomicReference();

    /* renamed from: O */
    private final AtomicReference f25716O = new AtomicReference();

    /* renamed from: P */
    private final AtomicReference f25717P = new AtomicReference();

    /* renamed from: Q */
    private final AtomicReference f25718Q = new AtomicReference();

    /* renamed from: R */
    private final AtomicReference f25719R = new AtomicReference();

    /* renamed from: S */
    private final AtomicReference f25720S = new AtomicReference();

    /* renamed from: T */
    private final AtomicReference f25721T = new AtomicReference();

    /* renamed from: U */
    private final AtomicReference f25722U = new AtomicReference();

    /* renamed from: V */
    private final AtomicReference f25723V = new AtomicReference();

    /* renamed from: W */
    private final AtomicReference f25724W = new AtomicReference();

    /* renamed from: X */
    private final AtomicReference f25725X = new AtomicReference();

    /* renamed from: Y */
    private final AtomicReference f25726Y = new AtomicReference();

    /* renamed from: Z */
    private final AtomicReference f25727Z = new AtomicReference();

    /* renamed from: a0 */
    private final AtomicReference f25729a0 = new AtomicReference();

    /* renamed from: b0 */
    private final AtomicReference f25731b0 = new AtomicReference();

    /* renamed from: c0 */
    private final AtomicReference f25733c0 = new AtomicReference();

    /* renamed from: d0 */
    private final AtomicReference f25735d0 = new AtomicReference();

    /* renamed from: e0 */
    private final AtomicReference f25737e0 = new AtomicReference();

    /* renamed from: f0 */
    private final AtomicReference f25739f0 = new AtomicReference();

    /* renamed from: g0 */
    private final AtomicReference f25741g0 = new AtomicReference();

    /* renamed from: h0 */
    private final AtomicReference f25743h0 = new AtomicReference();

    /* renamed from: i0 */
    private final AtomicReference f25745i0 = new AtomicReference();

    /* renamed from: k0 */
    private final AtomicReference f25749k0 = new AtomicReference();

    /* renamed from: l0 */
    private final AtomicReference f25751l0 = new AtomicReference();

    /* renamed from: n0 */
    private final Object f25755n0 = new Object();

    /* renamed from: o0 */
    private final AtomicBoolean f25757o0 = new AtomicBoolean(true);

    /* renamed from: p0 */
    private final AtomicBoolean f25759p0 = new AtomicBoolean();

    /* renamed from: q0 */
    private final AtomicBoolean f25761q0 = new AtomicBoolean();

    /* renamed from: s0 */
    private boolean f25765s0 = false;

    /* renamed from: t0 */
    private boolean f25767t0 = false;

    /* renamed from: u0 */
    private boolean f25769u0 = false;

    /* renamed from: v0 */
    private int f25771v0 = 0;

    /* renamed from: y0 */
    private final Object f25777y0 = new Object();

    /* renamed from: z0 */
    private SdkConfigurationImpl f25779z0 = new SdkConfigurationImpl(this);

    /* renamed from: C0 */
    private final AbstractRunnableC2695n5 f25703C0 = new C2854x6(this, true, "scheduleAdLoadIntegrationError", new RunnableC11882lA2(0, this));

    /* renamed from: D0 */
    private final AbstractRunnableC2695n5 f25705D0 = new C2854x6(this, true, "sdkInit", new RunnableC11882lA2(1, this));

    /* renamed from: com.applovin.impl.sdk.l$a */
    public class a implements C2862y5.b {
        public a() {
        }

        @Override // com.applovin.impl.C2862y5.b
        /* renamed from: a */
        public void mo14721a(JSONObject jSONObject) {
            boolean isValid = JsonUtils.isValid(jSONObject);
            C2782l.this.m14595c(jSONObject);
            if (((Boolean) C2782l.this.m14652a(AbstractC2833v3.f26204q8)).booleanValue()) {
                C2782l c2782l = C2782l.this;
                c2782l.f25747j0 = new C2680e(c2782l);
            }
            C2782l.this.m14697n().m14530a();
            AbstractC2747s0.m14033a(jSONObject, isValid, C2782l.this);
            Boolean bool = JsonUtils.getBoolean(jSONObject, "smd", Boolean.FALSE);
            C2782l.this.m14645W().m15127a(bool.booleanValue(), JsonUtils.getInt(jSONObject, "smd_delay_sec", 2));
            C2782l.this.m14617E().m14056b();
            JSONObject jSONObject2 = new JSONObject();
            JsonUtils.putString(jSONObject2, "default_browser_package_name", StringUtils.emptyIfNull(C2783m.m14729K()));
            JsonUtils.putBoolean(jSONObject2, "init_success", isValid);
            JsonUtils.putInt(jSONObject2, "default_preferences_key_count", PreferenceManager.getDefaultSharedPreferences(C2782l.f25692F0).getAll().size());
            C2782l.this.m14716x0().m12568d(C2595h2.f24302g, CollectionUtils.map(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, jSONObject2.toString()));
            C2782l c2782l2 = C2782l.this;
            c2782l2.f25753m0 = c2782l2.m14578a(jSONObject);
            if (isValid) {
                C2782l.this.f25779z0.setEnabledAmazonAdUnitIds(CollectionUtils.explode(JsonUtils.getString(jSONObject, "eaaui", "")));
            }
            C2782l.this.m14710u0().m12939a(jSONObject);
            C2782l.this.m14590b(jSONObject);
            AbstractC2850x2.m15601b(((Boolean) C2782l.this.m14652a(C2548c5.f23453D6)).booleanValue());
            AbstractC2850x2.m15570a(((Boolean) C2782l.this.m14652a(C2548c5.f23461E6)).booleanValue());
            C2782l.this.m14567R0();
            if (!((Boolean) C2782l.this.m14652a(C2548c5.f23731l3)).booleanValue() || isValid || !AbstractC2747s0.m14036a(C2782l.m14609p())) {
                C2782l.this.m14566P0();
                return;
            }
            C2782l.this.m14635Q();
            if (C2803p.m15039a()) {
                C2782l.this.m14635Q().m15054d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
            }
            C2782l.this.m14568U0();
        }
    }

    /* renamed from: com.applovin.impl.sdk.l$b */
    public class b implements C2830v0.c {
        public b() {
        }

        @Override // com.applovin.impl.C2830v0.c
        /* renamed from: a */
        public void mo14722a(C2830v0.b bVar) {
            C2782l.this.m14635Q();
            if (C2803p.m15039a()) {
                C2782l.this.m14635Q().m15050a("AppLovinSdk", "Terms and Privacy Policy flow completed with status: " + bVar);
            }
            C2782l.this.f25761q0.set(bVar.m15424b());
            if (!bVar.m15423a()) {
                C2782l.this.m14594c("Initializing SDK in MAX environment...");
                return;
            }
            C2782l.this.m14635Q();
            if (C2803p.m15039a()) {
                C2782l.this.m14635Q().m15050a("AppLovinSdk", "Re-initializing SDK with the updated privacy settings...");
            }
            C2782l.this.m14641T0();
            C2782l.this.m14639S0();
        }
    }

    /* renamed from: com.applovin.impl.sdk.l$c */
    public class c implements C2862y5.b {
        public c() {
        }

        @Override // com.applovin.impl.C2862y5.b
        /* renamed from: a */
        public void mo14721a(JSONObject jSONObject) {
            C2782l.this.m14595c(jSONObject);
            C2782l.this.f25744i.set(false);
            C2782l.this.m14566P0();
        }
    }

    /* renamed from: com.applovin.impl.sdk.l$d */
    public class d implements C2557d4.a {

        /* renamed from: a */
        final /* synthetic */ C2557d4 f25783a;

        public d(C2557d4 c2557d4) {
            this.f25783a = c2557d4;
        }

        @Override // com.applovin.impl.C2557d4.a
        /* renamed from: a */
        public void mo12100a() {
            C2782l.this.m14635Q();
            if (C2803p.m15039a()) {
                C2782l.this.m14635Q().m15054d("AppLovinSdk", "Connected to internet - re-initializing SDK");
            }
            synchronized (C2782l.this.f25755n0) {
                try {
                    if (!C2782l.this.f25763r0) {
                        C2782l.this.m14641T0();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f25783a.m12099b(this);
        }

        @Override // com.applovin.impl.C2557d4.a
        /* renamed from: b */
        public void mo12101b() {
        }
    }

    static {
        try {
            AppLovinSdkUtils.runOnUiThread(new RunnableC0399G6(13));
            f25695I0 = true;
        } catch (Throwable unused) {
            f25695I0 = false;
        }
    }

    public C2782l(AppLovinSdkSettings appLovinSdkSettings, Context context) {
        this.f25763r0 = false;
        f25691E0 = this;
        this.f25746j = appLovinSdkSettings;
        this.f25734d = System.currentTimeMillis();
        this.f25763r0 = true;
        if (!m14561H0()) {
            throw new RuntimeException("As of version 12.0.0, the AppLovin MAX SDK requires Java 8. For more information visit our docs: https://support.axon.ai/en/max/android/overview/integration");
        }
        f25692F0 = context.getApplicationContext();
        if (context instanceof Activity) {
            this.f25732c = new WeakReference((Activity) context);
        }
    }

    /* renamed from: C0 */
    private void m14560C0() {
        Context context = f25692F0;
        C2803p m14635Q = m14635Q();
        C2578f5 m14704r0 = m14704r0();
        C2830v0 m14717y = m14717y();
        m14570a(context);
        m14699o0();
        m14691k();
        m14680e0();
        m14642U().m13365a(MaxAdapter.InitializationStatus.INITIALIZING);
        NativeCrashReporter.m14211a(this);
        String str = this.f25728a;
        if (str == null || str.length() != 86) {
            C2803p.m15046h("AppLovinSdk", "SDK key provided is invalid (" + this.f25728a + "). Expected length: 86 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (StringUtils.isValidString(this.f25730b) && this.f25730b.length() != 36) {
            String m4595l = AbstractC0804Lz.m4595l(this.f25730b, " is invalid - expected 36", new StringBuilder("Axon event key length "));
            if (AbstractC2817t7.m15214c(this)) {
                throw new IllegalArgumentException(m4595l);
            }
            C2803p.m15046h("AppLovinSdk", m4595l);
        }
        if (m14717y.m15418l()) {
            String str2 = "Terms Flow has been replaced. " + m14717y.m15413g();
            if (AbstractC2817t7.m15214c(this)) {
                throw new IllegalStateException(str2);
            }
            C2803p.m15046h("AppLovinSdk", str2);
        }
        if (AbstractC2817t7.m15236j()) {
            C2803p.m15046h("AppLovinSdk", "Failed to find class for name: com.applovin.sdk.AppLovinSdk. Please ensure proguard rules have not been omitted from the build.");
        }
        if (!AbstractC2817t7.m15203b(this)) {
            C2803p.m15046h("AppLovinSdk", "Detected non-Android core JSON library. Please double-check that none of your third party libraries include custom implementation of org.json.JSONObject.");
        }
        if (AbstractC2817t7.m15242m(context)) {
            this.f25746j.setVerboseLogging(true);
        }
        m14702q0().m12107a(C2548c5.f23718k, Boolean.valueOf(this.f25746j.isVerboseLoggingEnabled()));
        AbstractC2501a4.m11549e(this);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        C2568e5 c2568e5 = C2568e5.f24009c;
        if (TextUtils.isEmpty((String) m14704r0.m12278a(c2568e5, (Object) null, defaultSharedPreferences))) {
            this.f25767t0 = true;
            m14704r0.m12284b(c2568e5, Boolean.toString(true), defaultSharedPreferences);
        } else {
            m14704r0.m12284b(c2568e5, Boolean.toString(false), defaultSharedPreferences);
        }
        C2568e5 c2568e52 = C2568e5.f24010d;
        if (((Boolean) m14704r0.m12277a(c2568e52, Boolean.FALSE)).booleanValue()) {
            if (C2803p.m15039a()) {
                m14635Q.m15050a("AppLovinSdk", "Initializing SDK for non-maiden launch");
            }
            this.f25769u0 = true;
        } else {
            if (C2803p.m15039a()) {
                m14635Q.m15050a("AppLovinSdk", "Initializing SDK for maiden launch");
            }
            m14704r0.m12283b(c2568e52, Boolean.TRUE);
            m14704r0.m12283b(C2568e5.f24026t, Boolean.valueOf(m14717y.m15416j()));
        }
        C2568e5 c2568e53 = C2568e5.f24011e;
        this.f25738f = ((Long) m14704r0.m12277a(c2568e53, 0L)).longValue() + 1;
        m14704r0().m12283b(c2568e53, Long.valueOf(this.f25738f));
        C2568e5 c2568e54 = C2568e5.f24012f;
        this.f25740g = (Long) m14704r0.m12277a(c2568e54, null);
        m14704r0().m12283b(c2568e54, Long.valueOf(f25694H0));
        C2568e5 c2568e55 = C2568e5.f24013g;
        String str3 = (String) m14704r0.m12277a(c2568e55, null);
        if (StringUtils.isValidString(str3)) {
            if (AppLovinSdk.VERSION_CODE > AbstractC2817t7.m15230g(str3)) {
                m14704r0.m12283b(c2568e55, AppLovinSdk.VERSION);
            }
        } else {
            m14704r0.m12283b(c2568e55, AppLovinSdk.VERSION);
        }
        m14716x0().m12568d(C2595h2.f24296e, CollectionUtils.map(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "isInitProviderContextSet=" + f25693G0));
    }

    /* renamed from: H0 */
    public static boolean m14561H0() {
        return f25695I0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public /* synthetic */ void m14562K0() {
        if (m14706s0().m12652f()) {
            return;
        }
        m14635Q();
        if (C2803p.m15039a()) {
            m14635Q().m15050a("AppLovinSdk", "Timing out adapters init...");
        }
        m14706s0().m12653g();
        m14672b(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public /* synthetic */ void m14563L0() {
        C2609i6 m14706s0 = m14706s0();
        int i = this.f25771v0 + 1;
        this.f25771v0 = i;
        m14706s0.m12642a((AbstractRunnableC2695n5) new C2862y5(i, this, new c()), C2609i6.b.CORE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public /* synthetic */ void m14564M0() {
        if (m14625I0()) {
            AbstractC2702o2.m13548b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public /* synthetic */ void m14565N0() {
        synchronized (this.f25755n0) {
            try {
                boolean m14036a = AbstractC2747s0.m14036a(m14609p());
                if (!m14625I0()) {
                    m14635Q();
                    if (C2803p.m15039a()) {
                        m14635Q().m15050a("AppLovinSdk", "non-MAX mediation detected, mediation provider is: " + m14647X());
                    }
                }
                if (!((Boolean) m14652a(C2548c5.f23740m3)).booleanValue() || m14036a) {
                    m14641T0();
                }
                if (((Boolean) m14652a(C2548c5.f23731l3)).booleanValue() && !m14036a) {
                    m14635Q();
                    if (C2803p.m15039a()) {
                        m14635Q().m15054d("AppLovinSdk", "SDK initialized with no internet connection - listening for connection");
                    }
                    m14568U0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public void m14566P0() {
        Long l = (Long) m14652a(C2548c5.f23812u3);
        if (l.longValue() >= 0 && this.f25744i.compareAndSet(false, true)) {
            C2651m8.m13050a(l.longValue(), false, this, new RunnableC11882lA2(3, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public void m14567R0() {
        if (!m14625I0()) {
            m14594c("Initializing SDK in non-MAX environment...");
            return;
        }
        if (!this.f25759p0.compareAndSet(false, true)) {
            m14594c("Consent flow is already shown. Initializing SDK in MAX environment...");
        } else if (!m14717y().m15416j()) {
            m14594c("Consent flow is not enabled. Initializing SDK in MAX environment...");
        } else {
            m14717y().m15408a(m14714w0(), new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U0 */
    public void m14568U0() {
        C2557d4 m14680e0 = m14680e0();
        m14680e0.m12098a(new d(m14680e0));
    }

    /* renamed from: Y */
    private Map m14569Y() {
        try {
            return JsonUtils.toStringMap(new JSONObject((String) m14652a(C2548c5.f23786r4)));
        } catch (JSONException unused) {
            return Collections.EMPTY_MAP;
        }
    }

    /* renamed from: o */
    public static long m14608o() {
        return f25694H0;
    }

    /* renamed from: p */
    public static Context m14609p() {
        return f25692F0;
    }

    /* renamed from: A */
    public C2584g1 m14610A() {
        Object obj = this.f25722U.get();
        if (obj == null) {
            synchronized (this.f25722U) {
                try {
                    obj = this.f25722U.get();
                    if (obj == null) {
                        obj = new C2584g1(this);
                        this.f25722U.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25722U) {
            obj = null;
        }
        return (C2584g1) obj;
    }

    /* renamed from: A0 */
    public AppLovinSdk m14611A0() {
        return this.f25760q;
    }

    /* renamed from: B */
    public C2783m m14612B() {
        Object obj = this.f25698A.get();
        if (obj == null) {
            synchronized (this.f25698A) {
                try {
                    obj = this.f25698A.get();
                    if (obj == null) {
                        obj = new C2783m(this);
                        this.f25698A.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25698A) {
            obj = null;
        }
        return (C2783m) obj;
    }

    /* renamed from: B0 */
    public boolean m14613B0() {
        return this.f25769u0;
    }

    /* renamed from: C */
    public C2624k1 m14614C() {
        Object obj = this.f25704D.get();
        if (obj == null) {
            synchronized (this.f25704D) {
                try {
                    obj = this.f25704D.get();
                    if (obj == null) {
                        obj = new C2624k1(this);
                        this.f25704D.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25704D) {
            obj = null;
        }
        return (C2624k1) obj;
    }

    /* renamed from: D */
    public String m14615D() {
        return this.f25773w0;
    }

    /* renamed from: D0 */
    public boolean m14616D0() {
        boolean z;
        synchronized (this.f25755n0) {
            z = this.f25765s0;
        }
        return z;
    }

    /* renamed from: E */
    public C2748s1 m14617E() {
        return this.f25768u;
    }

    /* renamed from: E0 */
    public boolean m14618E0() {
        return this.f25767t0;
    }

    /* renamed from: F */
    public String m14619F() {
        return m14718y0().m14132d();
    }

    /* renamed from: F0 */
    public boolean m14620F0() {
        boolean z;
        synchronized (this.f25777y0) {
            z = this.f25775x0 != null;
        }
        return z;
    }

    /* renamed from: G */
    public EventServiceImpl m14621G() {
        Object obj = this.f25756o.get();
        if (obj == null) {
            synchronized (this.f25756o) {
                try {
                    obj = this.f25756o.get();
                    if (obj == null) {
                        obj = new EventServiceImpl(this);
                        this.f25756o.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25756o) {
            obj = null;
        }
        return (EventServiceImpl) obj;
    }

    /* renamed from: G0 */
    public boolean m14622G0() {
        boolean z;
        synchronized (this.f25755n0) {
            z = this.f25763r0;
        }
        return z;
    }

    /* renamed from: H */
    public C2831v1 m14623H() {
        Object obj = this.f25749k0.get();
        if (obj == null) {
            synchronized (this.f25749k0) {
                try {
                    obj = this.f25749k0.get();
                    if (obj == null) {
                        obj = new C2831v1(this);
                        this.f25749k0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25749k0) {
            obj = null;
        }
        return (C2831v1) obj;
    }

    /* renamed from: I */
    public C2784n m14624I() {
        Object obj = this.f25708G.get();
        if (obj == null) {
            synchronized (this.f25708G) {
                try {
                    obj = this.f25708G.get();
                    if (obj == null) {
                        obj = new C2784n(this);
                        this.f25708G.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25708G) {
            obj = null;
        }
        return (C2784n) obj;
    }

    /* renamed from: I0 */
    public boolean m14625I0() {
        return StringUtils.containsIgnoreCase(m14647X(), AppLovinMediationProvider.MAX);
    }

    /* renamed from: J */
    public C2802o m14626J() {
        Object obj = this.f25710I.get();
        if (obj == null) {
            synchronized (this.f25710I) {
                try {
                    obj = this.f25710I.get();
                    if (obj == null) {
                        obj = new C2802o(this);
                        this.f25710I.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25710I) {
            obj = null;
        }
        return (C2802o) obj;
    }

    /* renamed from: J0 */
    public boolean m14627J0() {
        return AbstractC2817t7.m15187a("com.unity3d.player.UnityPlayerActivity");
    }

    /* renamed from: K */
    public Activity m14628K() {
        WeakReference weakReference;
        if (!((Boolean) m14652a(C2548c5.f23475G4)).booleanValue() || (weakReference = this.f25732c) == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    /* renamed from: L */
    public AppLovinSdkInitializationConfiguration m14629L() {
        return this.f25775x0;
    }

    /* renamed from: M */
    public long m14630M() {
        return this.f25734d;
    }

    /* renamed from: N */
    public Long m14631N() {
        return this.f25740g;
    }

    /* renamed from: O */
    public long m14632O() {
        return this.f25738f;
    }

    /* renamed from: O0 */
    public void m14633O0() {
        m14672b(false);
    }

    /* renamed from: P */
    public C2749s2 m14634P() {
        Object obj = this.f25726Y.get();
        if (obj == null) {
            synchronized (this.f25726Y) {
                try {
                    obj = this.f25726Y.get();
                    if (obj == null) {
                        obj = new C2749s2(this);
                        this.f25726Y.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25726Y) {
            obj = null;
        }
        return (C2749s2) obj;
    }

    /* renamed from: Q */
    public C2803p m14635Q() {
        return this.f25762r;
    }

    /* renamed from: Q0 */
    public void m14636Q0() {
        if (StringUtils.isValidString(this.f25750l)) {
            return;
        }
        this.f25750l = AppLovinMediationProvider.MAX;
    }

    /* renamed from: R */
    public C2556d3 m14637R() {
        return this.f25766t;
    }

    /* renamed from: S */
    public C2676d m14638S() {
        Object obj = this.f25745i0.get();
        if (obj == null) {
            synchronized (this.f25745i0) {
                try {
                    obj = this.f25745i0.get();
                    if (obj == null) {
                        obj = new C2676d(this);
                        this.f25745i0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25745i0) {
            obj = null;
        }
        return (C2676d) obj;
    }

    /* renamed from: S0 */
    public void m14639S0() {
        m14709u().m14546a();
    }

    /* renamed from: T */
    public C2680e m14640T() {
        return this.f25747j0;
    }

    /* renamed from: T0 */
    public void m14641T0() {
        synchronized (this.f25755n0) {
            this.f25763r0 = true;
            m14706s0().m12654h();
            m14597d();
        }
    }

    /* renamed from: U */
    public C2681f m14642U() {
        Object obj = this.f25735d0.get();
        if (obj == null) {
            synchronized (this.f25735d0) {
                try {
                    obj = this.f25735d0.get();
                    if (obj == null) {
                        obj = new C2681f(this);
                        this.f25735d0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25735d0) {
            obj = null;
        }
        return (C2681f) obj;
    }

    /* renamed from: V */
    public C2682g m14643V() {
        Object obj = this.f25733c0.get();
        if (obj == null) {
            synchronized (this.f25733c0) {
                try {
                    obj = this.f25733c0.get();
                    if (obj == null) {
                        obj = new C2682g(this);
                        this.f25733c0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25733c0) {
            obj = null;
        }
        return (C2682g) obj;
    }

    /* renamed from: V0 */
    public void m14644V0() {
        C2803p.m15046h("AppLovinSdk", "Resetting SDK state...");
        m14702q0().m12106a();
        m14702q0().m12112e();
        if (this.f25757o0.compareAndSet(true, false)) {
            m14641T0();
        } else {
            this.f25757o0.set(true);
        }
    }

    /* renamed from: W */
    public C2813t3 m14645W() {
        Object obj = this.f25741g0.get();
        if (obj == null) {
            synchronized (this.f25741g0) {
                try {
                    obj = this.f25741g0.get();
                    if (obj == null) {
                        obj = new C2813t3(this);
                        this.f25741g0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25741g0) {
            obj = null;
        }
        return (C2813t3) obj;
    }

    /* renamed from: W0 */
    public void m14646W0() {
        if (StringUtils.isValidString(this.f25773w0)) {
            return;
        }
        this.f25773w0 = AppLovinMediationProvider.MAX;
        m14635Q();
        if (C2803p.m15039a()) {
            m14635Q().m15050a("AppLovinSdk", "Detected mediation provider: MAX");
        }
    }

    /* renamed from: X */
    public String m14647X() {
        return this.f25750l;
    }

    /* renamed from: X0 */
    public void m14648X0() {
        m14719z().m12228n();
    }

    /* renamed from: Y0 */
    public void m14649Y0() {
        m14663a((Map) null);
    }

    /* renamed from: Z */
    public MediationServiceImpl m14650Z() {
        Object obj = this.f25737e0.get();
        if (obj == null) {
            synchronized (this.f25737e0) {
                try {
                    obj = this.f25737e0.get();
                    if (obj == null) {
                        obj = new MediationServiceImpl(this);
                        this.f25737e0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25737e0) {
            obj = null;
        }
        return (MediationServiceImpl) obj;
    }

    /* renamed from: Z0 */
    public void m14651Z0() {
        if (AppLovinMediationProvider.ADMOB.equalsIgnoreCase(this.f25750l) && ((Boolean) m14652a(C2548c5.f23586U3)).booleanValue()) {
            String str = (String) m14652a(C2548c5.f23578T3);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            String str2 = AppLovinSdk.VERSION;
            sb.append(str2);
            sb.append(".");
            if (str.startsWith(sb.toString())) {
                return;
            }
            String m4594k = AbstractC0804Lz.m4594k("Mismatched AdMob adapter (", str, ") and AppLovin SDK (", str2, ") versions detected, which may cause compatibility issues.");
            C2803p.m15046h("AppLovinSdk", m4594k);
            AppLovinSdkUtils.runOnUiThread(true, new RunnableC6909J0(20, this, m4594k));
        }
    }

    /* renamed from: a0 */
    public C2860y3 m14667a0() {
        Object obj = this.f25778z.get();
        if (obj == null) {
            synchronized (this.f25778z) {
                try {
                    obj = this.f25778z.get();
                    if (obj == null) {
                        obj = new C2860y3(this);
                        this.f25778z.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25778z) {
            obj = null;
        }
        return (C2860y3) obj;
    }

    /* renamed from: b0 */
    public C2869z3 m14673b0() {
        Object obj = this.f25739f0.get();
        if (obj == null) {
            synchronized (this.f25739f0) {
                try {
                    obj = this.f25739f0.get();
                    if (obj == null) {
                        obj = new C2869z3();
                        this.f25739f0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25739f0) {
            obj = null;
        }
        return (C2869z3) obj;
    }

    /* renamed from: c0 */
    public C2804q m14677c0() {
        Object obj = this.f25743h0.get();
        if (obj == null) {
            synchronized (this.f25743h0) {
                try {
                    obj = this.f25743h0.get();
                    if (obj == null) {
                        obj = new C2804q(this);
                        this.f25743h0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25743h0) {
            obj = null;
        }
        return (C2804q) obj;
    }

    /* renamed from: d0 */
    public AppLovinNativeAdService m14678d0() {
        Object obj = this.f25754n.get();
        if (obj == null) {
            synchronized (this.f25754n) {
                try {
                    obj = this.f25754n.get();
                    if (obj == null) {
                        obj = new AppLovinNativeAdService(this);
                        this.f25754n.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25754n) {
            obj = null;
        }
        return (AppLovinNativeAdService) obj;
    }

    /* renamed from: e0 */
    public C2557d4 m14680e0() {
        Object obj = this.f25714M.get();
        if (obj == null) {
            synchronized (this.f25714M) {
                try {
                    obj = this.f25714M.get();
                    if (obj == null) {
                        obj = new C2557d4(m14609p());
                        this.f25714M.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25714M) {
            obj = null;
        }
        return (C2557d4) obj;
    }

    /* renamed from: f0 */
    public C2597h4 m14682f0() {
        Object obj = this.f25725X.get();
        if (obj == null) {
            synchronized (this.f25725X) {
                try {
                    obj = this.f25725X.get();
                    if (obj == null) {
                        obj = new C2597h4(this);
                        this.f25725X.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25725X) {
            obj = null;
        }
        return (C2597h4) obj;
    }

    /* renamed from: g0 */
    public C2704o4 m14684g0() {
        Object obj = this.f25721T.get();
        if (obj == null) {
            synchronized (this.f25721T) {
                try {
                    obj = this.f25721T.get();
                    if (obj == null) {
                        obj = new C2704o4(this);
                        this.f25721T.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25721T) {
            obj = null;
        }
        return (C2704o4) obj;
    }

    /* renamed from: h0 */
    public C2798b m14686h0() {
        Object obj = this.f25729a0.get();
        if (obj == null) {
            synchronized (this.f25729a0) {
                try {
                    obj = this.f25729a0.get();
                    if (obj == null) {
                        obj = new C2798b(this);
                        this.f25729a0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25729a0) {
            obj = null;
        }
        return (C2798b) obj;
    }

    /* renamed from: i0 */
    public PostbackServiceImpl m14688i0() {
        Object obj = this.f25727Z.get();
        if (obj == null) {
            synchronized (this.f25727Z) {
                try {
                    obj = this.f25727Z.get();
                    if (obj == null) {
                        obj = new PostbackServiceImpl(this);
                        this.f25727Z.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25727Z) {
            obj = null;
        }
        return (PostbackServiceImpl) obj;
    }

    /* renamed from: j0 */
    public String m14690j0() {
        return m14718y0().m14126a();
    }

    /* renamed from: k0 */
    public String m14692k0() {
        return this.f25728a;
    }

    /* renamed from: l0 */
    public MaxSegmentCollectionImpl m14694l0() {
        return (MaxSegmentCollectionImpl) this.f25748k;
    }

    /* renamed from: m0 */
    public Map m14696m0() {
        MaxSegmentCollectionImpl m14694l0 = m14694l0();
        if (m14694l0 == null) {
            return null;
        }
        return m14694l0.getJsonData();
    }

    /* renamed from: n0 */
    public C2538b5 m14698n0() {
        Object obj = this.f25716O.get();
        if (obj == null) {
            synchronized (this.f25716O) {
                try {
                    obj = this.f25716O.get();
                    if (obj == null) {
                        obj = new C2538b5(this);
                        this.f25716O.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25716O) {
            obj = null;
        }
        return (C2538b5) obj;
    }

    /* renamed from: o0 */
    public SessionTracker m14699o0() {
        Object obj = this.f25709H.get();
        if (obj == null) {
            synchronized (this.f25709H) {
                try {
                    obj = this.f25709H.get();
                    if (obj == null) {
                        obj = new SessionTracker(this);
                        this.f25709H.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25709H) {
            obj = null;
        }
        return (SessionTracker) obj;
    }

    /* renamed from: p0 */
    public AppLovinSdkSettings m14700p0() {
        return this.f25746j;
    }

    /* renamed from: q */
    public C2780j m14701q() {
        Object obj = this.f25717P.get();
        if (obj == null) {
            synchronized (this.f25717P) {
                try {
                    obj = this.f25717P.get();
                    if (obj == null) {
                        obj = new C2780j(this);
                        this.f25717P.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25717P) {
            obj = null;
        }
        return (C2780j) obj;
    }

    /* renamed from: q0 */
    public C2558d5 m14702q0() {
        Object obj = this.f25774x.get();
        if (obj == null) {
            synchronized (this.f25774x) {
                try {
                    obj = this.f25774x.get();
                    if (obj == null) {
                        obj = new C2558d5(this);
                        this.f25774x.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25774x) {
            obj = null;
        }
        return (C2558d5) obj;
    }

    /* renamed from: r */
    public String m14703r() {
        return this.f25730b;
    }

    /* renamed from: r0 */
    public C2578f5 m14704r0() {
        Object obj = this.f25700B.get();
        if (obj == null) {
            synchronized (this.f25700B) {
                try {
                    obj = this.f25700B.get();
                    if (obj == null) {
                        obj = new C2578f5(this);
                        this.f25700B.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25700B) {
            obj = null;
        }
        return (C2578f5) obj;
    }

    /* renamed from: s */
    public String m14705s() {
        return m14718y0().m14128b();
    }

    /* renamed from: s0 */
    public C2609i6 m14706s0() {
        Object obj = this.f25772w.get();
        if (obj == null) {
            synchronized (this.f25772w) {
                try {
                    obj = this.f25772w.get();
                    if (obj == null) {
                        obj = new C2609i6(this);
                        this.f25772w.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25772w) {
            obj = null;
        }
        return (C2609i6) obj;
    }

    /* renamed from: t */
    public CmpServiceImpl m14707t() {
        Object obj = this.f25758p.get();
        if (obj == null) {
            synchronized (this.f25758p) {
                try {
                    obj = this.f25758p.get();
                    if (obj == null) {
                        obj = new CmpServiceImpl(this);
                        this.f25758p.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25758p) {
            obj = null;
        }
        return (CmpServiceImpl) obj;
    }

    /* renamed from: t0 */
    public SharedPreferencesOnSharedPreferenceChangeListenerC2580f7 m14708t0() {
        Object obj = this.f25719R.get();
        if (obj == null) {
            synchronized (this.f25719R) {
                try {
                    obj = this.f25719R.get();
                    if (obj == null) {
                        obj = new SharedPreferencesOnSharedPreferenceChangeListenerC2580f7(this);
                        this.f25719R.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25719R) {
            obj = null;
        }
        return (SharedPreferencesOnSharedPreferenceChangeListenerC2580f7) obj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CoreSdk{sdkKey='");
        sb.append(this.f25728a);
        sb.append("', enabled=");
        sb.append(this.f25765s0);
        sb.append(", isFirstSession=");
        return GD0.m2532n(sb, this.f25767t0, '}');
    }

    /* renamed from: u */
    public C2781k m14709u() {
        Object obj = this.f25715N.get();
        if (obj == null) {
            synchronized (this.f25715N) {
                try {
                    obj = this.f25715N.get();
                    if (obj == null) {
                        obj = new C2781k(this);
                        this.f25715N.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25715N) {
            obj = null;
        }
        return (C2781k) obj;
    }

    /* renamed from: u0 */
    public C2640l7 m14710u0() {
        Object obj = this.f25751l0.get();
        if (obj == null) {
            synchronized (this.f25751l0) {
                try {
                    obj = this.f25751l0.get();
                    if (obj == null) {
                        obj = new C2640l7(this);
                        this.f25751l0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25751l0) {
            obj = null;
        }
        return (C2640l7) obj;
    }

    /* renamed from: v */
    public String m14711v() {
        return m14718y0().m14130c();
    }

    /* renamed from: v0 */
    public long m14712v0() {
        if (this.f25742h == 0) {
            return -1L;
        }
        return System.currentTimeMillis() - this.f25742h;
    }

    /* renamed from: w */
    public SdkConfigurationImpl m14713w() {
        return this.f25779z0;
    }

    /* renamed from: w0 */
    public Activity m14714w0() {
        Activity m11864b = m14570a(m14609p()).m11864b();
        return m11864b != null ? m11864b : m14628K();
    }

    /* renamed from: x */
    public C2737r0 m14715x() {
        Object obj = this.f25776y.get();
        if (obj == null) {
            synchronized (this.f25776y) {
                try {
                    obj = this.f25776y.get();
                    if (obj == null) {
                        obj = new C2737r0(this);
                        this.f25776y.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25776y) {
            obj = null;
        }
        return (C2737r0) obj;
    }

    /* renamed from: x0 */
    public C2744r7 m14716x0() {
        return this.f25770v;
    }

    /* renamed from: y */
    public C2830v0 m14717y() {
        Object obj = this.f25718Q.get();
        if (obj == null) {
            synchronized (this.f25718Q) {
                try {
                    obj = this.f25718Q.get();
                    if (obj == null) {
                        obj = new C2830v0(this);
                        this.f25718Q.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25718Q) {
            obj = null;
        }
        return (C2830v0) obj;
    }

    /* renamed from: y0 */
    public C2754s7 m14718y0() {
        Object obj = this.f25702C.get();
        if (obj == null) {
            synchronized (this.f25702C) {
                try {
                    obj = this.f25702C.get();
                    if (obj == null) {
                        obj = new C2754s7(this);
                        this.f25702C.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25702C) {
            obj = null;
        }
        return (C2754s7) obj;
    }

    /* renamed from: z */
    public C2574f1 m14719z() {
        Object obj = this.f25720S.get();
        if (obj == null) {
            synchronized (this.f25720S) {
                try {
                    obj = this.f25720S.get();
                    if (obj == null) {
                        obj = new C2574f1(this);
                        this.f25720S.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25720S) {
            obj = null;
        }
        return (C2574f1) obj;
    }

    /* renamed from: z0 */
    public C2735q8 m14720z0() {
        Object obj = this.f25713L.get();
        if (obj == null) {
            synchronized (this.f25713L) {
                try {
                    obj = this.f25713L.get();
                    if (obj == null) {
                        obj = new C2735q8(this);
                        this.f25713L.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25713L) {
            obj = null;
        }
        return (C2735q8) obj;
    }

    /* renamed from: d */
    private void m14597d() {
        C2609i6 m14706s0 = m14706s0();
        int i = this.f25771v0 + 1;
        this.f25771v0 = i;
        m14706s0.m12642a((AbstractRunnableC2695n5) new C2862y5(i, this, new a()), C2609i6.b.CORE);
    }

    /* renamed from: e */
    public C2542c m14679e() {
        return m14570a(f25692F0);
    }

    /* renamed from: f */
    public C2768a m14681f() {
        Object obj = this.f25707F.get();
        if (obj == null) {
            synchronized (this.f25707F) {
                try {
                    obj = this.f25707F.get();
                    if (obj == null) {
                        obj = new C2768a(this);
                        this.f25707F.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25707F) {
            obj = null;
        }
        return (C2768a) obj;
    }

    /* renamed from: g */
    public C2572f m14683g() {
        return this.f25764s;
    }

    /* renamed from: h */
    public C2773c m14685h() {
        Object obj = this.f25712K.get();
        if (obj == null) {
            synchronized (this.f25712K) {
                try {
                    obj = this.f25712K.get();
                    if (obj == null) {
                        obj = new C2773c(this);
                        this.f25712K.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25712K) {
            obj = null;
        }
        return (C2773c) obj;
    }

    /* renamed from: i */
    public C2775e m14687i() {
        Object obj = this.f25723V.get();
        if (obj == null) {
            synchronized (this.f25723V) {
                try {
                    obj = this.f25723V.get();
                    if (obj == null) {
                        obj = new C2775e(this);
                        this.f25723V.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25723V) {
            obj = null;
        }
        return (C2775e) obj;
    }

    /* renamed from: j */
    public C2776f m14689j() {
        Object obj = this.f25706E.get();
        if (obj == null) {
            synchronized (this.f25706E) {
                try {
                    obj = this.f25706E.get();
                    if (obj == null) {
                        obj = new C2776f(this);
                        this.f25706E.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25706E) {
            obj = null;
        }
        return (C2776f) obj;
    }

    /* renamed from: k */
    public C2612j m14691k() {
        Object obj = this.f25731b0.get();
        if (obj == null) {
            synchronized (this.f25731b0) {
                try {
                    obj = this.f25731b0.get();
                    if (obj == null) {
                        obj = new C2612j(this);
                        this.f25731b0.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25731b0) {
            obj = null;
        }
        return (C2612j) obj;
    }

    /* renamed from: l */
    public AppLovinAdServiceImpl m14693l() {
        Object obj = this.f25752m.get();
        if (obj == null) {
            synchronized (this.f25752m) {
                try {
                    obj = this.f25752m.get();
                    if (obj == null) {
                        obj = new AppLovinAdServiceImpl(this);
                        this.f25752m.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25752m) {
            obj = null;
        }
        return (AppLovinAdServiceImpl) obj;
    }

    /* renamed from: m */
    public C2778h m14695m() {
        Object obj = this.f25711J.get();
        if (obj == null) {
            synchronized (this.f25711J) {
                try {
                    obj = this.f25711J.get();
                    if (obj == null) {
                        obj = new C2778h();
                        this.f25711J.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25711J) {
            obj = null;
        }
        return (C2778h) obj;
    }

    /* renamed from: n */
    public C2779i m14697n() {
        Object obj = this.f25724W.get();
        if (obj == null) {
            synchronized (this.f25724W) {
                try {
                    obj = this.f25724W.get();
                    if (obj == null) {
                        obj = new C2779i(this);
                        this.f25724W.set(obj);
                    }
                } finally {
                }
            }
        }
        if (obj == this.f25724W) {
            obj = null;
        }
        return (C2779i) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m14595c(JSONObject jSONObject) {
        if (JsonUtils.isValid(jSONObject)) {
            this.f25742h = System.currentTimeMillis();
            AbstractC2747s0.m14043c(jSONObject, this);
            AbstractC2747s0.m14041b(jSONObject, this);
            AbstractC2747s0.m14032a(jSONObject, this);
            AbstractC2713p3.m13693f(jSONObject, this);
            AbstractC2713p3.m13691d(jSONObject, this);
            AbstractC2713p3.m13692e(jSONObject, this);
            AbstractC2713p3.m13694g(jSONObject, this);
        }
    }

    /* renamed from: b */
    public static void m14585b(Context context) {
        if (context == null) {
            return;
        }
        f25692F0 = context.getApplicationContext();
        f25693G0 = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void m14583a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration) {
        m14560C0();
        this.f25746j.attachAppLovinSdk(this);
        String pluginVersion = appLovinSdkInitializationConfiguration.getPluginVersion();
        if (pluginVersion != null) {
            C2803p.m15045g("AppLovinSdk", "Setting plugin version: ".concat(pluginVersion));
            m14702q0().m12107a(C2548c5.f23578T3, pluginVersion);
        }
        if (appLovinSdkInitializationConfiguration.isExceptionHandlerEnabled() && ((Boolean) m14652a(C2548c5.f23790s)).booleanValue()) {
            AppLovinExceptionHandler.shared().addSdk(this);
            AppLovinExceptionHandler.shared().enable();
        }
        C2609i6 m14706s0 = m14706s0();
        AbstractRunnableC2695n5 abstractRunnableC2695n5 = this.f25703C0;
        C2609i6.b bVar = C2609i6.b.CORE;
        m14706s0.m12642a(abstractRunnableC2695n5, bVar);
        m14706s0().m12642a(this.f25705D0, bVar);
    }

    /* renamed from: a */
    public void m14660a(AppLovinSdk appLovinSdk) {
        this.f25760q = appLovinSdk;
    }

    /* renamed from: a */
    public static String m14575a(String str) {
        return m14576a(str, (List) null);
    }

    /* renamed from: a */
    public static String m14573a(int i) {
        return m14574a(i, (List) null);
    }

    /* renamed from: a */
    public static String m14576a(String str, List list) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Context m14609p = m14609p();
        return m14574a(m14609p.getResources().getIdentifier(str, "string", m14609p.getPackageName()), list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m14594c(String str) {
        m14635Q();
        if (C2803p.m15039a()) {
            m14635Q().m15050a("AppLovinSdk", str);
        }
        m14706s0().m12641a(new C2599h6(this));
    }

    /* renamed from: a */
    public static String m14574a(int i, List list) {
        String string = m14609p().getResources().getString(i);
        return list != null ? String.format(string, list.toArray()) : string;
    }

    /* renamed from: c */
    public void m14675c() {
        synchronized (this.f25755n0) {
            try {
                if (!this.f25763r0 && !this.f25765s0) {
                    m14641T0();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m14590b(JSONObject jSONObject) {
        Iterator it = JsonUtils.getList(jSONObject, "error_messages", Collections.EMPTY_LIST).iterator();
        while (it.hasNext()) {
            C2803p.m15046h("AppLovinSdk", (String) it.next());
        }
    }

    /* renamed from: a */
    public static C2542c m14570a(Context context) {
        if (f25696J0 == null) {
            synchronized (f25697K0) {
                try {
                    if (f25696J0 == null) {
                        f25696J0 = new C2542c(context);
                    }
                } finally {
                }
            }
        }
        return f25696J0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14589b(String str) {
        if (!AbstractC2817t7.m15214c(this)) {
            HashMap hashMap = new HashMap();
            hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, AppLovinMediationProvider.ADMOB);
            hashMap.put("error_message", str);
            m14617E().m12564a(C2595h2.f24298e1, "adapterVersionMismatch", hashMap);
            return;
        }
        throw new IllegalStateException(str);
    }

    /* renamed from: c */
    public List m14674c(C2548c5 c2548c5) {
        return m14702q0().m12110c(c2548c5);
    }

    /* renamed from: c */
    public void m14676c(C2568e5 c2568e5) {
        m14704r0().m12282b(c2568e5);
    }

    /* renamed from: a */
    public void m14661a(AppLovinSdkInitializationConfiguration appLovinSdkInitializationConfiguration, AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        synchronized (this.f25777y0) {
            try {
                if (this.f25775x0 != null) {
                    C2803p.m15046h("AppLovinSdk", "AppLovin SDK already initialized with configuration: " + this.f25775x0 + ". Ignoring the provided initialization configuration.");
                    if (!m14616D0() || sdkInitializationListener == null) {
                        return;
                    }
                    AppLovinSdkUtils.runOnUiThread(new RunnableC11719kA2(this, sdkInitializationListener, 0));
                    return;
                }
                this.f25736e = System.currentTimeMillis();
                this.f25775x0 = appLovinSdkInitializationConfiguration;
                this.f25699A0 = sdkInitializationListener;
                if (C2803p.m15039a()) {
                    C2803p c2803p = this.f25762r;
                    StringBuilder sb = new StringBuilder("Initializing with configuration: ");
                    sb.append(this.f25775x0);
                    sb.append(", listener: ");
                    sb.append(this.f25699A0 != null ? "configured" : "none");
                    c2803p.m15050a("AppLovinSdk", sb.toString());
                }
                this.f25728a = appLovinSdkInitializationConfiguration.getSdkKey();
                this.f25730b = appLovinSdkInitializationConfiguration.getAxonEventKey();
                this.f25750l = appLovinSdkInitializationConfiguration.getMediationProvider();
                this.f25748k = appLovinSdkInitializationConfiguration.getSegmentCollection();
                AbstractC2817t7.m15172a((Runnable) new RunnableC6909J0(21, this, appLovinSdkInitializationConfiguration));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public void m14672b(boolean z) {
        AppLovinSdk.SdkInitializationListener sdkInitializationListener;
        if (m14717y().m15415i() || (sdkInitializationListener = this.f25699A0) == null) {
            return;
        }
        if (m14616D0()) {
            this.f25699A0 = null;
            this.f25701B0 = null;
            m14642U().m13365a(MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS);
        } else {
            if (this.f25701B0 == sdkInitializationListener) {
                return;
            }
            m14642U().m13365a(MaxAdapter.InitializationStatus.INITIALIZED_FAILURE);
            if (((Boolean) m14652a(C2548c5.f23763p)).booleanValue()) {
                this.f25699A0 = null;
            } else {
                this.f25701B0 = sdkInitializationListener;
            }
        }
        JSONObject jSONObject = new JSONObject();
        JsonUtils.putBoolean(jSONObject, "enabled", m14616D0());
        JsonUtils.putBoolean(jSONObject, "timeout", z);
        JsonUtils.putBoolean(jSONObject, "consent_flow_shown", this.f25761q0.get());
        long currentTimeMillis = System.currentTimeMillis() - this.f25736e;
        HashMap hashMap = new HashMap();
        hashMap.put("duration_ms", String.valueOf(currentTimeMillis));
        hashMap.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, jSONObject.toString());
        this.f25770v.m12568d(C2595h2.f24317l, hashMap);
        AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC11719kA2(this, sdkInitializationListener, 1), Math.max(0L, ((Long) m14652a(C2548c5.f23772q)).longValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m14582a(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        sdkInitializationListener.onSdkInitialized(this.f25779z0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public List m14578a(JSONObject jSONObject) {
        List asList = Arrays.asList(JsonUtils.getString(jSONObject, "eaf", "").split(","));
        ArrayList arrayList = new ArrayList(asList.size());
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            MaxAdFormat formatFromString = MaxAdFormat.formatFromString((String) it.next());
            if (formatFromString != null) {
                arrayList.add(formatFromString);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m14587b(AppLovinSdk.SdkInitializationListener sdkInitializationListener) {
        m14635Q();
        if (C2803p.m15039a()) {
            m14635Q().m15050a("AppLovinSdk", "Calling back publisher's initialization completion handler...");
        }
        sdkInitializationListener.onSdkInitialized(this.f25779z0);
    }

    /* renamed from: a */
    public void m14664a(boolean z) {
        synchronized (this.f25755n0) {
            this.f25763r0 = false;
            this.f25765s0 = z;
        }
        if (z) {
            List m11537a = AbstractC2501a4.m11537a(this);
            if (m11537a.isEmpty()) {
                m14706s0().m12653g();
                m14633O0();
                return;
            }
            Long l = (Long) m14652a(AbstractC2833v3.f26145A7);
            C2854x6 c2854x6 = new C2854x6(this, true, "timeoutInitAdapters", new RunnableC11882lA2(2, this));
            m14635Q();
            if (C2803p.m15039a()) {
                m14635Q().m15050a("AppLovinSdk", "Waiting for required adapters to init: " + m11537a + " - timing out in " + l + "ms...");
            }
            m14706s0().m12644a(c2854x6, C2609i6.b.TIMEOUT, l.longValue(), true);
        }
    }

    /* renamed from: b */
    public List m14670b(C2548c5 c2548c5) {
        return m14702q0().m12109b(c2548c5);
    }

    /* renamed from: b */
    public void m14671b(C2568e5 c2568e5, Object obj) {
        m14704r0().m12283b(c2568e5, obj);
    }

    /* renamed from: b */
    public Object m14668b(C2568e5 c2568e5) {
        return m14704r0().m12276a(c2568e5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x006d, code lost:
    
        r12 = r4.entrySet().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (r12.hasNext() == false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007b, code lost:
    
        r13 = (java.util.Map.Entry) r12.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        if (r11.startsWith((java.lang.String) r13.getKey()) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        r15.f25773w0 = (java.lang.String) r13.getValue();
        m14635Q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x009c, code lost:
    
        if (com.applovin.impl.sdk.C2803p.m15039a() == false) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        m14635Q().m15050a("AppLovinSdk", "Detected mediation provider: " + r15.f25773w0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b8, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00bd, code lost:
    
        if (r6.booleanValue() == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bf, code lost:
    
        r2.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c2, code lost:
    
        r8 = java.lang.Integer.valueOf(r8.intValue() - 1);
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String m14669b() {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.sdk.C2782l.m14669b():java.lang.String");
    }

    /* renamed from: a */
    public void m14659a(C2703o3 c2703o3) {
        if (m14706s0().m12652f()) {
            return;
        }
        List m11537a = AbstractC2501a4.m11537a(this);
        if (m11537a.size() <= 0 || !m14642U().m13362a().containsAll(m11537a)) {
            return;
        }
        m14635Q();
        if (C2803p.m15039a()) {
            m14635Q().m15050a("AppLovinSdk", "All required adapters initialized");
        }
        m14706s0().m12653g();
        m14633O0();
    }

    /* renamed from: a */
    public boolean m14666a(MaxAdFormat maxAdFormat) {
        List list = this.f25753m0;
        return (list == null || list.size() <= 0 || this.f25753m0.contains(maxAdFormat)) ? false : true;
    }

    /* renamed from: a */
    public void m14656a() {
        String str = (String) m14704r0().m12277a(C2568e5.f24013g, null);
        if (StringUtils.isValidString(str)) {
            if (AppLovinSdk.VERSION_CODE < AbstractC2817t7.m15230g(str)) {
                C2803p.m15046h("AppLovinSdk", AbstractC8432xM.m35722h(new StringBuilder("Current version ("), AppLovinSdk.VERSION, ") is older than earlier installed version (", str, "), which may cause compatibility issues."));
            }
        }
    }

    /* renamed from: a */
    public Object m14652a(C2548c5 c2548c5) {
        return m14702q0().m12105a(c2548c5);
    }

    /* renamed from: a */
    public boolean m14665a(C2548c5 c2548c5, MaxAdFormat maxAdFormat) {
        return m14670b(c2548c5).contains(maxAdFormat);
    }

    /* renamed from: a */
    public void m14663a(Map map) {
        m14645W().m15126a(map);
    }

    /* renamed from: a */
    public void m14658a(Uri uri) {
        m14614C().m12776a(uri);
    }

    /* renamed from: a */
    public void m14662a(String str, Object obj, SharedPreferences.Editor editor) {
        m14704r0().m12280a(str, obj, editor);
    }

    /* renamed from: a */
    public Object m14653a(C2568e5 c2568e5) {
        return m14654a(c2568e5, (Object) null);
    }

    /* renamed from: a */
    public Object m14654a(C2568e5 c2568e5, Object obj) {
        return m14704r0().m12277a(c2568e5, obj);
    }

    /* renamed from: a */
    public Object m14655a(String str, Object obj, Class cls, SharedPreferences sharedPreferences) {
        return C2578f5.m12271a(str, obj, cls, sharedPreferences);
    }

    /* renamed from: a */
    public void m14657a(SharedPreferences sharedPreferences) {
        m14704r0().m12279a(sharedPreferences);
    }
}
