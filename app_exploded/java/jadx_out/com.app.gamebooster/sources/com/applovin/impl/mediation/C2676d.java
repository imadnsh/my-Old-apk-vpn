package com.applovin.impl.mediation;

import android.content.Context;
import android.os.SystemClock;
import com.applovin.impl.AbstractC2546c3;
import com.applovin.impl.AbstractC2817t7;
import com.applovin.impl.AbstractC2833v3;
import com.applovin.impl.AbstractC2850x2;
import com.applovin.impl.AbstractRunnableC2695n5;
import com.applovin.impl.C2503a6;
import com.applovin.impl.C2548c5;
import com.applovin.impl.C2566e3;
import com.applovin.impl.C2592h;
import com.applovin.impl.C2609i6;
import com.applovin.impl.C2825u5;
import com.applovin.impl.C2842w3;
import com.applovin.impl.C2851x3;
import com.applovin.impl.C2860y3;
import com.applovin.impl.EnumC2602i;
import com.applovin.impl.mediation.ads.AbstractC2671a;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;

/* renamed from: com.applovin.impl.mediation.d */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2676d {

    /* renamed from: a */
    private final C2782l f24943a;

    /* renamed from: b */
    private final Map f24944b = new HashMap(4);

    /* renamed from: c */
    private final Object f24945c = new Object();

    /* renamed from: d */
    private final Map f24946d = new HashMap(4);

    /* renamed from: e */
    private final Object f24947e = new Object();

    /* renamed from: f */
    private final Map f24948f = new HashMap();

    /* renamed from: g */
    private final Object f24949g = new Object();

    /* renamed from: com.applovin.impl.mediation.d$a */
    public class a implements C2825u5.b {

        /* renamed from: a */
        final /* synthetic */ long f24950a;

        /* renamed from: b */
        final /* synthetic */ Map f24951b;

        /* renamed from: c */
        final /* synthetic */ String f24952c;

        /* renamed from: d */
        final /* synthetic */ C2566e3 f24953d;

        /* renamed from: e */
        final /* synthetic */ Context f24954e;

        /* renamed from: f */
        final /* synthetic */ AbstractC2671a.a f24955f;

        public a(long j, Map map, String str, C2566e3 c2566e3, Context context, AbstractC2671a.a aVar) {
            this.f24950a = j;
            this.f24951b = map;
            this.f24952c = str;
            this.f24953d = c2566e3;
            this.f24954e = context;
            this.f24955f = aVar;
        }

        @Override // com.applovin.impl.C2825u5.b
        /* renamed from: a */
        public void mo13289a(JSONArray jSONArray) {
            this.f24951b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f24950a));
            this.f24951b.put("calfc", Integer.valueOf(C2676d.this.m13286b(this.f24952c)));
            C2503a6 c2503a6 = new C2503a6(this.f24953d, jSONArray, this.f24954e, C2676d.this.f24943a, this.f24955f);
            if (((Boolean) C2676d.this.f24943a.m14652a(AbstractC2833v3.f26148B8)).booleanValue()) {
                C2676d.this.f24943a.m14706s0().m12642a((AbstractRunnableC2695n5) c2503a6, C2609i6.b.MEDIATION);
            } else {
                C2676d.this.f24943a.m14706s0().m12641a(c2503a6);
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.d$b */
    public static class b implements AbstractC2671a.a {

        /* renamed from: a */
        private final C2782l f24957a;

        /* renamed from: b */
        private final WeakReference f24958b;

        /* renamed from: c */
        private final C2676d f24959c;

        /* renamed from: d */
        private final c f24960d;

        /* renamed from: e */
        private final MaxAdFormat f24961e;

        /* renamed from: f */
        private final Map f24962f;

        /* renamed from: g */
        private final Map f24963g;

        /* renamed from: h */
        private final Map f24964h;

        /* renamed from: i */
        private final int f24965i;

        /* renamed from: j */
        private long f24966j;

        /* renamed from: k */
        private long f24967k;

        public /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j2, C2676d c2676d, C2782l c2782l, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j, j2, c2676d, c2782l, context);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdClicked(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayFailed(MaxAd maxAd, MaxError maxError) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdDisplayed(MaxAd maxAd) {
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdHidden(MaxAd maxAd) {
            throw new IllegalStateException("Wrong callback invoked for ad: " + maxAd);
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoadFailed(String str, MaxError maxError) {
            MaxError maxError2;
            this.f24959c.m13282c(str);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f24966j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                maxError2 = maxError;
                this.f24957a.m14650Z().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, maxError2, this.f24967k, elapsedRealtime);
            } else {
                maxError2 = maxError;
            }
            boolean z = maxError2.getCode() == -5603 && AbstractC2817t7.m15214c(this.f24957a) && ((Boolean) this.f24957a.m14652a(C2548c5.f23485H6)).booleanValue();
            if (this.f24957a.m14665a(AbstractC2833v3.f26209v8, this.f24961e) && this.f24960d.f24970c < this.f24965i && !z) {
                c.m13298e(this.f24960d);
                int pow = (int) Math.pow(2.0d, this.f24960d.f24970c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC2684i(this, pow, str, 0), TimeUnit.SECONDS.toMillis(pow));
                return;
            }
            this.f24960d.f24970c = 0;
            this.f24960d.f24969b.set(false);
            if (this.f24960d.f24971d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError2;
                maxErrorImpl.setLoadTag(this.f24960d.f24968a);
                maxErrorImpl.setRequestLatencyMillis(elapsedRealtime);
                AbstractC2850x2.m15547a(this.f24960d.f24971d, str, maxError2);
                this.f24960d.f24971d = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) maxAd;
            abstractC2546c3.m11955i(this.f24960d.f24968a);
            abstractC2546c3.m11942a(SystemClock.elapsedRealtime() - this.f24966j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) abstractC2546c3.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f24957a.m14650Z().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, null, this.f24967k, abstractC2546c3.getRequestLatencyMillis());
            }
            this.f24959c.m13278a(maxAd.getAdUnitId());
            this.f24960d.f24970c = 0;
            if (this.f24960d.f24971d == null) {
                this.f24959c.m13274a(abstractC2546c3);
                this.f24960d.f24969b.set(false);
                return;
            }
            abstractC2546c3.m11917B().m13440c().m13108a(this.f24960d.f24971d);
            this.f24960d.f24971d.onAdLoaded(abstractC2546c3);
            if (abstractC2546c3.m11932R().endsWith("load")) {
                this.f24960d.f24971d.onAdRevenuePaid(abstractC2546c3);
            }
            this.f24960d.f24971d = null;
            if (((Boolean) this.f24957a.m14652a(AbstractC2833v3.f26205r8)).booleanValue() || !this.f24959c.m13285a(maxAd)) {
                this.f24960d.f24969b.set(false);
                return;
            }
            Context context = (Context) this.f24958b.get();
            if (context == null) {
                context = C2782l.m14609p();
            }
            Context context2 = context;
            this.f24966j = SystemClock.elapsedRealtime();
            this.f24967k = System.currentTimeMillis();
            this.f24964h.put("art", EnumC2602i.SEQUENTIAL_OR_PRECACHE.m12536b());
            this.f24959c.m13279a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f24962f, this.f24963g, this.f24964h, context2, this);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j2, C2676d c2676d, C2782l c2782l, Context context) {
            this.f24957a = c2782l;
            this.f24958b = new WeakReference(context);
            this.f24959c = c2676d;
            this.f24960d = cVar;
            this.f24961e = maxAdFormat;
            this.f24963g = map2;
            this.f24962f = map;
            this.f24964h = map3;
            this.f24966j = j;
            this.f24967k = j2;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.f24965i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.f24965i = Math.min(2, ((Integer) c2782l.m14652a(AbstractC2833v3.f26208u8)).intValue());
            } else {
                this.f24965i = ((Integer) c2782l.m14652a(AbstractC2833v3.f26208u8)).intValue();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13290a(int i, String str) {
            this.f24963g.put("retry_delay_sec", Integer.valueOf(i));
            this.f24963g.put("retry_attempt", Integer.valueOf(this.f24960d.f24970c));
            Context context = (Context) this.f24958b.get();
            if (context == null) {
                context = C2782l.m14609p();
            }
            Context context2 = context;
            this.f24964h.put("art", EnumC2602i.EXPONENTIAL_RETRY.m12536b());
            this.f24964h.put("era", Integer.valueOf(this.f24960d.f24970c));
            this.f24967k = System.currentTimeMillis();
            this.f24959c.m13279a(str, this.f24961e, this.f24962f, this.f24963g, this.f24964h, context2, this);
        }
    }

    /* renamed from: com.applovin.impl.mediation.d$c */
    public static class c {

        /* renamed from: a */
        private final String f24968a;

        /* renamed from: b */
        private final AtomicBoolean f24969b;

        /* renamed from: c */
        private int f24970c;

        /* renamed from: d */
        private volatile AbstractC2671a.a f24971d;

        public /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        /* renamed from: e */
        public static /* synthetic */ int m13298e(c cVar) {
            int i = cVar.f24970c;
            cVar.f24970c = i + 1;
            return i;
        }

        private c(String str) {
            this.f24969b = new AtomicBoolean();
            this.f24968a = str;
        }
    }

    public C2676d(C2782l c2782l) {
        this.f24943a = c2782l;
    }

    /* renamed from: b */
    private String m13280b(String str, String str2) {
        StringBuilder m35205p = AbstractC8323vk.m35205p(str);
        m35205p.append(str2 != null ? "-".concat(str2) : "");
        return m35205p.toString();
    }

    /* renamed from: e */
    private AbstractC2546c3 m13283e(String str) {
        AbstractC2546c3 abstractC2546c3;
        synchronized (this.f24947e) {
            abstractC2546c3 = (AbstractC2546c3) this.f24946d.get(str);
            this.f24946d.remove(str);
        }
        return abstractC2546c3;
    }

    /* renamed from: c */
    public void m13287c(String str, String str2) {
        synchronized (this.f24945c) {
            this.f24944b.remove(m13280b(str, str2));
        }
    }

    /* renamed from: d */
    public boolean m13288d(String str) {
        boolean z;
        synchronized (this.f24947e) {
            z = this.f24946d.get(str) != null;
        }
        return z;
    }

    /* renamed from: a */
    public void m13284a(String str, String str2, MaxAdFormat maxAdFormat, EnumC2602i enumC2602i, Map map, Map map2, Context context, AbstractC2671a.a aVar) {
        AbstractC2546c3 abstractC2546c3;
        if (this.f24943a.m14710u0().m12942d() || AbstractC2817t7.m15233h(C2782l.m14609p())) {
            abstractC2546c3 = null;
        } else if (aVar == null && m13288d(str)) {
            return;
        } else {
            abstractC2546c3 = m13283e(str);
        }
        if (abstractC2546c3 != null) {
            abstractC2546c3.m11955i(str2);
            abstractC2546c3.m11917B().m13440c().m13108a(aVar);
            aVar.onAdLoaded(abstractC2546c3);
            if (abstractC2546c3.m11932R().endsWith("load")) {
                aVar.onAdRevenuePaid(abstractC2546c3);
            }
            if (((Boolean) this.f24943a.m14652a(AbstractC2833v3.f26205r8)).booleanValue() && m13285a((MaxAd) abstractC2546c3)) {
                return;
            }
        }
        c m13272a = m13272a(str, str2);
        if (m13272a.f24969b.compareAndSet(false, true)) {
            if (abstractC2546c3 == null) {
                m13272a.f24971d = aVar;
            }
            Map m35727m = AbstractC8432xM.m35727m();
            m35727m.put("art", enumC2602i.m12536b());
            if (StringUtils.isValidString(str2)) {
                m35727m.put("alt", str2);
            }
            m13279a(str, maxAdFormat, map, map2, m35727m, context, new b(map, map2, m35727m, m13272a, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f24943a, context, null));
            return;
        }
        if (m13272a.f24971d != null && m13272a.f24971d != aVar) {
            C2803p.m15048j("MediationAdLoadManager", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
        }
        m13272a.f24971d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m13282c(String str) {
        synchronized (this.f24949g) {
            try {
                this.f24943a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24943a.m14635Q().m15050a("MediationAdLoadManager", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f24948f.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f24948f.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: b */
    public int m13286b(String str) {
        int intValue;
        synchronized (this.f24949g) {
            try {
                Integer num = (Integer) this.f24948f.get(str);
                intValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13279a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, AbstractC2671a.a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C2566e3 c2566e3 = new C2566e3(str, maxAdFormat, map, map2, map3, m13271a(str, maxAdFormat));
        this.f24943a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2825u5(c2566e3, context, this.f24943a, new a(elapsedRealtime, map3, str, c2566e3, context, aVar)), C2609i6.b.MEDIATION);
    }

    /* renamed from: a */
    private C2592h m13271a(String str, MaxAdFormat maxAdFormat) {
        if (((Boolean) this.f24943a.m14652a(C2548c5.f23603W4)).booleanValue()) {
            C2860y3 m14667a0 = this.f24943a.m14667a0();
            C2842w3 c2842w3 = C2842w3.f26254e;
            Map m15795a = m14667a0.m15795a(c2842w3, C2851x3.m15655a(str));
            C2842w3.a aVar = C2842w3.a.SESSION;
            int m13270a = m13270a(m15795a, aVar);
            C2842w3.a aVar2 = C2842w3.a.INSTALL;
            int m13270a2 = m13270a(m15795a, aVar2);
            Map m15795a2 = this.f24943a.m14667a0().m15795a(c2842w3, C2851x3.m15654a(maxAdFormat));
            return new C2592h(m13270a, m13270a2, m13270a(m15795a2, aVar), m13270a(m15795a2, aVar2));
        }
        return new C2592h(-1, -1, -1, -1);
    }

    /* renamed from: a */
    private int m13270a(Map map, C2842w3.a aVar) {
        Long l;
        if (map == null || (l = (Long) map.get(aVar.m15500b())) == null) {
            return -1;
        }
        return l.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13274a(AbstractC2546c3 abstractC2546c3) {
        synchronized (this.f24947e) {
            try {
                if (this.f24946d.containsKey(abstractC2546c3.getAdUnitId())) {
                    C2803p.m15046h("AppLovinSdk", "Ad in cache already: " + abstractC2546c3.getAdUnitId());
                }
                this.f24946d.put(abstractC2546c3.getAdUnitId(), abstractC2546c3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private c m13272a(String str, String str2) {
        c cVar;
        synchronized (this.f24945c) {
            try {
                String m13280b = m13280b(str, str2);
                cVar = (c) this.f24944b.get(m13280b);
                if (cVar == null) {
                    cVar = new c(str2, null);
                    this.f24944b.put(m13280b, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13278a(String str) {
        synchronized (this.f24949g) {
            try {
                this.f24943a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f24943a.m14635Q().m15050a("MediationAdLoadManager", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f24948f.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public boolean m13285a(MaxAd maxAd) {
        return ((!this.f24943a.m14674c(AbstractC2833v3.f26203p8).contains(maxAd.getAdUnitId()) && !this.f24943a.m14665a(AbstractC2833v3.f26202o8, maxAd.getFormat())) || this.f24943a.m14710u0().m12941c() || this.f24943a.m14710u0().m12942d()) ? false : true;
    }
}
