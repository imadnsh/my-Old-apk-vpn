package com.applovin.impl.mediation.ads;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import com.adapty.internal.crossplatform.AdaptyInstallationStatusTypeAdapterFactory;
import com.applovin.impl.AbstractC2501a4;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2615j2;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.C2537b4;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2568e5;
import com.applovin.impl.C2586g3;
import com.applovin.impl.C2595h2;
import com.applovin.impl.C2603i0;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2612j;
import com.applovin.impl.C2831v1;
import com.applovin.impl.C2854x6;
import com.applovin.impl.EnumC2602i;
import com.applovin.impl.InterfaceC2821u1;
import com.applovin.impl.mediation.C2674b;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.sdk.C2768a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxAdListener;
import com.applovin.mediation.MaxAdRevenueListener;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.adapter.MaxAdapterError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC0804Lz;
import p000.AbstractC13186t92;
import p000.GD0;
import p000.HN0;
import p000.RunnableC0400G7;
import p000.RunnableC10461cX0;
import p000.RunnableC10625dX0;
import p000.RunnableC10788eX0;
import p000.RunnableC10951fX0;
import p000.RunnableC1397V5;
import p000.RunnableC1614YN;
import p000.RunnableC7631ln;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class MaxFullscreenAdImpl extends AbstractC2671a implements C2768a.a, C2612j.b {

    /* renamed from: a */
    private final InterfaceC2662a f24881a;

    /* renamed from: b */
    private final WeakReference f24882b;

    /* renamed from: c */
    private final C2663b f24883c;

    /* renamed from: d */
    private final C2674b f24884d;

    /* renamed from: e */
    private final Object f24885e;

    /* renamed from: f */
    private C2586g3 f24886f;

    /* renamed from: g */
    private EnumC2664c f24887g;

    /* renamed from: h */
    private final AtomicBoolean f24888h;

    /* renamed from: i */
    private final AtomicBoolean f24889i;

    /* renamed from: j */
    private C2603i0 f24890j;

    /* renamed from: k */
    private long f24891k;

    /* renamed from: l */
    private boolean f24892l;

    /* renamed from: m */
    private EnumC2665d f24893m;

    /* renamed from: n */
    private String f24894n;

    /* renamed from: o */
    private String f24895o;

    /* renamed from: p */
    private String f24896p;

    /* renamed from: q */
    private WeakReference f24897q;

    /* renamed from: r */
    private WeakReference f24898r;

    /* renamed from: s */
    private WeakReference f24899s;

    /* renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$a */
    public interface InterfaceC2662a {
        Activity getActivity();
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$b */
    public class C2663b implements MaxAdListener, MaxAdRevenueListener, AbstractC2671a.a {
        public C2663b() {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
            C2803p c2803p = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                C2803p c2803p2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdClicked(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxFullscreenAdImpl.this.adListener, c2803p2, str);
            }
            AbstractC2850x2.m15546a(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
            C2586g3 c2586g3 = (C2586g3) maxAd;
            MaxFullscreenAdImpl.this.m13196e();
            EnumC2665d enumC2665d = MaxFullscreenAdImpl.this.f24893m;
            EnumC2665d enumC2665d2 = EnumC2665d.NONE;
            boolean z = enumC2665d != enumC2665d2;
            if (z) {
                C2803p c2803p = MaxFullscreenAdImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                    maxFullscreenAdImpl.logger.m15053b(maxFullscreenAdImpl.tag, "Ad failover failed from: " + MaxFullscreenAdImpl.this.f24893m.m13231b());
                }
                HashMap<String, String> hashMap = CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, c2586g3.m12361x0());
                CollectionUtils.putStringIfValid("source", MaxFullscreenAdImpl.this.f24893m.m13231b(), hashMap);
                MaxFullscreenAdImpl.this.sdk.m14637R().m12095a(C2595h2.f24245F0, c2586g3, hashMap);
                MaxFullscreenAdImpl.this.f24893m = enumC2665d2;
            }
            MaxFullscreenAdImpl.this.m13169a(EnumC2664c.IDLE, new RunnableC10951fX0(0, this, maxAd, c2586g3, maxError, z));
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
            C2586g3 c2586g3 = (C2586g3) maxAd;
            EnumC2665d enumC2665d = MaxFullscreenAdImpl.this.f24893m;
            EnumC2665d enumC2665d2 = EnumC2665d.NONE;
            if (enumC2665d != enumC2665d2) {
                C2803p c2803p = MaxFullscreenAdImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                    AbstractC13186t92.m34601s(new StringBuilder("Ad failover succeeded from: "), MaxFullscreenAdImpl.this.f24893m.m13231b(), maxFullscreenAdImpl.logger, maxFullscreenAdImpl.tag);
                }
                HashMap<String, String> hashMap = CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, c2586g3.m12361x0());
                CollectionUtils.putStringIfValid("source", MaxFullscreenAdImpl.this.f24893m.m13231b(), hashMap);
                MaxFullscreenAdImpl.this.sdk.m14637R().m12095a(C2595h2.f24243E0, c2586g3, hashMap);
                MaxFullscreenAdImpl.this.f24893m = enumC2665d2;
            }
            MaxFullscreenAdImpl.this.sdk.m14681f().m14228a(c2586g3);
            MaxFullscreenAdImpl.this.m13197e(c2586g3);
            MaxFullscreenAdImpl.this.m13203g();
            if (((Integer) MaxFullscreenAdImpl.this.sdk.m14652a(AbstractC2833v3.f26150C8)).intValue() > 0) {
                MaxFullscreenAdImpl.this.sdk.m14706s0().m12648b(new C2854x6(MaxFullscreenAdImpl.this.sdk, "ReportAdHiddenCallbackNotCalled", new RunnableC1614YN(28, this, c2586g3)), C2609i6.b.TIMEOUT, TimeUnit.SECONDS.toMillis(r1.intValue()));
            }
            C2803p c2803p2 = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl2 = MaxFullscreenAdImpl.this;
                C2803p c2803p3 = maxFullscreenAdImpl2.logger;
                String str = maxFullscreenAdImpl2.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayed(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxFullscreenAdImpl.this.adListener, c2803p3, str);
            }
            AbstractC2850x2.m15606c(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.f24893m = EnumC2665d.NONE;
            MaxFullscreenAdImpl.this.m13196e();
            MaxFullscreenAdImpl.this.m13169a(EnumC2664c.IDLE, new RunnableC1614YN(27, this, maxAd));
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxFullscreenAdImpl.this.m13199f();
            MaxFullscreenAdImpl.this.m13169a(EnumC2664c.IDLE, new RunnableC0400G7(this, str, maxError, 22));
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            C2586g3 c2586g3;
            synchronized (MaxFullscreenAdImpl.this.f24885e) {
                c2586g3 = MaxFullscreenAdImpl.this.f24886f;
            }
            MaxFullscreenAdImpl.this.sdk.m14626J().m15023a(MaxFullscreenAdImpl.this.adUnitId);
            C2586g3 c2586g32 = (C2586g3) maxAd;
            MaxFullscreenAdImpl.this.m13192d(c2586g32);
            if (!MaxFullscreenAdImpl.this.f24888h.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.m13169a(EnumC2664c.READY, new RunnableC0400G7(this, c2586g32, maxAd, 21));
                return;
            }
            MaxFullscreenAdImpl.this.extraParameters.remove("expired_ad_ad_unit_id");
            if (MaxFullscreenAdImpl.this.f24889i.compareAndSet(true, false)) {
                MaxFullscreenAdImpl.this.m13206h();
            }
            C2803p c2803p = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m15050a(maxFullscreenAdImpl.tag, "MaxAdListener.onExpiredAdReloaded(expiredAd=" + c2586g3 + ", newAd=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.expirationListener);
            }
            AbstractC2850x2.m15540a(MaxFullscreenAdImpl.this.expirationListener, (MaxAd) c2586g3, maxAd, true);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
            C2803p c2803p = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                C2803p c2803p2 = maxFullscreenAdImpl.logger;
                String str2 = maxFullscreenAdImpl.tag;
                StringBuilder m4597n = AbstractC0804Lz.m4597n("MaxAdRequestListener.onAdRequestStarted(adUnitId=", str, "), listener=");
                m4597n.append(MaxFullscreenAdImpl.this.requestListener);
                c2803p2.m15050a(str2, m4597n.toString());
            }
            AbstractC2850x2.m15550a(MaxFullscreenAdImpl.this.requestListener, str, true);
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
            C2803p c2803p = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                maxFullscreenAdImpl.logger.m15050a(maxFullscreenAdImpl.tag, "MaxAdRevenueListener.onAdRevenuePaid(ad=" + maxAd + "), listener=" + MaxFullscreenAdImpl.this.revenueListener);
            }
            AbstractC2850x2.m15552a(MaxFullscreenAdImpl.this.revenueListener, maxAd, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13220a(C2586g3 c2586g3, MaxAd maxAd) {
            if (MaxFullscreenAdImpl.this.f24893m == EnumC2665d.NONE) {
                C2803p c2803p = MaxFullscreenAdImpl.this.logger;
                if (C2803p.m15039a()) {
                    MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                    C2803p c2803p2 = maxFullscreenAdImpl.logger;
                    String str = maxFullscreenAdImpl.tag;
                    StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoaded(ad=");
                    sb.append(maxAd);
                    sb.append("), listener=");
                    GD0.m2538t(sb, MaxFullscreenAdImpl.this.adListener, c2803p2, str);
                }
                AbstractC2850x2.m15630f(MaxFullscreenAdImpl.this.adListener, maxAd, true);
                return;
            }
            C2803p c2803p3 = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl2 = MaxFullscreenAdImpl.this;
                AbstractC13186t92.m34601s(new StringBuilder("Attempting ad failover from: "), MaxFullscreenAdImpl.this.f24893m.m13231b(), maxFullscreenAdImpl2.logger, maxFullscreenAdImpl2.tag);
            }
            c2586g3.m12350j(MaxFullscreenAdImpl.this.f24896p);
            HashMap<String, String> hashMap = CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, MaxFullscreenAdImpl.this.f24896p);
            CollectionUtils.putStringIfValid("source", MaxFullscreenAdImpl.this.f24893m.m13231b(), hashMap);
            MaxFullscreenAdImpl.this.sdk.m14637R().m12095a(C2595h2.f24241D0, c2586g3, hashMap);
            MaxFullscreenAdImpl.this.m13206h();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13224a(String str, MaxError maxError) {
            C2803p c2803p = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                C2803p c2803p2 = maxFullscreenAdImpl.logger;
                String str2 = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoadFailed(adUnitId=");
                sb.append(str);
                sb.append(", error=");
                sb.append(maxError);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxFullscreenAdImpl.this.adListener, c2803p2, str2);
            }
            AbstractC2850x2.m15548a(MaxFullscreenAdImpl.this.adListener, str, maxError, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13219a(C2586g3 c2586g3) {
            if (c2586g3.m11964x().get()) {
                return;
            }
            MaxFullscreenAdImpl.this.sdk.m14637R().m12092a(C2595h2.f24348x0, c2586g3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13222a(MaxAd maxAd) {
            MaxFullscreenAdImpl.this.m13173a(maxAd);
            C2803p c2803p = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                C2803p c2803p2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdHidden(ad=");
                sb.append(maxAd);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxFullscreenAdImpl.this.adListener, c2803p2, str);
            }
            AbstractC2850x2.m15625e(MaxFullscreenAdImpl.this.adListener, maxAd, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13223a(MaxAd maxAd, boolean z, C2586g3 c2586g3, MaxError maxError) {
            MaxFullscreenAdImpl.this.m13173a(maxAd);
            if (!z ? MaxFullscreenAdImpl.this.m13190c(c2586g3) : false) {
                return;
            }
            C2803p c2803p = MaxFullscreenAdImpl.this.logger;
            if (C2803p.m15039a()) {
                MaxFullscreenAdImpl maxFullscreenAdImpl = MaxFullscreenAdImpl.this;
                C2803p c2803p2 = maxFullscreenAdImpl.logger;
                String str = maxFullscreenAdImpl.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb.append(maxAd);
                sb.append(", error=");
                sb.append(maxError);
                sb.append("), listener=");
                GD0.m2538t(sb, MaxFullscreenAdImpl.this.adListener, c2803p2, str);
            }
            AbstractC2850x2.m15543a(MaxFullscreenAdImpl.this.adListener, maxAd, maxError, true);
        }
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$c */
    public enum EnumC2664c {
        IDLE,
        LOADING,
        READY,
        SHOWING,
        DESTROYED
    }

    /* renamed from: com.applovin.impl.mediation.ads.MaxFullscreenAdImpl$d */
    public enum EnumC2665d {
        NONE("none"),
        FAILOVER_CACHE("failover_cache"),
        PRELOADED_ADS_QUEUE("preloaded_ads_queue");


        /* renamed from: a */
        private final String f24911a;

        EnumC2665d(String str) {
            this.f24911a = str;
        }

        /* renamed from: b */
        public String m13231b() {
            return this.f24911a;
        }
    }

    public MaxFullscreenAdImpl(String str, MaxAdFormat maxAdFormat, InterfaceC2662a interfaceC2662a, String str2, C2782l c2782l, Context context) {
        super(str, maxAdFormat, str2, c2782l);
        this.f24885e = new Object();
        this.f24886f = null;
        this.f24887g = EnumC2664c.IDLE;
        this.f24888h = new AtomicBoolean();
        this.f24889i = new AtomicBoolean();
        this.f24893m = EnumC2665d.NONE;
        this.f24897q = new WeakReference(null);
        this.f24898r = new WeakReference(null);
        this.f24899s = new WeakReference(null);
        this.f24881a = interfaceC2662a;
        this.f24883c = createAdListenerWrapper();
        this.f24884d = new C2674b(c2782l);
        this.f24882b = new WeakReference(context);
        c2782l.m14691k().m12679a(this);
        C2803p.m15045g(str2, "Created new " + str2 + " (" + this + ")");
    }

    public C2663b createAdListenerWrapper() {
        return new C2663b();
    }

    @Override // com.applovin.impl.mediation.ads.AbstractC2671a
    public void destroy() {
        m13169a(EnumC2664c.DESTROYED, new RunnableC10625dX0(this, 0));
    }

    public boolean isLoading() {
        boolean z;
        synchronized (this.f24885e) {
            z = this.f24887g == EnumC2664c.LOADING;
        }
        return z;
    }

    public boolean isReady() {
        boolean z;
        synchronized (this.f24885e) {
            try {
                C2586g3 c2586g3 = this.f24886f;
                z = c2586g3 != null && c2586g3.m11946a0() && this.f24887g == EnumC2664c.READY;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!z) {
            this.sdk.m14626J().m15029c(this.adUnitId);
        }
        return z;
    }

    public boolean isShowing() {
        boolean z;
        synchronized (this.f24885e) {
            z = this.f24887g == EnumC2664c.SHOWING;
        }
        return z;
    }

    public void loadAd() {
        loadAd(EnumC2602i.PUBLISHER_INITIATED);
    }

    @Override // com.applovin.impl.sdk.C2768a.a
    public void onAdExpired(InterfaceC2821u1 interfaceC2821u1) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Ad expired " + getAdUnitId());
        }
        this.f24888h.set(true);
        InterfaceC2662a interfaceC2662a = this.f24881a;
        Activity activity = interfaceC2662a != null ? interfaceC2662a.getActivity() : null;
        if (activity == null && (activity = this.sdk.m14679e().m11864b()) == null) {
            m13199f();
            this.f24883c.onAdLoadFailed(this.adUnitId, MaxAdapterError.MISSING_ACTIVITY);
        } else {
            this.extraParameters.put("expired_ad_ad_unit_id", getAdUnitId());
            this.sdk.m14650Z().loadAd(this.adUnitId, null, this.adFormat, EnumC2602i.EXPIRED, this.localExtraParameters, this.extraParameters, activity, this.f24883c);
        }
    }

    @Override // com.applovin.impl.C2612j.b
    public void onCreativeIdGenerated(String str, String str2) {
        C2586g3 c2586g3 = this.f24886f;
        if (c2586g3 == null || !c2586g3.m11934T().equalsIgnoreCase(str)) {
            return;
        }
        this.f24886f.m11953h(str2);
        AbstractC2850x2.m15587b(this.adReviewListener, str2, this.f24886f);
    }

    public void showAd(String str, String str2, Activity activity) {
        C2586g3 c2586g3;
        List m12940b = this.sdk.m14710u0().m12940b();
        if (!this.sdk.m14710u0().m12942d() || m12940b == null || (c2586g3 = this.f24886f) == null || m12940b.contains(c2586g3.m13572c())) {
            if (activity == null) {
                activity = this.sdk.m14714w0();
            }
            Activity activity2 = activity;
            if (m13179a(activity2, str)) {
                m13169a(EnumC2664c.SHOWING, new RunnableC1397V5((Object) this, (Object) str, (Object) str2, activity2, 13));
                return;
            }
            return;
        }
        String str3 = "Attempting to show ad from <" + this.f24886f.m13572c() + "> which is not in the list of selected ad networks " + m12940b;
        C2803p.m15046h(this.tag, str3);
        m13169a(EnumC2664c.IDLE, new RunnableC10461cX0(this, str3, 2));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.tag);
        sb.append("{adUnitId='");
        sb.append(this.adUnitId);
        sb.append("', adListener=");
        Object obj = this.adListener;
        if (obj == this.f24881a) {
            obj = "this";
        }
        sb.append(obj);
        sb.append(", revenueListener=");
        sb.append(this.revenueListener);
        sb.append(", requestListener");
        sb.append(this.requestListener);
        sb.append(", adReviewListener");
        sb.append(this.adReviewListener);
        sb.append(", isReady=");
        sb.append(isReady());
        sb.append('}');
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m13199f() {
        C2586g3 c2586g3;
        if (this.f24888h.compareAndSet(true, false)) {
            synchronized (this.f24885e) {
                c2586g3 = this.f24886f;
                this.f24886f = null;
            }
            this.sdk.m14650Z().destroyAd(c2586g3);
            this.extraParameters.remove("expired_ad_ad_unit_id");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public void m13203g() {
        Long l = (Long) this.sdk.m14652a(C2548c5.f23513L2);
        if (l.longValue() <= 0) {
            return;
        }
        this.f24890j = C2603i0.m12538a(l.longValue(), true, this.sdk, new RunnableC1614YN(26, this, l));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m13206h() {
        Activity activity = (Activity) this.f24897q.get();
        if (activity == null) {
            activity = this.sdk.m14714w0();
        }
        Activity activity2 = activity;
        if (this.f24892l) {
            showAd(this.f24894n, this.f24895o, (ViewGroup) this.f24898r.get(), (HN0) this.f24899s.get(), activity2);
        } else {
            showAd(this.f24894n, this.f24895o, activity2);
        }
    }

    public void loadAd(EnumC2602i enumC2602i) {
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Loading ad for '" + this.adUnitId + "'...");
        }
        if (this.f24887g == EnumC2664c.DESTROYED) {
            boolean m15214c = AbstractC2817t7.m15214c(this.sdk);
            this.sdk.m14617E().m12564a(C2595h2.f24298e1, "attemptingToLoadDestroyedAd", CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "debug=" + m15214c));
            if (m15214c) {
                throw new IllegalStateException("Failed to load new ad - this instance is already destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        if (!isReady()) {
            InterfaceC2662a interfaceC2662a = this.f24881a;
            m13169a(EnumC2664c.LOADING, new RunnableC1397V5(this, interfaceC2662a != null ? interfaceC2662a.getActivity() : null, (Context) this.f24882b.get(), enumC2602i, 12));
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "An ad is already loaded for '" + this.adUnitId + "'");
        }
        if (C2803p.m15039a()) {
            C2803p c2803p = this.logger;
            String str = this.tag;
            StringBuilder sb = new StringBuilder("MaxAdListener.onAdLoaded(ad=");
            sb.append(this.f24886f);
            sb.append("), listener=");
            GD0.m2538t(sb, this.adListener, c2803p, str);
        }
        AbstractC2850x2.m15630f(this.adListener, (MaxAd) this.f24886f, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13184b(String str) {
        C2586g3 c2586g3 = this.f24886f;
        m13173a((MaxAd) c2586g3);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        if (C2803p.m15039a()) {
            C2803p c2803p = this.logger;
            String str2 = this.tag;
            StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
            sb.append(c2586g3);
            sb.append(", error=");
            sb.append(maxErrorImpl);
            sb.append("), listener=");
            GD0.m2538t(sb, this.adListener, c2803p, str2);
        }
        AbstractC2850x2.m15543a(this.adListener, (MaxAd) c2586g3, (MaxError) maxErrorImpl, true);
        this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c2586g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m13186c() {
        synchronized (this.f24885e) {
            try {
                if (this.f24886f != null) {
                    if (C2803p.m15039a()) {
                        this.logger.m15050a(this.tag, "Destroying ad for '" + this.adUnitId + "'; current ad: " + this.f24886f + "...");
                    }
                    this.sdk.m14650Z().destroyAd(this.f24886f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.sdk.m14691k().m12680b(this);
        this.f24884d.m13263a();
        C2603i0 c2603i0 = this.f24890j;
        if (c2603i0 != null) {
            c2603i0.m12541a();
            this.f24890j = null;
        }
        super.destroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m13192d(C2586g3 c2586g3) {
        if (this.sdk.m14681f().m14229a(c2586g3, this)) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "Handle ad loaded for regular ad: " + c2586g3);
            }
            this.f24886f = c2586g3;
            return;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Loaded an expired ad, running expire logic...");
        }
        onAdExpired(c2586g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13197e(C2586g3 c2586g3) {
        if (((Boolean) this.sdk.m14652a(C2548c5.f23505K2)).booleanValue()) {
            List m13570b = c2586g3.m13570b("mappk_urls");
            if (CollectionUtils.isEmpty(m13570b)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putLong(jSONObject, "timestamp_ms", System.currentTimeMillis());
            JsonUtils.putJsonArray(jSONObject, "app_killed_urls", new JSONArray((Collection) m13570b));
            JsonUtils.putJSONObject(jSONObject, "ad_info", new JSONObject(AbstractC2615j2.m12717a((AbstractC2546c3) c2586g3)));
            JsonUtils.putJSONObject(jSONObject, "user_info", new JSONObject(AbstractC2501a4.m11538a(c2586g3, this.sdk)));
            HashMap hashMap = new HashMap(this.sdk.m14612B().m14805e());
            hashMap.put("mcode", c2586g3.m12359v0());
            hashMap.put("bcode", c2586g3.m11918C());
            JsonUtils.putJSONObject(jSONObject, "postback_body", new JSONObject(hashMap));
            this.sdk.m14704r0().m12283b(C2568e5.f24004R, jSONObject.toString());
        }
    }

    /* renamed from: g */
    private boolean m13204g(C2586g3 c2586g3) {
        if (!c2586g3.m12347E0()) {
            return false;
        }
        if (!m13185b()) {
            m13170a(EnumC2665d.PRELOADED_ADS_QUEUE, c2586g3);
            return false;
        }
        AppLovinSdkUtils.runOnUiThread(true, new RunnableC10625dX0(this, 1));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13167a(Activity activity, Context context, EnumC2602i enumC2602i) {
        Context context2;
        Context context3 = activity;
        if (activity == null) {
            if (context == null) {
                if (this.sdk.m14714w0() != null) {
                    context3 = this.sdk.m14714w0();
                } else {
                    context3 = C2782l.m14609p();
                }
            } else {
                context2 = context;
                this.sdk.m14650Z().loadAd(this.adUnitId, null, this.adFormat, enumC2602i, this.localExtraParameters, this.extraParameters, context2, this.f24883c);
            }
        }
        context2 = context3;
        this.sdk.m14650Z().loadAd(this.adUnitId, null, this.adFormat, enumC2602i, this.localExtraParameters, this.extraParameters, context2, this.f24883c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public /* synthetic */ void m13191d() {
        this.f24893m = EnumC2665d.PRELOADED_ADS_QUEUE;
        loadAd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13177a(String str, String str2, Activity activity) {
        m13176a(str, str2);
        this.f24892l = false;
        this.f24897q = new WeakReference(activity);
        this.sdk.m14650Z().showFullscreenAd(this.f24886f, activity, this.localExtraParameters, this.extraParameters, this.f24883c);
    }

    /* renamed from: f */
    private boolean m13201f(C2586g3 c2586g3) {
        if (!c2586g3.m12346D0()) {
            return false;
        }
        C2831v1 m14623H = this.sdk.m14623H();
        C2586g3 m15427a = m14623H.m15427a(this.adUnitId);
        if (m15427a == null) {
            m13170a(EnumC2665d.FAILOVER_CACHE, c2586g3);
            return false;
        }
        if (m15427a.m11923H() < c2586g3.m11925J()) {
            if (C2803p.m15039a()) {
                this.logger.m15050a(this.tag, "The failover ad's eCPM does not exceed floor value");
            }
            this.sdk.m14637R().m12092a(C2595h2.f24255K0, c2586g3);
            return false;
        }
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Loading ad from failover cache");
        }
        m14623H.m15429b(m15427a);
        if (m15427a.m11932R().endsWith("load")) {
            this.f24883c.onAdRevenuePaid(m15427a);
        }
        AppLovinSdkUtils.runOnUiThread(true, new RunnableC10788eX0(this, m15427a, 0));
        return true;
    }

    public void showAd(String str, String str2, ViewGroup viewGroup, HN0 hn0, Activity activity) {
        C2586g3 c2586g3;
        if (viewGroup != null && hn0 != null) {
            if (!viewGroup.isShown() && ((Boolean) this.sdk.m14652a(AbstractC2833v3.f26211x8)).booleanValue()) {
                C2803p.m15046h(this.tag, "Attempting to show ad when containerView and/or its ancestors are not visible");
                MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-1, "Attempting to show ad when containerView and/or its ancestors are not visible");
                AbstractC2850x2.m15543a(this.adListener, (MaxAd) this.f24886f, (MaxError) maxErrorImpl, true);
                this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f24886f);
                return;
            }
            List m12940b = this.sdk.m14710u0().m12940b();
            if (this.sdk.m14710u0().m12942d() && m12940b != null && (c2586g3 = this.f24886f) != null && !m12940b.contains(c2586g3.m13572c())) {
                String str3 = "Attempting to show ad from <" + this.f24886f.m13572c() + "> which is not in the list of selected ad networks " + m12940b;
                C2803p.m15046h(this.tag, str3);
                m13169a(EnumC2664c.IDLE, new RunnableC10461cX0(this, str3, 0));
                return;
            }
            if (activity == null) {
                activity = this.sdk.m14714w0();
            }
            Activity activity2 = activity;
            if (m13179a(activity2, str)) {
                m13169a(EnumC2664c.SHOWING, new RunnableC7631ln(this, str, str2, activity2, viewGroup, hn0, 1));
                return;
            }
            return;
        }
        C2803p.m15046h(this.tag, "Attempting to show ad with null containerView or lifecycle.");
        MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-1, "Attempting to show ad with null containerView or lifecycle.");
        if (C2803p.m15039a()) {
            C2803p c2803p = this.logger;
            String str4 = this.tag;
            StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
            sb.append(this.f24886f);
            sb.append(", error=");
            sb.append(maxErrorImpl2);
            sb.append("), listener=");
            GD0.m2538t(sb, this.adListener, c2803p, str4);
        }
        AbstractC2850x2.m15543a(this.adListener, (MaxAd) this.f24886f, (MaxError) maxErrorImpl2, true);
        this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.f24886f);
    }

    /* renamed from: b */
    private boolean m13185b() {
        if (this.sdk.m14640T() != null) {
            return this.sdk.m14640T().m13344e(this.adUnitId);
        }
        return this.sdk.m14638S().m13288d(this.adUnitId);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13178a(String str, String str2, Activity activity, ViewGroup viewGroup, HN0 hn0) {
        m13176a(str, str2);
        this.f24892l = true;
        this.f24897q = new WeakReference(activity);
        this.f24898r = new WeakReference(viewGroup);
        this.f24899s = new WeakReference(hn0);
        this.sdk.m14650Z().showFullscreenAd(this.f24886f, viewGroup, hn0, activity, this.localExtraParameters, this.extraParameters, this.f24883c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public /* synthetic */ void m13189c(String str) {
        C2586g3 c2586g3 = this.f24886f;
        m13173a((MaxAd) c2586g3);
        MaxErrorImpl maxErrorImpl = new MaxErrorImpl(MaxAdapterError.ERROR_CODE_AD_DISPLAY_FAILED, str);
        if (C2803p.m15039a()) {
            C2803p c2803p = this.logger;
            String str2 = this.tag;
            StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
            sb.append(c2586g3);
            sb.append(", error=");
            sb.append(maxErrorImpl);
            sb.append("), listener=");
            GD0.m2538t(sb, this.adListener, c2803p, str2);
        }
        AbstractC2850x2.m15543a(this.adListener, (MaxAd) c2586g3, (MaxError) maxErrorImpl, true);
        this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl, c2586g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public /* synthetic */ void m13182b(C2586g3 c2586g3) {
        this.f24893m = EnumC2665d.FAILOVER_CACHE;
        c2586g3.m11917B().m13440c().m13108a(this.f24883c);
        m13169a(EnumC2664c.LOADING, new RunnableC10788eX0(this, c2586g3, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public void m13196e() {
        if (((Boolean) this.sdk.m14652a(C2548c5.f23505K2)).booleanValue()) {
            this.sdk.m14704r0().m12282b(C2568e5.f24004R);
        }
        if (this.f24890j != null) {
            this.sdk.m14704r0().m12282b(C2568e5.f24005S);
            this.f24890j.m12541a();
            this.f24890j = null;
        }
    }

    /* renamed from: a */
    private boolean m13179a(Activity activity, String str) {
        if (activity == null && MaxAdFormat.APP_OPEN != this.adFormat) {
            throw new IllegalArgumentException("Attempting to show ad without a valid activity.");
        }
        if (this.f24887g == EnumC2664c.DESTROYED) {
            boolean m15214c = AbstractC2817t7.m15214c(this.sdk);
            this.sdk.m14617E().m12564a(C2595h2.f24298e1, "attemptingToShowDestroyedAd", CollectionUtils.hashMap(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "debug=" + m15214c));
            if (m15214c) {
                throw new IllegalStateException("Attempting to show ad that is destroyed for ad unit ID: " + this.adUnitId);
            }
        }
        if (!isReady()) {
            String m4595l = AbstractC0804Lz.m4595l(this.tag, "#isReady()", new StringBuilder("Attempting to show ad before it is ready - please check ad readiness using "));
            C2803p.m15046h(this.tag, m4595l);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, m4595l);
            C2537b4 c2537b4 = new C2537b4(this.adUnitId, this.adFormat, str);
            if (C2803p.m15039a()) {
                C2803p c2803p = this.logger;
                String str2 = this.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb.append(c2537b4);
                sb.append(", error=");
                sb.append(maxErrorImpl);
                sb.append("), listener=");
                GD0.m2538t(sb, this.adListener, c2803p, str2);
            }
            AbstractC2850x2.m15543a(this.adListener, (MaxAd) c2537b4, (MaxError) maxErrorImpl, true);
            if (this.f24886f != null) {
                this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f24886f);
            }
            return false;
        }
        Long l = (Long) this.sdk.m14652a(AbstractC2833v3.f26195h8);
        Long l2 = (Long) this.sdk.m14652a(AbstractC2833v3.f26188a8);
        if (l.longValue() > 0 && (this.f24886f.getTimeToLiveMillis() < l2.longValue() || this.f24888h.get())) {
            this.f24889i.set(true);
            this.sdk.m14706s0().m12643a(new C2854x6(this.sdk, "handleShowOnLoadTimeoutError", new RunnableC10461cX0(this, str, 1)), C2609i6.b.TIMEOUT, l.longValue());
            return false;
        }
        if (AbstractC2817t7.m15138a(C2782l.m14609p()) != 0 && this.sdk.m14700p0().shouldFailAdDisplayIfDontKeepActivitiesIsEnabled()) {
            if (!AbstractC2817t7.m15214c(this.sdk)) {
                if (((Boolean) this.sdk.m14652a(AbstractC2833v3.f26210w8)).booleanValue()) {
                    C2803p.m15046h(this.tag, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                    MaxErrorImpl maxErrorImpl2 = new MaxErrorImpl(-5602, "Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
                    if (C2803p.m15039a()) {
                        C2803p c2803p2 = this.logger;
                        String str3 = this.tag;
                        StringBuilder sb2 = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                        sb2.append(this.f24886f);
                        sb2.append(", error=");
                        sb2.append(maxErrorImpl2);
                        sb2.append("), listener=");
                        GD0.m2538t(sb2, this.adListener, c2803p2, str3);
                    }
                    AbstractC2850x2.m15543a(this.adListener, (MaxAd) this.f24886f, (MaxError) maxErrorImpl2, true);
                    this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl2, this.f24886f);
                    return false;
                }
            } else {
                throw new IllegalStateException("Ad failed to display! Please disable the \"Don't Keep Activities\" setting in your developer settings!");
            }
        }
        if (!this.sdk.m14626J().m15031e() && !this.sdk.m14626J().m15030d()) {
            return true;
        }
        C2803p.m15046h(this.tag, "Attempting to show ad when another fullscreen ad is already showing");
        MaxErrorImpl maxErrorImpl3 = new MaxErrorImpl(-23, "Attempting to show ad when another fullscreen ad is already showing");
        if (C2803p.m15039a()) {
            C2803p c2803p3 = this.logger;
            String str4 = this.tag;
            StringBuilder sb3 = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
            sb3.append(this.f24886f);
            sb3.append(", error=");
            sb3.append(maxErrorImpl3);
            sb3.append("), listener=");
            GD0.m2538t(sb3, this.adListener, c2803p3, str4);
        }
        AbstractC2850x2.m15543a(this.adListener, (MaxAd) this.f24886f, (MaxError) maxErrorImpl3, true);
        this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl3, this.f24886f);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m13190c(C2586g3 c2586g3) {
        if (m13201f(c2586g3)) {
            return true;
        }
        return m13204g(c2586g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13175a(String str) {
        if (this.f24889i.compareAndSet(true, false)) {
            C2803p.m15046h(this.tag, "Failed to show an ad. Failed to load an ad in time to show.");
            this.sdk.m14626J().m15029c(this.adUnitId);
            MaxErrorImpl maxErrorImpl = new MaxErrorImpl(-24, "Failed to show an ad. Failed to load an ad in time to show.");
            C2537b4 c2537b4 = new C2537b4(this.adUnitId, this.adFormat, str);
            if (C2803p.m15039a()) {
                C2803p c2803p = this.logger;
                String str2 = this.tag;
                StringBuilder sb = new StringBuilder("MaxAdListener.onAdDisplayFailed(ad=");
                sb.append(c2537b4);
                sb.append(", error=");
                sb.append(maxErrorImpl);
                sb.append("), listener=");
                GD0.m2538t(sb, this.adListener, c2803p, str2);
            }
            AbstractC2850x2.m15543a(this.adListener, (MaxAd) c2537b4, (MaxError) maxErrorImpl, true);
            if (this.f24886f != null) {
                this.sdk.m14650Z().processAdDisplayErrorPostbackForUserError(maxErrorImpl, this.f24886f);
            }
        }
    }

    /* renamed from: a */
    private void m13176a(String str, String str2) {
        this.f24884d.m13265e(this.f24886f);
        this.f24886f.m13584g(str);
        this.f24886f.m13582f(str2);
        this.f24894n = str;
        this.f24895o = str2;
        this.f24896p = this.f24886f.getNetworkName();
        this.sdk.m14719z().m12224d(this.f24886f);
        if (C2803p.m15039a()) {
            this.logger.m15050a(this.tag, "Showing ad for '" + this.adUnitId + "'; loaded ad: " + this.f24886f + "...");
        }
        m13255a((AbstractC2546c3) this.f24886f);
    }

    /* renamed from: a */
    private void m13166a() {
        C2586g3 c2586g3;
        synchronized (this.f24885e) {
            c2586g3 = this.f24886f;
            this.f24886f = null;
        }
        this.sdk.m14650Z().destroyAd(c2586g3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13174a(Long l) {
        this.f24891k = l.longValue() + this.f24891k;
        this.sdk.m14704r0().m12283b(C2568e5.f24005S, Long.valueOf(this.f24891k));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13169a(EnumC2664c enumC2664c, Runnable runnable) {
        boolean z;
        EnumC2664c enumC2664c2 = this.f24887g;
        synchronized (this.f24885e) {
            try {
                EnumC2664c enumC2664c3 = EnumC2664c.IDLE;
                if (enumC2664c2 == enumC2664c3) {
                    if (enumC2664c != EnumC2664c.LOADING && enumC2664c != EnumC2664c.DESTROYED) {
                        if (enumC2664c == EnumC2664c.SHOWING) {
                            C2803p.m15046h(this.tag, "No ad is loading or loaded");
                        } else if (C2803p.m15039a()) {
                            this.logger.m15053b(this.tag, "Unable to transition to: " + enumC2664c);
                        }
                        z = false;
                    }
                    z = true;
                } else {
                    EnumC2664c enumC2664c4 = EnumC2664c.LOADING;
                    if (enumC2664c2 == enumC2664c4) {
                        if (enumC2664c != enumC2664c3) {
                            if (enumC2664c == enumC2664c4) {
                                C2803p.m15046h(this.tag, "An ad is already loading");
                            } else if (enumC2664c != EnumC2664c.READY) {
                                if (enumC2664c == EnumC2664c.SHOWING) {
                                    C2803p.m15046h(this.tag, "An ad is not ready to be shown yet");
                                } else if (enumC2664c != EnumC2664c.DESTROYED) {
                                    if (C2803p.m15039a()) {
                                        this.logger.m15053b(this.tag, "Unable to transition to: " + enumC2664c);
                                    }
                                }
                            }
                            z = false;
                        }
                        z = true;
                    } else {
                        EnumC2664c enumC2664c5 = EnumC2664c.READY;
                        if (enumC2664c2 == enumC2664c5) {
                            if (enumC2664c != enumC2664c3) {
                                if (enumC2664c == enumC2664c4) {
                                    C2803p.m15046h(this.tag, "An ad is already loaded");
                                } else if (enumC2664c == enumC2664c5) {
                                    if (C2803p.m15039a()) {
                                        this.logger.m15053b(this.tag, "An ad is already marked as ready");
                                    }
                                } else if (enumC2664c != EnumC2664c.SHOWING && enumC2664c != EnumC2664c.DESTROYED) {
                                    if (C2803p.m15039a()) {
                                        this.logger.m15053b(this.tag, "Unable to transition to: " + enumC2664c);
                                    }
                                }
                                z = false;
                            }
                            z = true;
                        } else {
                            EnumC2664c enumC2664c6 = EnumC2664c.SHOWING;
                            if (enumC2664c2 == enumC2664c6) {
                                if (enumC2664c != enumC2664c3) {
                                    if (enumC2664c == enumC2664c4) {
                                        C2803p.m15046h(this.tag, "Can not load another ad while the ad is showing");
                                    } else if (enumC2664c == enumC2664c5) {
                                        if (C2803p.m15039a()) {
                                            this.logger.m15053b(this.tag, "An ad is already showing, ignoring");
                                        }
                                    } else if (enumC2664c == enumC2664c6) {
                                        C2803p.m15046h(this.tag, "The ad is already showing, not showing another one");
                                    } else if (enumC2664c != EnumC2664c.DESTROYED) {
                                        if (C2803p.m15039a()) {
                                            this.logger.m15053b(this.tag, "Unable to transition to: " + enumC2664c);
                                        }
                                    }
                                }
                                z = true;
                            } else if (enumC2664c2 == EnumC2664c.DESTROYED) {
                                C2803p.m15046h(this.tag, "No operations are allowed on a destroyed instance");
                            } else if (C2803p.m15039a()) {
                                this.logger.m15053b(this.tag, "Unknown state: " + this.f24887g);
                            }
                            z = false;
                        }
                    }
                }
                if (z) {
                    if (C2803p.m15039a()) {
                        this.logger.m15050a(this.tag, "Transitioning from " + this.f24887g + " to " + enumC2664c + "...");
                    }
                    this.f24887g = enumC2664c;
                } else if (C2803p.m15039a()) {
                    this.logger.m15057k(this.tag, "Not allowed to transition from " + this.f24887g + " to " + enumC2664c);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            runnable.run();
            return;
        }
        HashMap<String, String> hashMap = CollectionUtils.hashMap("ad_unit_id", this.adUnitId);
        CollectionUtils.putStringIfValid("ad_format", this.adFormat.getLabel(), hashMap);
        CollectionUtils.putStringIfValid(AdaptyInstallationStatusTypeAdapterFactory.DETAILS, "current_state=" + this.f24887g + ",target_state=" + enumC2664c, hashMap);
        this.sdk.m14617E().m12564a(C2595h2.f24322m1, "stateTransitionFailed", hashMap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13173a(MaxAd maxAd) {
        this.sdk.m14681f().m14228a((C2586g3) maxAd);
        this.f24884d.m13263a();
        m13166a();
        this.sdk.m14677c0().m15059a((AbstractC2546c3) maxAd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m13168a(C2586g3 c2586g3) {
        this.f24883c.onAdLoaded(c2586g3);
    }

    /* renamed from: a */
    private void m13170a(EnumC2665d enumC2665d, C2586g3 c2586g3) {
        if (C2803p.m15039a()) {
            AbstractC13186t92.m34601s(new StringBuilder("Failover ad missing from: "), enumC2665d.m13231b(), this.logger, this.tag);
        }
        this.sdk.m14637R().m12095a(C2595h2.f24239C0, c2586g3, CollectionUtils.hashMap("source", enumC2665d.m13231b()));
    }
}
