package com.applovin.impl.mediation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2501a4;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2636l3;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2504a7;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2566e3;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2588g5;
import com.applovin.impl.C2589g6;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2598h5;
import com.applovin.impl.C2608i5;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2703o3;
import com.applovin.impl.C2706o6;
import com.applovin.impl.C2816t6;
import com.applovin.impl.C2842w3;
import com.applovin.impl.C2851x3;
import com.applovin.impl.C2852x4;
import com.applovin.impl.EnumC2602i;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.C2778h;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2802o;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRequestListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxAdViewAdListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxMediatedNetworkInfo;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.mediation.MaxReward;
import com.applovin.mediation.MaxRewardedAdListener;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.C5192n4;
import com.safedk.android.analytics.events.BrandSafetyEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;
import p000.AbstractC8323vk;
import p000.C1531X5;
import p000.HN0;
import p000.OY0;
import p000.RunnableC1397V5;
import p000.RunnableC1614YN;
import p000.RunnableC7631ln;
import p000.RunnableC8319vg;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MediationServiceImpl implements AppLovinBroadcastManager.Receiver {

    /* renamed from: a */
    private final C2782l f24832a;

    /* renamed from: b */
    private final C2803p f24833b;

    /* renamed from: c */
    private final C2588g5 f24834c;

    /* renamed from: d */
    private final AtomicReference f24835d = new AtomicReference();

    /* renamed from: com.applovin.impl.mediation.MediationServiceImpl$a */
    public static /* synthetic */ class C2655a {

        /* renamed from: a */
        static final /* synthetic */ int[] f24836a;

        static {
            int[] iArr = new int[MaxAdapter.InitializationStatus.values().length];
            f24836a = iArr;
            try {
                iArr[MaxAdapter.InitializationStatus.DOES_NOT_APPLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f24836a[MaxAdapter.InitializationStatus.INITIALIZED_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f24836a[MaxAdapter.InitializationStatus.INITIALIZED_UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f24836a[MaxAdapter.InitializationStatus.INITIALIZED_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f24836a[MaxAdapter.InitializationStatus.NOT_INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f24836a[MaxAdapter.InitializationStatus.INITIALIZING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.MediationServiceImpl$b */
    public class C2656b implements MaxAdListener, MaxRewardedAdListener, MaxAdViewAdListener, MaxAdRevenueListener, AbstractC2671a.a {

        /* renamed from: a */
        private final AbstractC2546c3 f24837a;

        /* renamed from: b */
        private AbstractC2671a.a f24838b;

        public C2656b(AbstractC2546c3 abstractC2546c3, AbstractC2671a.a aVar) {
            this.f24837a = abstractC2546c3;
            this.f24838b = aVar;
        }

        /* renamed from: b */
        public void m13112b(MaxAd maxAd, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            AbstractC2850x2.m15585b(this.f24838b, maxAd);
        }

        /* renamed from: c */
        public void m13113c(MaxAd maxAd, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            this.f24837a.m11950e0();
            C2803p unused = MediationServiceImpl.this.f24833b;
            if (C2803p.m15039a()) {
                MediationServiceImpl.this.f24833b.m15050a("MediationService", "Scheduling impression for ad via callback...");
            }
            MediationServiceImpl.this.processCallbackAdImpressionPostback(this.f24837a, this.f24838b);
            if (!((Boolean) MediationServiceImpl.this.f24832a.m14652a(AbstractC2833v3.f26162I8)).booleanValue() || this.f24837a.m11961u().compareAndSet(false, true)) {
                MediationServiceImpl.this.f24832a.m14695m().m14509a(this.f24837a, C2778h.c.SHOW);
                MediationServiceImpl.this.f24832a.m14709u().m14557b(this.f24837a, "DID_DISPLAY");
                if (maxAd.getFormat().isFullscreenAd()) {
                    MediationServiceImpl.this.f24832a.m14626J().m15022a(this.f24837a);
                }
                AbstractC2850x2.m15605c(this.f24838b, maxAd);
            }
        }

        /* renamed from: d */
        public void m13114d(MaxAd maxAd, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            AbstractC2850x2.m15615d(this.f24838b, maxAd);
        }

        /* renamed from: e */
        public void m13115e(MaxAd maxAd, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            this.f24837a.m11951f0();
            MediationServiceImpl.this.f24832a.m14695m().m14509a(this.f24837a, C2778h.c.HIDE);
            MediationServiceImpl.this.m13066a(this.f24837a);
            AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC1614YN(29, this, maxAd), maxAd instanceof C2586g3 ? ((C2586g3) maxAd).m12352o0() : 0L);
        }

        /* renamed from: f */
        public void m13116f(MaxAd maxAd, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            this.f24837a.m11954h0();
            MediationServiceImpl.this.f24832a.m14695m().m14509a(this.f24837a, C2778h.c.LOAD);
            MediationServiceImpl.this.m13094b(this.f24837a);
            AbstractC2850x2.m15629f(this.f24838b, maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            m13109a(maxAd, (Bundle) null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdCollapsed(MaxAd maxAd) {
            m13112b(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            m13110a(maxAd, maxError, (Bundle) null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            m13113c(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdViewAdListener
        public void onAdExpanded(MaxAd maxAd) {
            m13114d(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            m13115e(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            this.f24837a.m11954h0();
            MediationServiceImpl.this.m13095b(this.f24837a, maxError, this.f24838b);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            m13116f(maxAd, null);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxRewardedAdListener
        public void onUserRewarded(MaxAd maxAd, MaxReward maxReward) {
            m13111a(maxAd, maxReward, (Bundle) null);
        }

        /* renamed from: a */
        public void m13108a(AbstractC2671a.a aVar) {
            this.f24838b = aVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13107a(MaxAd maxAd) {
            if (maxAd.getFormat().isFullscreenAd()) {
                MediationServiceImpl.this.f24832a.m14626J().m15027b(maxAd);
            }
            AbstractC2850x2.m15624e(this.f24838b, maxAd);
        }

        /* renamed from: a */
        public void m13109a(MaxAd maxAd, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            MediationServiceImpl.this.f24832a.m14695m().m14509a(this.f24837a, C2778h.c.CLICK);
            MediationServiceImpl.this.m13067a(this.f24837a, this.f24838b);
            AbstractC2850x2.m15541a((MaxAdListener) this.f24838b, maxAd);
        }

        /* renamed from: a */
        public void m13110a(MaxAd maxAd, MaxError maxError, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            this.f24837a.m11949d0();
            MediationServiceImpl.this.m13069a(this.f24837a, maxError, this.f24838b);
            if (maxAd.getFormat() == MaxAdFormat.REWARDED && (maxAd instanceof C2586g3)) {
                ((C2586g3) maxAd).m12351m0();
            }
        }

        /* renamed from: a */
        public void m13111a(MaxAd maxAd, MaxReward maxReward, Bundle bundle) {
            this.f24837a.mo11943a(bundle);
            AbstractC2850x2.m15544a(this.f24838b, maxAd, maxReward);
            MediationServiceImpl.this.f24832a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2816t6((C2586g3) maxAd, MediationServiceImpl.this.f24832a), C2609i6.b.OTHER);
        }
    }

    public MediationServiceImpl(C2782l c2782l) {
        this.f24832a = c2782l;
        this.f24833b = c2782l.m14635Q();
        this.f24834c = new C2588g5(c2782l);
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
    }

    public void collectSignal(final C2608i5 c2608i5, Context context, final C2598h5.a aVar) {
        if (c2608i5 == null) {
            throw new IllegalArgumentException("No spec specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No callback specified");
        }
        C2566e3 m12621u = c2608i5.m12621u();
        final String m12138b = m12621u.m12138b();
        final MaxAdFormat m12136a = m12621u.m12136a();
        C2598h5 m12414b = this.f24834c.m12414b(c2608i5, m12138b, m12136a);
        if (m12414b != null) {
            aVar.mo12513a(C2598h5.m12502a(m12414b));
            return;
        }
        final C2683h m13372a = this.f24832a.m14643V().m13372a(c2608i5, c2608i5.m12619A());
        if (m13372a == null) {
            aVar.mo12513a(C2598h5.m12505a(c2608i5, new MaxErrorImpl("Could not load adapter")));
            return;
        }
        C2852x4 c2852x4 = new C2852x4("SignalCollection:" + c2608i5.m13572c());
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        Executor executor = C2852x4.f26292j;
        c2852x4.m15673a(executor, new C2852x4.b() { // from class: PY0
            @Override // com.applovin.impl.C2852x4.b
            /* renamed from: a */
            public final void mo5650a(boolean z, Object obj, Object obj2) {
                MediationServiceImpl.this.m13065a(elapsedRealtime, m13372a, m12138b, c2608i5, m12136a, aVar, z, (String) obj, (MaxError) obj2);
            }
        });
        C2706o6.m13614a(c2608i5.m13589m(), c2852x4, new MaxErrorImpl(MaxAdapterError.ERROR_CODE_SIGNAL_COLLECTION_TIMEOUT, "The adapter (" + c2608i5.m13572c() + ") timed out collecting signal"), "MediationService", this.f24832a);
        Activity m14714w0 = context instanceof Activity ? (Activity) context : this.f24832a.m14714w0();
        MaxAdapterParametersImpl m13061a = MaxAdapterParametersImpl.m13061a(c2608i5, m12138b, m12136a);
        if (c2608i5.m12623w()) {
            C2852x4 m13360a = this.f24832a.m14642U().m13360a(c2608i5, m14714w0);
            m13360a.m15674a(executor, new RunnableC7631ln(this, c2852x4, m13372a, m13061a, c2608i5, m14714w0, 2));
            m13360a.m15672a(executor, (C2852x4.a) new C1531X5(this, m13372a, c2852x4, 8));
            return;
        }
        if (c2608i5.m12624x()) {
            C2852x4 m13360a2 = this.f24832a.m14642U().m13360a(c2608i5, m14714w0);
            if (m13360a2.m15681e() && !c2608i5.m12626z()) {
                if (C2803p.m15039a()) {
                    this.f24833b.m15053b("MediationService", "Skip collecting signal for failed-initialized adapter: " + m13372a.m13444g());
                }
                c2852x4.m15671a(new MaxErrorImpl("Could not initialize adapter: " + ((String) m13360a2.m15677b())));
                return;
            }
        }
        if (C2803p.m15039a()) {
            this.f24833b.m15050a("MediationService", "Collecting signal for adapter: " + m13372a.m13444g());
        }
        m13372a.m13434a(m13061a, c2608i5, m14714w0, c2852x4);
    }

    public void destroyAd(MaxAd maxAd) {
        if (maxAd instanceof AbstractC2546c3) {
            if (C2803p.m15039a()) {
                this.f24833b.m15054d("MediationService", "Destroying " + maxAd);
            }
            AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) maxAd;
            C2683h m11917B = abstractC2546c3.m11917B();
            if (m11917B != null) {
                m11917B.m13430a();
                abstractC2546c3.m11960t();
            }
            this.f24832a.m14691k().m12681c(abstractC2546c3.m11934T());
            this.f24832a.m14695m().m14509a(abstractC2546c3, C2778h.c.DESTROY);
        }
    }

    public JSONObject getAndResetCustomPostBodyData() {
        return (JSONObject) this.f24835d.getAndSet(null);
    }

    public void loadAd(String str, String str2, MaxAdFormat maxAdFormat, EnumC2602i enumC2602i, Map<String, Object> map, Map<String, Object> map2, Context context, AbstractC2671a.a aVar) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("No Ad Unit ID specified");
        }
        if (context == null) {
            throw new IllegalArgumentException("No context specified");
        }
        if (aVar == null) {
            throw new IllegalArgumentException("No listener specified");
        }
        if (TextUtils.isEmpty(this.f24832a.m14647X())) {
            C2803p.m15046h("AppLovinSdk", "Mediation provider is null. Please set the mediation provider in the AppLovinSdkInitializationConfiguration.Builder when initializing the AppLovinSDK.");
        }
        if (!this.f24832a.m14616D0()) {
            C2803p.m15048j("AppLovinSdk", "Attempted to load ad before SDK initialization. Please wait until after the SDK has initialized, e.g. AppLovinSdk.initializeSdk(Context, SdkInitializationListener).");
        }
        List<String> adUnitIds = this.f24832a.m14629L() != null ? this.f24832a.m14629L().getAdUnitIds() : null;
        boolean startsWith = str.startsWith("test_mode");
        if (adUnitIds != null && adUnitIds.size() > 0 && !adUnitIds.contains(str) && !startsWith) {
            if (AbstractC2817t7.m15214c(this.f24832a)) {
                String m35203n = AbstractC8323vk.m35203n("Ad Unit ID ", str, " has not been initialized. When you use selective init, any ad units that you do not explicitly specify are excluded from serving ads for the current session. For more information visit our docs: https://support.axon.ai/en/max/android/overview/advanced-settings#selective-init");
                if (((Boolean) this.f24832a.m14652a(C2548c5.f23493I6)).booleanValue()) {
                    throw new RuntimeException(m35203n);
                }
                if (C2803p.m15039a()) {
                    this.f24833b.m15053b("MediationService", m35203n);
                }
            }
            this.f24832a.m14617E().m12565a(C2595h2.f24298e1, "uninitialized_ad_unit_id", CollectionUtils.hashMap("ad_unit_id", str), "uninitialized_ad_unit_id".concat(str));
        }
        this.f24832a.m14675c();
        if (str.length() != 16 && !startsWith && !this.f24832a.m14692k0().startsWith("05TMD")) {
            C2803p.m15046h("MediationService", "Ad unit ID provided for " + maxAdFormat.getLabel() + " is invalid (" + str + "). Expected length: 16 characters.\n\nStack trace:\n" + Log.getStackTraceString(new Throwable()));
        }
        if (this.f24832a.m14666a(maxAdFormat)) {
            C2803p.m15046h("MediationService", "Ad load failed due to disabled ad format " + maxAdFormat.getLabel());
            AbstractC2850x2.m15547a(aVar, str, new MaxErrorImpl(-1, "Disabled ad format " + maxAdFormat.getLabel()));
            return;
        }
        this.f24832a.m14646W0();
        AbstractC2850x2.m15550a((MaxAdRequestListener) aVar, str, true);
        if (this.f24832a.m14640T() != null) {
            this.f24832a.m14640T().m13339a(str, str2, maxAdFormat, enumC2602i, map, map2, context, aVar);
        } else {
            this.f24832a.m14638S().m13284a(str, str2, maxAdFormat, enumC2602i, map, map2, context, aVar);
        }
    }

    public void loadThirdPartyMediatedAd(String str, AbstractC2546c3 abstractC2546c3, Activity activity, AbstractC2671a.a aVar) {
        C2852x4 c2852x4;
        if (abstractC2546c3 == null) {
            throw new IllegalArgumentException("No mediated ad specified");
        }
        if (C2803p.m15039a()) {
            this.f24833b.m15050a("MediationService", "Loading " + abstractC2546c3 + "...");
        }
        this.f24832a.m14637R().m12095a(C2595h2.f24327o0, abstractC2546c3, CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "sdk_initialized=" + this.f24832a.m14616D0()));
        this.f24832a.m14695m().m14509a(abstractC2546c3, C2778h.c.LOADING);
        this.f24832a.m14709u().m14557b(abstractC2546c3, "WILL_LOAD");
        C2683h m13371a = this.f24832a.m14643V().m13371a(abstractC2546c3);
        if (m13371a == null) {
            String str2 = "Failed to load " + abstractC2546c3 + ": adapter not loaded";
            C2803p.m15046h("MediationService", str2);
            m13095b(abstractC2546c3, new MaxErrorImpl(-5001, str2), aVar);
            return;
        }
        MaxAdapterParametersImpl m13060a = MaxAdapterParametersImpl.m13060a(abstractC2546c3);
        if (abstractC2546c3.m11947b0()) {
            c2852x4 = this.f24832a.m14642U().m13360a(abstractC2546c3, activity);
        } else {
            if (abstractC2546c3.m11948c0()) {
                this.f24832a.m14642U().m13360a(abstractC2546c3, activity);
            }
            c2852x4 = null;
        }
        AbstractC2546c3 mo11941a = abstractC2546c3.mo11941a(m13371a);
        m13371a.m13436a(str, mo11941a);
        mo11941a.m11956i0();
        if (c2852x4 == null) {
            m13371a.m13437a(str, m13060a, mo11941a, activity, new C2656b(mo11941a, aVar));
            return;
        }
        Executor executor = C2852x4.f26292j;
        c2852x4.m15672a(executor, (C2852x4.a) new C1531X5(this, abstractC2546c3, aVar, 7));
        c2852x4.m15674a(executor, new OY0(this, m13371a, str, m13060a, mo11941a, activity, aVar));
    }

    public void maybeFireAppKilledWhilePlayingMediatedAdPostback() {
        String str = (String) this.f24832a.m14668b(C2568e5.f24004R);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jsonObjectFromJsonString = JsonUtils.jsonObjectFromJsonString(str, new JSONObject());
        if (m13091a(JsonUtils.getLong(jsonObjectFromJsonString, "timestamp_ms", 0L))) {
            Long l = (Long) this.f24832a.m14668b(C2568e5.f24005S);
            String l2 = l != null ? l.toString() : "";
            JSONObject jSONObject = JsonUtils.getJSONObject(jsonObjectFromJsonString, "ad_info");
            Map tryToStringMap = jSONObject != null ? JsonUtils.tryToStringMap(jSONObject) : new HashMap(1);
            CollectionUtils.putStringIfValid("duration_ms", l2, tryToStringMap);
            this.f24832a.m14617E().m12568d(C2595h2.f24275U0, tryToStringMap);
            List list = JsonUtils.getList(jsonObjectFromJsonString, "app_killed_urls", Collections.EMPTY_LIST);
            if (CollectionUtils.isEmpty(list)) {
                if (C2803p.m15039a()) {
                    this.f24833b.m15057k("MediationService", "Unable to track app killed during mediated ad from previous run. Missing app killed tracking URLs.");
                }
            } else {
                JSONObject jSONObject2 = JsonUtils.getJSONObject(jsonObjectFromJsonString, "user_info");
                Map<String, String> tryToStringMap2 = jSONObject2 != null ? JsonUtils.tryToStringMap(jSONObject2) : AbstractC2501a4.m11546c(this.f24832a);
                tryToStringMap2.put("{IMP_DURATION_MS}", l2);
                JSONObject jSONObject3 = JsonUtils.getJSONObject(jsonObjectFromJsonString, "postback_body");
                m13087a("mappk", list, tryToStringMap2, jSONObject3 != null ? JsonUtils.tryToStringObjectMap(jSONObject3) : null, null, null, true);
            }
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map<String, Object> map) {
        if ("com.applovin.render_process_gone".equals(intent.getAction())) {
            Object m15021a = this.f24832a.m14626J().m15021a();
            if (m15021a instanceof AbstractC2546c3) {
                m13086a((MaxError) MaxAdapterError.WEBVIEW_ERROR, (AbstractC2546c3) m15021a, true);
            }
        }
    }

    public void processAdDisplayErrorPostbackForUserError(MaxError maxError, AbstractC2546c3 abstractC2546c3) {
        m13086a(maxError, abstractC2546c3, false);
    }

    public void processAdapterInitializationPostback(C2703o3 c2703o3, long j, MaxAdapter.InitializationStatus initializationStatus, String str) {
        HashMap hashMap = new HashMap(2);
        hashMap.put("{INIT_STATUS}", String.valueOf(initializationStatus.getCode()));
        hashMap.put("{INIT_TIME_MS}", String.valueOf(j));
        m13089a("minit", hashMap, new MaxErrorImpl(str), c2703o3);
        Map m12718a = AbstractC2615j2.m12718a(c2703o3);
        CollectionUtils.putStringIfValid("adapter_init_status", String.valueOf(initializationStatus.getCode()), m12718a);
        CollectionUtils.putStringIfValid("error_message", str, m12718a);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j), m12718a);
        switch (C2655a.f24836a[initializationStatus.ordinal()]) {
            case 1:
            case 2:
            case 3:
                this.f24832a.m14637R().m12568d(C2595h2.f24306h0, m12718a);
                break;
            case 4:
                this.f24832a.m14637R().m12568d(C2595h2.f24309i0, m12718a);
                break;
            case 5:
            case 6:
                this.f24832a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24832a.m14635Q().m15057k("MediationService", "Adapter init postback called while the adapter is not fully initialized.");
                }
                this.f24832a.m14617E().m12564a(C2595h2.f24293d, "adapterNotInitializedForPostback", m12718a);
                break;
        }
    }

    public void processCallbackAdImpressionPostback(AbstractC2546c3 abstractC2546c3, AbstractC2671a.a aVar) {
        if (abstractC2546c3.m11932R().endsWith("cimp")) {
            this.f24832a.m14709u().m14556b(abstractC2546c3);
            AbstractC2850x2.m15551a((MaxAdRevenueListener) aVar, (MaxAd) abstractC2546c3);
        }
        HashMap hashMap = new HashMap(2);
        if (abstractC2546c3 instanceof C2586g3) {
            hashMap.put("{PREVIOUS_FAILED_NETWORK_NAME}", StringUtils.emptyIfNull(((C2586g3) abstractC2546c3).m12361x0()));
        }
        String emptyIfNull = StringUtils.emptyIfNull(this.f24832a.m14718y0().m14133e());
        if (!((Boolean) this.f24832a.m14652a(C2548c5.f23546P3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m13088a("mcimp", hashMap, abstractC2546c3);
        this.f24832a.m14637R().m12092a(C2595h2.f24340t0, abstractC2546c3);
    }

    public void processRawAdImpression(AbstractC2546c3 abstractC2546c3, AbstractC2671a.a aVar) {
        this.f24832a.m14709u().m14557b(abstractC2546c3, "WILL_DISPLAY");
        if (abstractC2546c3.m11932R().endsWith("mimp")) {
            this.f24832a.m14709u().m14556b(abstractC2546c3);
            AbstractC2850x2.m15551a((MaxAdRevenueListener) aVar, (MaxAd) abstractC2546c3);
        }
        if (((Boolean) this.f24832a.m14652a(C2548c5.f23603W4)).booleanValue()) {
            this.f24832a.m14667a0().m15796a(C2842w3.f26256g, C2851x3.m15653a(abstractC2546c3), Long.valueOf(System.currentTimeMillis() - this.f24832a.m14630M()));
        }
        HashMap hashMap = new HashMap(3);
        if (abstractC2546c3 instanceof C2586g3) {
            C2586g3 c2586g3 = (C2586g3) abstractC2546c3;
            hashMap.put("{TIME_TO_SHOW_MS}", String.valueOf(c2586g3.m12356s0()));
            hashMap.put("{PREVIOUS_FAILED_NETWORK_NAME}", StringUtils.emptyIfNull(c2586g3.m12361x0()));
        }
        String emptyIfNull = StringUtils.emptyIfNull(this.f24832a.m14718y0().m14133e());
        if (!((Boolean) this.f24832a.m14652a(C2548c5.f23546P3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m13088a("mimp", hashMap, abstractC2546c3);
        this.f24832a.m14637R().m12092a(C2595h2.f24338s0, abstractC2546c3);
    }

    public void processViewabilityAdImpressionPostback(AbstractC2636l3 abstractC2636l3, long j, AbstractC2671a.a aVar) {
        if (abstractC2636l3.m11932R().endsWith("vimp")) {
            this.f24832a.m14709u().m14556b(abstractC2636l3);
            AbstractC2850x2.m15551a((MaxAdRevenueListener) aVar, (MaxAd) abstractC2636l3);
        }
        HashMap hashMap = new HashMap(3);
        hashMap.put("{VIEWABILITY_FLAGS}", String.valueOf(j));
        hashMap.put("{USED_VIEWABILITY_TIMER}", String.valueOf(abstractC2636l3.m12888t0()));
        String emptyIfNull = StringUtils.emptyIfNull(this.f24832a.m14718y0().m14133e());
        if (!((Boolean) this.f24832a.m14652a(C2548c5.f23546P3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m13088a("mvimp", hashMap, abstractC2636l3);
        this.f24832a.m14637R().m12092a(C2595h2.f24342u0, abstractC2636l3);
    }

    public void processWaterfallInfoPostback(MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl, MaxError maxError, long j, long j2) {
        C2566e3 requestParameters = maxAdWaterfallInfoImpl.getRequestParameters();
        String m12138b = requestParameters.m12138b();
        MaxAdFormat m12136a = requestParameters.m12136a();
        HashMap hashMap = new HashMap();
        CollectionUtils.putStringIfValid("ad_format", m12136a.getLabel(), hashMap);
        CollectionUtils.putStringIfValid("ad_unit_id", m12138b, hashMap);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(j2), hashMap);
        CollectionUtils.putStringIfValid("ad_event_id", maxAdWaterfallInfoImpl.getEventId(), hashMap);
        if (maxError != null) {
            hashMap.putAll(AbstractC2615j2.m12722a(maxError));
        }
        this.f24832a.m14637R().m12568d(C2595h2.f24336r0, hashMap);
        if (CollectionUtils.isEmpty(maxAdWaterfallInfoImpl.getPostbackUrls())) {
            return;
        }
        HashMap hashMap2 = new HashMap(8);
        CollectionUtils.putStringIfValid("mcode", maxAdWaterfallInfoImpl.getMCode(), hashMap2);
        CollectionUtils.putStringIfValid("ad_unit_id", m12138b, hashMap2);
        CollectionUtils.putStringIfValid("ad_format", m12136a.getLabel(), hashMap2);
        CollectionUtils.putStringIfValid("name", maxAdWaterfallInfoImpl.getName(), hashMap2);
        CollectionUtils.putLongIfValid("request_latency_ms", Long.valueOf(j2), hashMap2);
        CollectionUtils.putLongIfValid("request_start_timestamp_ms", Long.valueOf(j), hashMap2);
        CollectionUtils.putLongIfValid("wf_latency_ms", Long.valueOf(maxAdWaterfallInfoImpl.getLatencyMillis()), hashMap2);
        hashMap2.put("arn_info", requestParameters.m12142f().m12463e());
        List<MaxNetworkResponseInfo> networkResponses = maxAdWaterfallInfoImpl.getNetworkResponses();
        ArrayList arrayList = new ArrayList(networkResponses.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : networkResponses) {
            MaxMediatedNetworkInfo mediatedNetwork = maxNetworkResponseInfo.getMediatedNetwork();
            HashMap hashMap3 = new HashMap(5);
            CollectionUtils.putStringIfValid("bcode", ((MaxNetworkResponseInfoImpl) maxNetworkResponseInfo).getBCode(), hashMap3);
            hashMap3.put("name", mediatedNetwork.getName());
            CollectionUtils.putLongIfValid("latency_ms", Long.valueOf(maxNetworkResponseInfo.getLatencyMillis()), hashMap3);
            hashMap3.put("load_state", Integer.valueOf(maxNetworkResponseInfo.getAdLoadState().ordinal()));
            MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxNetworkResponseInfo.getError();
            if (maxErrorImpl != null) {
                HashMap hashMap4 = new HashMap(4);
                hashMap4.put("error_code", Integer.valueOf(maxErrorImpl.getCode()));
                hashMap4.put("error_message", maxErrorImpl.getMessage());
                hashMap4.put("third_party_sdk_error_code", Integer.valueOf(maxErrorImpl.getMediatedNetworkErrorCode()));
                hashMap4.put("third_party_sdk_error_message", maxErrorImpl.getMediatedNetworkErrorMessage());
                hashMap3.put("error_info", hashMap4);
            }
            arrayList.add(hashMap3);
        }
        hashMap2.put("ads_info", arrayList);
        m13087a("mwf_info", maxAdWaterfallInfoImpl.getPostbackUrls(), Collections.EMPTY_MAP, hashMap2, null, null, false);
    }

    public void setCustomPostBodyData(JSONObject jSONObject) {
        this.f24835d.set(jSONObject);
    }

    public void showFullscreenAd(C2586g3 c2586g3, Activity activity, Map<String, Object> map, Map<String, Object> map2, AbstractC2671a.a aVar) {
        if (c2586g3 == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity == null && MaxAdFormat.APP_OPEN != c2586g3.getFormat()) {
            throw new IllegalArgumentException("No activity specified");
        }
        this.f24832a.m14626J().m15024a(true);
        C2683h m13092b = m13092b(c2586g3);
        long m12358u0 = c2586g3.m12358u0();
        if (C2803p.m15039a()) {
            this.f24833b.m15054d("MediationService", "Showing ad " + c2586g3.getAdUnitId() + " with delay of " + m12358u0 + "ms...");
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new OY0(this, c2586g3, m13092b, activity, aVar, map, map2), m12358u0);
    }

    /* renamed from: b */
    private C2683h m13092b(C2586g3 c2586g3) {
        C2683h m11917B = c2586g3.m11917B();
        if (m11917B != null) {
            return m11917B;
        }
        this.f24832a.m14626J().m15024a(false);
        if (C2803p.m15039a()) {
            this.f24833b.m15057k("MediationService", "Failed to show " + c2586g3 + ": adapter not found");
        }
        C2803p.m15046h("MediationService", "There may be an integration problem with the adapter for Ad Unit ID '" + c2586g3.getAdUnitId() + "'. Please check if you have a supported version of that SDK integrated into your project.");
        throw new IllegalStateException("Could not find adapter for provided ad");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13072a(C2586g3 c2586g3, C2683h c2683h, Activity activity, AbstractC2671a.a aVar, Map map, Map map2) {
        m13070a(c2586g3);
        c2683h.m13439b(c2586g3, activity);
        m13071a(c2586g3, aVar, activity, map, map2);
    }

    public void showFullscreenAd(final C2586g3 c2586g3, final ViewGroup viewGroup, final HN0 hn0, final Activity activity, final Map<String, Object> map, final Map<String, Object> map2, final AbstractC2671a.a aVar) {
        if (c2586g3 == null) {
            throw new IllegalArgumentException("No ad specified");
        }
        if (activity != null) {
            this.f24832a.m14626J().m15024a(true);
            final C2683h m13092b = m13092b(c2586g3);
            long m12358u0 = c2586g3.m12358u0();
            if (C2803p.m15039a()) {
                this.f24833b.m15054d("MediationService", "Showing ad " + c2586g3.getAdUnitId() + " with delay of " + m12358u0 + "ms...");
            }
            AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: NY0
                @Override // java.lang.Runnable
                public final void run() {
                    MediationServiceImpl.this.m13073a(c2586g3, m13092b, viewGroup, hn0, activity, aVar, map, map2);
                }
            }, m12358u0);
            return;
        }
        throw new IllegalArgumentException("No activity specified");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13073a(C2586g3 c2586g3, C2683h c2683h, ViewGroup viewGroup, HN0 hn0, Activity activity, AbstractC2671a.a aVar, Map map, Map map2) {
        m13070a(c2586g3);
        c2683h.m13432a(c2586g3, viewGroup, hn0, activity);
        m13071a(c2586g3, aVar, activity, map, map2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13095b(AbstractC2546c3 abstractC2546c3, MaxError maxError, MaxAdListener maxAdListener) {
        m13085a(maxError, abstractC2546c3);
        destroyAd(abstractC2546c3);
        AbstractC2850x2.m15547a(maxAdListener, abstractC2546c3.getAdUnitId(), maxError);
    }

    /* renamed from: a */
    private void m13070a(C2586g3 c2586g3) {
        if (c2586g3.getFormat() == MaxAdFormat.REWARDED) {
            this.f24832a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2504a7(c2586g3, this.f24832a), C2609i6.b.OTHER);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m13094b(AbstractC2546c3 abstractC2546c3) {
        this.f24832a.m14709u().m14557b(abstractC2546c3, "DID_LOAD");
        if (abstractC2546c3.m11932R().endsWith("load")) {
            this.f24832a.m14709u().m14556b(abstractC2546c3);
        }
        HashMap hashMap = new HashMap(3);
        long m11924I = abstractC2546c3.m11924I();
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(m11924I));
        if (abstractC2546c3.getFormat().isFullscreenAd()) {
            C2802o.a m15026b = this.f24832a.m14626J().m15026b(abstractC2546c3.getAdUnitId());
            hashMap.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(m15026b.m15034a()));
            hashMap.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(m15026b.m15036b()));
            hashMap.put("{FAILOVER_LOAD}", String.valueOf(((C2586g3) abstractC2546c3).m12363z0()));
        }
        m13088a("load", hashMap, abstractC2546c3);
        Map m12717a = AbstractC2615j2.m12717a(abstractC2546c3);
        m12717a.put("duration_ms", String.valueOf(m11924I));
        m12717a.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "sdk_initialized=" + this.f24832a.m14616D0());
        this.f24832a.m14637R().m12568d(C2595h2.f24330p0, m12717a);
    }

    /* renamed from: a */
    private void m13071a(C2586g3 c2586g3, AbstractC2671a.a aVar, Activity activity, Map map, Map map2) {
        this.f24832a.m14626J().m15024a(false);
        m13074a(c2586g3, (MaxAdListener) aVar);
        if (C2803p.m15039a()) {
            this.f24833b.m15050a("MediationService", "Scheduling impression for ad manually...");
        }
        processRawAdImpression(c2586g3, aVar);
        if (((Boolean) this.f24832a.m14652a(AbstractC2833v3.f26205r8)).booleanValue() && this.f24832a.m14640T() == null && this.f24832a.m14638S().m13285a((MaxAd) c2586g3)) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC8319vg(this, c2586g3, map, map2, activity, 6), ((Long) this.f24832a.m14652a(AbstractC2833v3.f26206s8)).longValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13076a(C2586g3 c2586g3, Map map, Map map2, Activity activity) {
        this.f24832a.m14638S().m13284a(c2586g3.getAdUnitId(), (String) null, c2586g3.getFormat(), EnumC2602i.SEQUENTIAL_OR_PRECACHE, map, map2, activity, (AbstractC2671a.a) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13068a(AbstractC2546c3 abstractC2546c3, AbstractC2671a.a aVar, String str) {
        String str2 = "Failed to load " + abstractC2546c3 + ": adapter init failed with error: " + str;
        if (C2803p.m15039a()) {
            this.f24833b.m15057k("MediationService", str2);
        }
        m13095b(abstractC2546c3, new MaxErrorImpl(MaxAdapterError.NOT_INITIALIZED.getErrorCode(), "Adapter initialization failed"), aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13083a(C2683h c2683h, String str, MaxAdapterParametersImpl maxAdapterParametersImpl, AbstractC2546c3 abstractC2546c3, Activity activity, AbstractC2671a.a aVar) {
        c2683h.m13437a(str, maxAdapterParametersImpl, abstractC2546c3, activity, new C2656b(abstractC2546c3, aVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13065a(long j, C2683h c2683h, String str, C2608i5 c2608i5, MaxAdFormat maxAdFormat, C2598h5.a aVar, boolean z, String str2, MaxError maxError) {
        C2598h5 m12503a;
        String str3;
        long elapsedRealtime = SystemClock.elapsedRealtime() - j;
        if (z) {
            if (C2803p.m15039a()) {
                this.f24833b.m15050a("MediationService", "Signal collection successful from: " + c2683h.m13444g() + " for Ad Unit ID: " + str + " with signal: \"" + str2 + "\"");
                str3 = str2;
            } else {
                str3 = str2;
            }
            m12503a = C2598h5.m12504a(c2608i5, c2683h, str3, j, elapsedRealtime);
            this.f24834c.m12413a(m12503a, c2608i5, str, maxAdFormat);
            HashMap hashMap = new HashMap();
            CollectionUtils.putStringIfValid(BrandSafetyEvent.f40617ad, c2608i5.m13572c(), hashMap);
            CollectionUtils.putStringIfValid("adapter_class", c2608i5.m13568b(), hashMap);
            CollectionUtils.putStringIfValid("adapter_version", c2683h.m13438b(), hashMap);
            CollectionUtils.putStringIfValid("duration_ms", String.valueOf(elapsedRealtime), hashMap);
            CollectionUtils.putStringIfValid("ad_format", String.valueOf(maxAdFormat.getLabel()), hashMap);
            CollectionUtils.putStringIfValid("ad_unit_id", str, hashMap);
            this.f24832a.m14637R().m12568d(C2595h2.f24312j0, hashMap);
        } else {
            if (C2803p.m15039a()) {
                this.f24833b.m15053b("MediationService", "Signal collection failed from: " + c2683h.m13444g() + " for Ad Unit ID: " + str + " with error message: \"" + maxError.getMessage() + "\"");
            }
            m12503a = C2598h5.m12503a(c2608i5, c2683h, maxError, j, elapsedRealtime);
            m13077a(m12503a, c2608i5, c2683h);
        }
        aVar.mo12513a(m12503a);
        c2683h.m13430a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13084a(C2852x4 c2852x4, C2683h c2683h, MaxAdapterParametersImpl maxAdapterParametersImpl, C2608i5 c2608i5, Activity activity) {
        if (c2852x4.m15680d()) {
            return;
        }
        if (C2803p.m15039a()) {
            this.f24833b.m15050a("MediationService", "Collecting signal for now-initialized adapter: " + c2683h.m13444g());
        }
        c2683h.m13434a(maxAdapterParametersImpl, c2608i5, activity, c2852x4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13082a(C2683h c2683h, C2852x4 c2852x4, String str) {
        if (C2803p.m15039a()) {
            this.f24833b.m15053b("MediationService", "Skip collecting signal for failed-initialized adapter: " + c2683h.m13444g());
        }
        c2852x4.m15671a(new MaxErrorImpl(MaxAdapterError.ERROR_CODE_NOT_INITIALIZED, AbstractC8323vk.m35202m("Could not initialize adapter: ", str)));
    }

    /* renamed from: a */
    private void m13074a(C2586g3 c2586g3, MaxAdListener maxAdListener) {
        Long l = (Long) this.f24832a.m14652a(AbstractC2833v3.f26194g8);
        if (l.longValue() <= 0) {
            return;
        }
        AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC1397V5(this, c2586g3, l, maxAdListener, 15), l.longValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13075a(C2586g3 c2586g3, Long l, MaxAdListener maxAdListener) {
        if (c2586g3.m11961u().get()) {
            return;
        }
        String str = "Ad (" + c2586g3.m13587k() + ") has not been displayed after " + l + "ms. Failing ad display...";
        C2803p.m15046h("MediationService", str);
        m13069a(c2586g3, new MaxErrorImpl(-1, str), maxAdListener);
        this.f24832a.m14626J().m15027b(c2586g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13069a(AbstractC2546c3 abstractC2546c3, MaxError maxError, MaxAdListener maxAdListener) {
        this.f24832a.m14695m().m14509a(abstractC2546c3, C2778h.c.SHOW_ERROR);
        this.f24832a.m14709u().m14557b(abstractC2546c3, "DID_FAIL_DISPLAY");
        m13086a(maxError, abstractC2546c3, true);
        if (abstractC2546c3.m11961u().compareAndSet(false, true)) {
            AbstractC2850x2.m15542a(maxAdListener, abstractC2546c3, maxError);
        }
    }

    /* renamed from: a */
    private void m13085a(MaxError maxError, AbstractC2546c3 abstractC2546c3) {
        HashMap hashMap = new HashMap(3);
        long m11924I = abstractC2546c3.m11924I();
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(m11924I));
        if (abstractC2546c3.getFormat().isFullscreenAd()) {
            C2802o.a m15026b = this.f24832a.m14626J().m15026b(abstractC2546c3.getAdUnitId());
            hashMap.put("{SHOW_ATTEMPT_COUNT}", String.valueOf(m15026b.m15034a()));
            hashMap.put("{SHOW_ATTEMPT_TIMESTAMP_MS}", String.valueOf(m15026b.m15036b()));
            hashMap.put("{FAILOVER_LOAD}", String.valueOf(((C2586g3) abstractC2546c3).m12363z0()));
        }
        m13089a("mlerr", hashMap, maxError, abstractC2546c3);
        Map m12717a = AbstractC2615j2.m12717a(abstractC2546c3);
        m12717a.putAll(AbstractC2615j2.m12722a(maxError));
        m12717a.put("duration_ms", String.valueOf(m11924I));
        m12717a.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "sdk_initialized=" + this.f24832a.m14616D0());
        this.f24832a.m14637R().m12568d(C2595h2.f24333q0, m12717a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13066a(AbstractC2546c3 abstractC2546c3) {
        MediationServiceImpl mediationServiceImpl;
        AbstractC2546c3 abstractC2546c32;
        this.f24832a.m14709u().m14557b(abstractC2546c3, "DID_HIDE");
        HashMap hashMap = new HashMap(1);
        String emptyIfNull = StringUtils.emptyIfNull(this.f24832a.m14718y0().m14133e());
        if (!((Boolean) this.f24832a.m14652a(C2548c5.f23546P3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        boolean z = abstractC2546c3.m11963w().get();
        if (((Boolean) this.f24832a.m14652a(C2548c5.f23625Z2)).booleanValue()) {
            HashMap hashMap2 = new HashMap();
            hashMap2.put("ad_hidden_callback_manually_invoked", Boolean.valueOf(z));
            mediationServiceImpl = this;
            abstractC2546c32 = abstractC2546c3;
            mediationServiceImpl.m13087a("mclose", null, hashMap, hashMap2, null, abstractC2546c32, true);
        } else {
            mediationServiceImpl = this;
            abstractC2546c32 = abstractC2546c3;
            m13088a("mclose", hashMap, abstractC2546c32);
        }
        long m11936V = abstractC2546c32.m11936V();
        long m11926K = abstractC2546c32.m11926K();
        Map map = CollectionUtils.map("duration_ms", String.valueOf(m11936V));
        map.put(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "foreground_duration_ms=" + m11926K + ",ad_hidden_callback_manually_invoked=" + z);
        mediationServiceImpl.f24832a.m14637R().m12095a(C2595h2.f24346w0, abstractC2546c32, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13067a(AbstractC2546c3 abstractC2546c3, AbstractC2671a.a aVar) {
        this.f24832a.m14709u().m14557b(abstractC2546c3, "DID_CLICKED");
        this.f24832a.m14709u().m14557b(abstractC2546c3, "DID_CLICK");
        if (abstractC2546c3.m11932R().endsWith(C5192n4.f36676d)) {
            this.f24832a.m14709u().m14556b(abstractC2546c3);
            AbstractC2850x2.m15551a((MaxAdRevenueListener) aVar, (MaxAd) abstractC2546c3);
        }
        HashMap hashMap = new HashMap(1);
        String emptyIfNull = StringUtils.emptyIfNull(this.f24832a.m14718y0().m14133e());
        if (!((Boolean) this.f24832a.m14652a(C2548c5.f23546P3)).booleanValue()) {
            emptyIfNull = "";
        }
        hashMap.put("{CUID}", emptyIfNull);
        m13088a("mclick", hashMap, abstractC2546c3);
    }

    /* renamed from: a */
    private void m13086a(MaxError maxError, AbstractC2546c3 abstractC2546c3, boolean z) {
        HashMap hashMap = new HashMap(1);
        if (abstractC2546c3 instanceof C2586g3) {
            hashMap.put("{PREVIOUS_FAILED_NETWORK_NAME}", StringUtils.emptyIfNull(((C2586g3) abstractC2546c3).m12361x0()));
        }
        m13090a("mierr", hashMap, maxError, abstractC2546c3, z);
        if (!z || abstractC2546c3 == null) {
            return;
        }
        this.f24832a.m14637R().m12094a(C2595h2.f24344v0, abstractC2546c3, maxError, CollectionUtils.map("duration_ms", String.valueOf(abstractC2546c3.m11922G())));
    }

    /* renamed from: a */
    private void m13077a(C2598h5 c2598h5, C2608i5 c2608i5, C2683h c2683h) {
        long m12507b = c2598h5.m12507b();
        HashMap hashMap = new HashMap(3);
        hashMap.put("{LOAD_TIME_MS}", String.valueOf(m12507b));
        CollectionUtils.putStringIfValid("{ADAPTER_VERSION}", c2683h.m13438b(), hashMap);
        CollectionUtils.putStringIfValid("{SDK_VERSION}", c2683h.m13446i(), hashMap);
        m13089a("serr", hashMap, c2598h5.m12508c(), c2608i5);
        Map m12722a = AbstractC2615j2.m12722a(c2598h5.m12508c());
        CollectionUtils.putStringIfValid(BrandSafetyEvent.f40617ad, c2608i5.m13572c(), m12722a);
        CollectionUtils.putStringIfValid("adapter_class", c2608i5.m13568b(), m12722a);
        CollectionUtils.putStringIfValid("adapter_version", c2683h.m13438b(), m12722a);
        CollectionUtils.putStringIfValid("duration_ms", String.valueOf(m12507b), m12722a);
        this.f24832a.m14637R().m12568d(C2595h2.f24315k0, m12722a);
    }

    /* renamed from: a */
    private void m13088a(String str, Map map, C2703o3 c2703o3) {
        m13089a(str, map, (MaxError) null, c2703o3);
    }

    /* renamed from: a */
    private void m13089a(String str, Map map, MaxError maxError, C2703o3 c2703o3) {
        m13090a(str, map, maxError, c2703o3, true);
    }

    /* renamed from: a */
    private void m13090a(String str, Map map, MaxError maxError, C2703o3 c2703o3, boolean z) {
        String str2;
        Map map2 = CollectionUtils.map(map);
        String str3 = "";
        map2.put("{PLACEMENT}", z ? StringUtils.emptyIfNull(c2703o3.getPlacement()) : "");
        if (!z) {
            str2 = "";
        } else {
            str2 = StringUtils.emptyIfNull(c2703o3.m13580e());
        }
        map2.put("{CUSTOM_DATA}", str2);
        if (c2703o3 instanceof AbstractC2546c3) {
            AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) c2703o3;
            if (z) {
                str3 = StringUtils.emptyIfNull(abstractC2546c3.getCreativeId());
            }
            map2.put("{CREATIVE_ID}", str3);
        }
        m13087a(str, null, map2, null, maxError, c2703o3, z);
    }

    /* renamed from: a */
    private void m13087a(String str, List list, Map map, Map map2, MaxError maxError, C2703o3 c2703o3, boolean z) {
        this.f24832a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2589g6(str, list, map, map2, maxError, c2703o3, this.f24832a, z), C2609i6.b.OTHER);
    }

    /* renamed from: a */
    private boolean m13091a(long j) {
        return System.currentTimeMillis() - j <= ((Long) this.f24832a.m14652a(C2548c5.f23521M2)).longValue();
    }
}
