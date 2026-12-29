package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.C2609i6;
import com.applovin.impl.mediation.MaxAdWaterfallInfoImpl;
import com.applovin.impl.mediation.MaxErrorImpl;
import com.applovin.impl.mediation.MaxNetworkResponseInfoImpl;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxErrorCode;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinSdkUtils;
import io.sentry.android.core.RunnableC6909J0;
import io.sentry.android.core.RunnableC7022t;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.commons.p027io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.AbstractC13186t92;
import p000.AbstractC8323vk;
import p000.AbstractC9327Mm1;
import p000.RunnableC8319vg;

/* renamed from: com.applovin.impl.l6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class C2639l6 extends AbstractRunnableC2695n5 {

    /* renamed from: o */
    private static final AtomicBoolean f24693o = new AtomicBoolean();

    /* renamed from: g */
    private final C2566e3 f24694g;

    /* renamed from: h */
    private final JSONObject f24695h;

    /* renamed from: i */
    private final List f24696i;

    /* renamed from: j */
    private final AbstractC2671a.a f24697j;

    /* renamed from: k */
    private final WeakReference f24698k;

    /* renamed from: l */
    private final String f24699l;

    /* renamed from: m */
    private long f24700m;

    /* renamed from: n */
    private final List f24701n;

    /* renamed from: com.applovin.impl.l6$a */
    public class a extends AbstractC2646m3 {

        /* renamed from: b */
        final /* synthetic */ MaxAdFormat f24702b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC2671a.a aVar, MaxAdFormat maxAdFormat) {
            super(aVar);
            this.f24702b = maxAdFormat;
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            C2803p unused = C2639l6.this.f25140c;
            if (C2803p.m15039a()) {
                C2639l6.this.f25140c.m15050a(C2639l6.this.f25139b, "Failed to load ad to cache for failover: " + maxError);
            }
            HashMap<String, String> hashMap = CollectionUtils.hashMap("ad_unit_id", str);
            CollectionUtils.putStringIfValid("ad_format", this.f24702b.getLabel(), hashMap);
            C2639l6.this.f25138a.m14637R().m12568d(C2595h2.f24253J0, hashMap);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            C2803p unused = C2639l6.this.f25140c;
            if (C2803p.m15039a()) {
                C2639l6.this.f25140c.m15050a(C2639l6.this.f25139b, "Successfully loaded ad to cache for failover: " + maxAd);
            }
            C2586g3 c2586g3 = (C2586g3) maxAd;
            C2639l6.this.f25138a.m14637R().m12092a(C2595h2.f24251I0, c2586g3);
            C2639l6.this.f25138a.m14623H().m15428a(c2586g3);
        }
    }

    /* renamed from: com.applovin.impl.l6$b */
    public class b extends AbstractRunnableC2695n5 {

        /* renamed from: g */
        private final long f24704g;

        /* renamed from: h */
        private final int f24705h;

        /* renamed from: i */
        private final AbstractC2546c3 f24706i;

        /* renamed from: j */
        private final List f24707j;

        /* renamed from: com.applovin.impl.l6$b$a */
        public class a extends AbstractC2646m3 {

            /* renamed from: b */
            final /* synthetic */ MaxAdFormat f24709b;

            /* renamed from: c */
            final /* synthetic */ String f24710c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC2671a.a aVar, MaxAdFormat maxAdFormat, String str) {
                super(aVar);
                this.f24709b = maxAdFormat;
                this.f24710c = str;
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoadFailed(String str, MaxError maxError) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - b.this.f24704g;
                C2803p unused = b.this.f25140c;
                if (C2803p.m15039a()) {
                    C2803p c2803p = b.this.f25140c;
                    String str2 = b.this.f25139b;
                    StringBuilder m4815v = AbstractC9327Mm1.m4815v(elapsedRealtime, "Ad failed to load in ", " ms for ");
                    m4815v.append(this.f24709b.getLabel());
                    m4815v.append(" ad unit ");
                    m4815v.append(str);
                    m4815v.append(" with error: ");
                    m4815v.append(maxError);
                    c2803p.m15050a(str2, m4815v.toString());
                }
                b.this.m12925b("failed to load ad: " + maxError.getCode());
                b bVar = b.this;
                bVar.m12921a(bVar.f24706i, MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD, elapsedRealtime, maxError);
                if (b.this.f24705h >= b.this.f24707j.size() - 1) {
                    C2639l6.this.m12902b(new MaxErrorImpl(-5001, "MAX returned eligible ads from mediated networks, but all ads failed to load. Inspect getWaterfall() for more info."));
                } else {
                    b bVar2 = b.this;
                    b.this.f25138a.m14706s0().m12642a((AbstractRunnableC2695n5) new b(C2639l6.this, bVar2.f24705h + 1, b.this.f24707j, null), C2609i6.b.MEDIATION);
                }
            }

            @Override // com.applovin.mediation.MaxAdListener
            public void onAdLoaded(MaxAd maxAd) {
                b.this.m12925b("loaded ad");
                long elapsedRealtime = SystemClock.elapsedRealtime() - b.this.f24704g;
                C2803p unused = b.this.f25140c;
                if (C2803p.m15039a()) {
                    C2803p c2803p = b.this.f25140c;
                    String str = b.this.f25139b;
                    StringBuilder m4815v = AbstractC9327Mm1.m4815v(elapsedRealtime, "Ad loaded in ", "ms for ");
                    m4815v.append(this.f24709b.getLabel());
                    m4815v.append(" ad unit ");
                    AbstractC13186t92.m34601s(m4815v, this.f24710c, c2803p, str);
                }
                AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) maxAd;
                b.this.m12921a(abstractC2546c3, MaxNetworkResponseInfo.AdLoadState.AD_LOADED, elapsedRealtime, null);
                int i = b.this.f24705h;
                while (true) {
                    i++;
                    if (i >= b.this.f24707j.size()) {
                        b bVar = b.this;
                        C2639l6.this.m12895a(abstractC2546c3, bVar.f24705h);
                        return;
                    } else {
                        b bVar2 = b.this;
                        bVar2.m12921a((AbstractC2546c3) bVar2.f24707j.get(i), MaxNetworkResponseInfo.AdLoadState.AD_LOAD_NOT_ATTEMPTED, -1L, null);
                    }
                }
            }
        }

        public /* synthetic */ b(C2639l6 c2639l6, int i, List list, a aVar) {
            this(i, list);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m12925b(String str) {
        }

        @Override // java.lang.Runnable
        public void run() {
            String m12138b = C2639l6.this.f24694g.m12138b();
            MaxAdFormat m12136a = C2639l6.this.f24694g.m12136a();
            if (C2803p.m15039a()) {
                C2803p c2803p = this.f25140c;
                String str = this.f25139b;
                StringBuilder sb = new StringBuilder("Loading ad ");
                sb.append(this.f24705h + 1);
                sb.append(" of ");
                sb.append(this.f24707j.size());
                sb.append(" from ");
                sb.append(this.f24706i.m13572c());
                sb.append(" for ");
                sb.append(m12136a.getLabel());
                sb.append(" ad unit ");
                AbstractC13186t92.m34601s(sb, m12138b, c2803p, str);
            }
            m12925b("started to load ad");
            Context context = (Context) C2639l6.this.f24698k.get();
            Activity m14714w0 = context instanceof Activity ? (Activity) context : this.f25138a.m14714w0();
            this.f25138a.m14677c0().m15061b(this.f24706i);
            this.f25138a.m14650Z().loadThirdPartyMediatedAd(m12138b, this.f24706i, m14714w0, new a(C2639l6.this.f24697j, m12136a, m12138b));
        }

        private b(int i, List list) {
            super(C2639l6.this.f25139b, C2639l6.this.f25138a, C2639l6.this.f24694g.m12138b());
            this.f24704g = SystemClock.elapsedRealtime();
            this.f24705h = i;
            this.f24706i = (AbstractC2546c3) list.get(i);
            this.f24707j = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public void m12921a(AbstractC2546c3 abstractC2546c3, MaxNetworkResponseInfo.AdLoadState adLoadState, long j, MaxError maxError) {
            C2639l6.this.f24701n.add(new MaxNetworkResponseInfoImpl(adLoadState, AbstractC2501a4.m11532a(abstractC2546c3.m13568b()), abstractC2546c3.m11921F(), abstractC2546c3.m11940Z(), j, abstractC2546c3.m11918C(), maxError));
        }
    }

    public C2639l6(C2566e3 c2566e3, JSONObject jSONObject, Context context, C2782l c2782l, AbstractC2671a.a aVar) {
        super("TaskProcessMediationWaterfallV2", c2782l, c2566e3.m12138b());
        this.f24694g = c2566e3;
        this.f24695h = jSONObject;
        this.f24697j = aVar;
        this.f24698k = new WeakReference(context);
        this.f24699l = JsonUtils.getString(jSONObject, "mcode", "");
        JSONArray m34595m = AbstractC13186t92.m34595m("ads", jSONObject);
        this.f24696i = new ArrayList(m34595m.length());
        for (int i = 0; i < m34595m.length(); i++) {
            this.f24696i.add(AbstractC2546c3.m11903a(c2566e3, JsonUtils.getJSONObject(m34595m, i, (JSONObject) null), jSONObject, c2782l));
        }
        this.f24701n = new ArrayList(this.f24696i.size());
    }

    @Override // java.lang.Runnable
    public void run() {
        MaxErrorImpl maxErrorImpl;
        this.f24700m = SystemClock.elapsedRealtime();
        int i = 0;
        if (this.f24695h.optBoolean("is_testing", false) && !this.f25138a.m14710u0().m12941c() && f24693o.compareAndSet(false, true)) {
            AppLovinSdkUtils.runOnUiThread(new RunnableC7022t(this, 21));
        }
        String m12138b = this.f24694g.m12138b();
        MaxAdFormat m12136a = this.f24694g.m12136a();
        if (!CollectionUtils.isEmpty(this.f24696i)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Starting waterfall for " + m12136a.getLabel() + " ad unit " + m12138b + " with " + this.f24696i.size() + " ad(s)...");
            }
            this.f25138a.m14706s0().m12641a(new b(this, i, this.f24696i, null));
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15057k(this.f25139b, "No ads were returned from the server for " + m12136a.getLabel() + " ad unit " + m12138b);
        }
        AbstractC2817t7.m15177a(m12138b, m12136a, this.f24695h, this.f25138a);
        JSONObject jSONObject = JsonUtils.getJSONObject(this.f24695h, "settings", new JSONObject());
        long j = JsonUtils.getLong(jSONObject, "alfdcs", 0L);
        if (AbstractC2501a4.m11541a(this.f24695h, m12138b, this.f25138a)) {
            maxErrorImpl = new MaxErrorImpl(MaxErrorCode.INVALID_AD_UNIT_ID, AbstractC8323vk.m35203n("Ad Unit ID ", m12138b, " is invalid or disabled.\nMake sure to use an Ad Unit ID from the MAX dashboard that is enabled and configured for the current application.\nFor more information, see https://support.axon.ai/en/max/getting-started#step-2-create-an-ad-unit\nNote: New ad units cannot load ads until 30-60 minutes after they are created"));
            if (AbstractC2817t7.m15214c(this.f25138a) && ((Boolean) this.f25138a.m14652a(C2548c5.f23485H6)).booleanValue()) {
                j = 0;
            }
        } else {
            maxErrorImpl = new MaxErrorImpl(204, "MAX returned no eligible ads from any mediated networks for this app/device");
        }
        if (j <= 0) {
            m12902b(maxErrorImpl);
            return;
        }
        long millis = TimeUnit.SECONDS.toMillis(j);
        RunnableC6909J0 runnableC6909J0 = new RunnableC6909J0(22, this, maxErrorImpl);
        if (JsonUtils.getBoolean(jSONObject, "alfdcs_iba", Boolean.FALSE).booleanValue()) {
            C2603i0.m12537a(millis, this.f25138a, runnableC6909J0);
        } else {
            AppLovinSdkUtils.runOnUiThreadDelayed(runnableC6909J0, millis);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public /* synthetic */ void m12906e() {
        AbstractC2817t7.m15178a("MAX SDK Not Initialized In Test Mode", "Test ads may not load. Please force close and restart the app if you experience issues.", this.f25138a.m14714w0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12895a(AbstractC2546c3 abstractC2546c3, int i) {
        this.f25138a.m14677c0().m15063c(abstractC2546c3);
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f24700m;
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f25140c;
            String str = this.f25139b;
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(elapsedRealtime, "Waterfall loaded in ", "ms from ");
            m4815v.append(abstractC2546c3.m13572c());
            m4815v.append(" for ");
            m4815v.append(this.f24694g.m12136a().getLabel());
            m4815v.append(" ad unit ");
            m4815v.append(this.f24694g.m12138b());
            c2803p.m15054d(str, m4815v.toString());
        }
        abstractC2546c3.m11944a(new MaxAdWaterfallInfoImpl(abstractC2546c3, elapsedRealtime, this.f24701n, this.f24699l));
        AbstractC2850x2.m15629f(this.f24697j, abstractC2546c3);
        if (((Boolean) this.f25138a.m14652a(AbstractC2833v3.f26176P8)).booleanValue() && abstractC2546c3.getFormat().isFullscreenAd() && !AbstractC2501a4.m11545b(abstractC2546c3)) {
            m12894a(i);
        }
    }

    /* renamed from: a */
    private void m12894a(int i) {
        AbstractC2546c3 abstractC2546c3;
        String m12138b = this.f24694g.m12138b();
        MaxAdFormat m12136a = this.f24694g.m12136a();
        int size = this.f24696i.size();
        do {
            i++;
            if (i < size) {
                abstractC2546c3 = (AbstractC2546c3) this.f24696i.get(i);
            } else {
                if (C2803p.m15039a()) {
                    this.f25140c.m15050a(this.f25139b, "No available ad in waterfall for failover cache");
                }
                HashMap<String, String> hashMap = CollectionUtils.hashMap("ad_unit_id", m12138b);
                CollectionUtils.putStringIfValid("ad_format", m12136a.getLabel(), hashMap);
                this.f25138a.m14637R().m12568d(C2595h2.f24247G0, hashMap);
                return;
            }
        } while (!AbstractC2501a4.m11545b(abstractC2546c3));
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Loading ad for failover cache");
        }
        this.f25138a.m14637R().m12092a(C2595h2.f24249H0, abstractC2546c3);
        m12896a(abstractC2546c3, m12138b, m12136a);
    }

    /* renamed from: a */
    private void m12896a(AbstractC2546c3 abstractC2546c3, String str, MaxAdFormat maxAdFormat) {
        ((C2586g3) abstractC2546c3).m12349a(true);
        Context context = (Context) this.f24698k.get();
        this.f25138a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2854x6(this.f25138a, "loadFailoverAd", new RunnableC8319vg(this, str, abstractC2546c3, context instanceof Activity ? (Activity) context : this.f25138a.m14714w0(), maxAdFormat)), C2609i6.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public /* synthetic */ void m12900a(String str, AbstractC2546c3 abstractC2546c3, Activity activity, MaxAdFormat maxAdFormat) {
        this.f25138a.m14650Z().loadThirdPartyMediatedAd(str, abstractC2546c3, activity, new a(null, maxAdFormat));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void m12902b(MaxError maxError) {
        ArrayList arrayList = new ArrayList(this.f24701n.size());
        for (MaxNetworkResponseInfo maxNetworkResponseInfo : this.f24701n) {
            if (maxNetworkResponseInfo.getAdLoadState() == MaxNetworkResponseInfo.AdLoadState.FAILED_TO_LOAD) {
                arrayList.add(maxNetworkResponseInfo);
            }
        }
        if (!CollectionUtils.isEmpty(arrayList)) {
            StringBuilder sb = new StringBuilder("======FAILED AD LOADS======\n");
            int i = 0;
            while (i < arrayList.size()) {
                MaxNetworkResponseInfo maxNetworkResponseInfo2 = (MaxNetworkResponseInfo) arrayList.get(i);
                i++;
                sb.append(i);
                sb.append(") ");
                sb.append(maxNetworkResponseInfo2.getMediatedNetwork().getName());
                sb.append("\n..code: ");
                sb.append(maxNetworkResponseInfo2.getError().getCode());
                sb.append("\n..message: ");
                sb.append(maxNetworkResponseInfo2.getError().getMessage());
                sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            }
            ((MaxErrorImpl) maxError).setAdLoadFailureInfo(sb.toString());
        }
        String m12138b = this.f24694g.m12138b();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.f24700m;
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f25140c;
            String str = this.f25139b;
            StringBuilder m4815v = AbstractC9327Mm1.m4815v(elapsedRealtime, "Waterfall failed in ", "ms for ");
            m4815v.append(this.f24694g.m12136a().getLabel());
            m4815v.append(" ad unit ");
            m4815v.append(m12138b);
            m4815v.append(" with error: ");
            m4815v.append(maxError);
            c2803p.m15054d(str, m4815v.toString());
        }
        ((MaxErrorImpl) maxError).setWaterfall(new MaxAdWaterfallInfoImpl(null, JsonUtils.getString(this.f24695h, "waterfall_name", ""), JsonUtils.getString(this.f24695h, "waterfall_test_name", ""), elapsedRealtime, this.f24701n, this.f24694g, JsonUtils.optList(JsonUtils.getJSONArray(this.f24695h, "mwf_info_urls", null), Collections.EMPTY_LIST), this.f24699l, JsonUtils.getString(this.f24695h, "event_id", "")));
        AbstractC2850x2.m15547a(this.f24697j, m12138b, maxError);
    }
}
