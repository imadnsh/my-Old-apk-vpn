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
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import p000.AbstractC8323vk;
import p000.AbstractC8432xM;
import p000.GD0;

/* renamed from: com.applovin.impl.mediation.e */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C2680e {

    /* renamed from: a */
    private final C2782l f25008a;

    /* renamed from: b */
    private final Map f25009b = new HashMap(4);

    /* renamed from: c */
    private final Object f25010c = new Object();

    /* renamed from: d */
    private final Map f25011d = new HashMap(4);

    /* renamed from: e */
    private final Object f25012e = new Object();

    /* renamed from: f */
    private final Map f25013f = Collections.synchronizedMap(new HashMap(4));

    /* renamed from: g */
    private final Map f25014g = new HashMap();

    /* renamed from: h */
    private final Object f25015h = new Object();

    /* renamed from: com.applovin.impl.mediation.e$a */
    public class a implements C2825u5.b {

        /* renamed from: a */
        final /* synthetic */ long f25016a;

        /* renamed from: b */
        final /* synthetic */ Map f25017b;

        /* renamed from: c */
        final /* synthetic */ String f25018c;

        /* renamed from: d */
        final /* synthetic */ C2566e3 f25019d;

        /* renamed from: e */
        final /* synthetic */ Context f25020e;

        /* renamed from: f */
        final /* synthetic */ AbstractC2671a.a f25021f;

        public a(long j, Map map, String str, C2566e3 c2566e3, Context context, AbstractC2671a.a aVar) {
            this.f25016a = j;
            this.f25017b = map;
            this.f25018c = str;
            this.f25019d = c2566e3;
            this.f25020e = context;
            this.f25021f = aVar;
        }

        @Override // com.applovin.impl.C2825u5.b
        /* renamed from: a */
        public void mo13289a(JSONArray jSONArray) {
            this.f25017b.put("sct_ms", Long.valueOf(SystemClock.elapsedRealtime() - this.f25016a));
            this.f25017b.put("calfc", Integer.valueOf(C2680e.this.m13340b(this.f25018c)));
            C2503a6 c2503a6 = new C2503a6(this.f25019d, jSONArray, this.f25020e, C2680e.this.f25008a, this.f25021f);
            if (((Boolean) C2680e.this.f25008a.m14652a(AbstractC2833v3.f26148B8)).booleanValue()) {
                C2680e.this.f25008a.m14706s0().m12642a((AbstractRunnableC2695n5) c2503a6, C2609i6.b.MEDIATION);
            } else {
                C2680e.this.f25008a.m14706s0().m12641a(c2503a6);
            }
        }
    }

    /* renamed from: com.applovin.impl.mediation.e$b */
    public static class b implements AbstractC2671a.a {

        /* renamed from: a */
        private final C2782l f25023a;

        /* renamed from: b */
        private final WeakReference f25024b;

        /* renamed from: c */
        private final C2680e f25025c;

        /* renamed from: d */
        private final c f25026d;

        /* renamed from: e */
        private final MaxAdFormat f25027e;

        /* renamed from: f */
        private final Map f25028f;

        /* renamed from: g */
        private final Map f25029g;

        /* renamed from: h */
        private final Map f25030h;

        /* renamed from: i */
        private final int f25031i;

        /* renamed from: j */
        private long f25032j;

        /* renamed from: k */
        private long f25033k;

        public /* synthetic */ b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j2, C2680e c2680e, C2782l c2782l, Context context, a aVar) {
            this(map, map2, map3, cVar, maxAdFormat, j, j2, c2680e, c2782l, context);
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
            this.f25025c.m13343d(str);
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.f25032j;
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) maxError.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                maxError2 = maxError;
                this.f25023a.m14650Z().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, maxError2, this.f25033k, elapsedRealtime);
            } else {
                maxError2 = maxError;
            }
            boolean z = maxError2.getCode() == -5603 && AbstractC2817t7.m15214c(this.f25023a) && ((Boolean) this.f25023a.m14652a(C2548c5.f23485H6)).booleanValue();
            if (this.f25023a.m14665a(AbstractC2833v3.f26209v8, this.f25027e) && this.f25026d.f25036c < this.f25031i && !z) {
                c.m13354e(this.f25026d);
                int pow = (int) Math.pow(2.0d, this.f25026d.f25036c);
                AppLovinSdkUtils.runOnUiThreadDelayed(new RunnableC2684i(this, pow, str, 1), TimeUnit.SECONDS.toMillis(pow));
                return;
            }
            this.f25026d.f25036c = 0;
            this.f25026d.f25035b.set(false);
            if (this.f25026d.f25037d != null) {
                MaxErrorImpl maxErrorImpl = (MaxErrorImpl) maxError2;
                maxErrorImpl.setLoadTag(this.f25026d.f25034a);
                maxErrorImpl.setRequestLatencyMillis(elapsedRealtime);
                AbstractC2850x2.m15547a(this.f25026d.f25037d, str, maxError2);
                this.f25026d.f25037d = null;
            }
        }

        @Override // com.applovin.mediation.MaxAdListener
        public void onAdLoaded(MaxAd maxAd) {
            int sizeSafely;
            AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) maxAd;
            abstractC2546c3.m11955i(this.f25026d.f25034a);
            abstractC2546c3.m11942a(SystemClock.elapsedRealtime() - this.f25032j);
            MaxAdWaterfallInfoImpl maxAdWaterfallInfoImpl = (MaxAdWaterfallInfoImpl) abstractC2546c3.getWaterfall();
            if (maxAdWaterfallInfoImpl != null) {
                this.f25023a.m14650Z().processWaterfallInfoPostback(maxAdWaterfallInfoImpl, null, this.f25033k, abstractC2546c3.getRequestLatencyMillis());
            }
            this.f25025c.m13332a(maxAd.getAdUnitId());
            this.f25026d.f25036c = 0;
            if (this.f25026d.f25037d == null) {
                this.f25025c.m13328a(abstractC2546c3);
                this.f25026d.f25035b.set(false);
                int m11929O = abstractC2546c3.m11929O();
                synchronized (this.f25025c.f25012e) {
                    sizeSafely = CollectionUtils.getSizeSafely((Queue) this.f25025c.f25011d.get(maxAd.getAdUnitId()));
                }
                if (sizeSafely < m11929O) {
                    int i = sizeSafely + 1;
                    this.f25023a.m14635Q();
                    if (C2803p.m15039a()) {
                        this.f25023a.m14635Q().m15050a("MediationAdLoadManagerV2", GD0.m2524f(i, "Preloading waterfall ", m11929O, " of "));
                    }
                    m13347a(maxAd);
                    return;
                }
                return;
            }
            abstractC2546c3.m11917B().m13440c().m13108a(this.f25026d.f25037d);
            this.f25026d.f25037d.onAdLoaded(abstractC2546c3);
            this.f25025c.f25013f.put(maxAd.getAdUnitId(), abstractC2546c3);
            if (abstractC2546c3.m11932R().endsWith("load")) {
                this.f25026d.f25037d.onAdRevenuePaid(abstractC2546c3);
            }
            this.f25026d.f25037d = null;
            if ((!this.f25023a.m14674c(AbstractC2833v3.f26203p8).contains(maxAd.getAdUnitId()) && !this.f25023a.m14665a(AbstractC2833v3.f26202o8, maxAd.getFormat())) || this.f25023a.m14710u0().m12941c() || this.f25023a.m14710u0().m12942d()) {
                this.f25026d.f25035b.set(false);
                return;
            }
            int m11929O2 = abstractC2546c3.m11929O();
            this.f25023a.m14635Q();
            if (C2803p.m15039a()) {
                this.f25023a.m14635Q().m15050a("MediationAdLoadManagerV2", "Preloading waterfall 1 of " + m11929O2);
            }
            m13347a(maxAd);
        }

        @Override // com.applovin.mediation.MaxAdRequestListener
        public void onAdRequestStarted(String str) {
        }

        @Override // com.applovin.mediation.MaxAdRevenueListener
        public void onAdRevenuePaid(MaxAd maxAd) {
        }

        private b(Map map, Map map2, Map map3, c cVar, MaxAdFormat maxAdFormat, long j, long j2, C2680e c2680e, C2782l c2782l, Context context) {
            this.f25023a = c2782l;
            this.f25024b = new WeakReference(context);
            this.f25025c = c2680e;
            this.f25026d = cVar;
            this.f25027e = maxAdFormat;
            this.f25029g = map2;
            this.f25028f = map;
            this.f25030h = map3;
            this.f25032j = j;
            this.f25033k = j2;
            if (CollectionUtils.getBoolean(map2, "disable_auto_retries")) {
                this.f25031i = -1;
            } else if (maxAdFormat.isAdViewAd() && CollectionUtils.getBoolean(map2, "auto_refresh_stopped")) {
                this.f25031i = Math.min(2, ((Integer) c2782l.m14652a(AbstractC2833v3.f26208u8)).intValue());
            } else {
                this.f25031i = ((Integer) c2782l.m14652a(AbstractC2833v3.f26208u8)).intValue();
            }
        }

        /* renamed from: a */
        private void m13347a(MaxAd maxAd) {
            Context context = (Context) this.f25024b.get();
            if (context == null) {
                context = C2782l.m14609p();
            }
            Context context2 = context;
            this.f25032j = SystemClock.elapsedRealtime();
            this.f25033k = System.currentTimeMillis();
            this.f25030h.put("art", EnumC2602i.SEQUENTIAL_OR_PRECACHE.m12536b());
            this.f25025c.m13333a(maxAd.getAdUnitId(), maxAd.getFormat(), this.f25028f, this.f25029g, this.f25030h, context2, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public /* synthetic */ void m13345a(int i, String str) {
            this.f25029g.put("retry_delay_sec", Integer.valueOf(i));
            this.f25029g.put("retry_attempt", Integer.valueOf(this.f25026d.f25036c));
            Context context = (Context) this.f25024b.get();
            if (context == null) {
                context = C2782l.m14609p();
            }
            Context context2 = context;
            this.f25030h.put("art", EnumC2602i.EXPONENTIAL_RETRY.m12536b());
            this.f25030h.put("era", Integer.valueOf(this.f25026d.f25036c));
            this.f25033k = System.currentTimeMillis();
            this.f25025c.m13333a(str, this.f25027e, this.f25028f, this.f25029g, this.f25030h, context2, this);
        }
    }

    /* renamed from: com.applovin.impl.mediation.e$c */
    public static class c {

        /* renamed from: a */
        private final String f25034a;

        /* renamed from: b */
        private final AtomicBoolean f25035b;

        /* renamed from: c */
        private int f25036c;

        /* renamed from: d */
        private volatile AbstractC2671a.a f25037d;

        public /* synthetic */ c(String str, a aVar) {
            this(str);
        }

        /* renamed from: e */
        public static /* synthetic */ int m13354e(c cVar) {
            int i = cVar.f25036c;
            cVar.f25036c = i + 1;
            return i;
        }

        private c(String str) {
            this.f25035b = new AtomicBoolean();
            this.f25034a = str;
        }
    }

    public C2680e(C2782l c2782l) {
        this.f25008a = c2782l;
    }

    /* renamed from: b */
    private String m13334b(String str, String str2) {
        StringBuilder m35205p = AbstractC8323vk.m35205p(str);
        m35205p.append(str2 != null ? "-".concat(str2) : "");
        return m35205p.toString();
    }

    /* renamed from: f */
    private AbstractC2546c3 m13338f(String str) {
        synchronized (this.f25012e) {
            try {
                Queue queue = (Queue) this.f25011d.get(str);
                if (CollectionUtils.isEmpty(queue)) {
                    return null;
                }
                return (AbstractC2546c3) queue.poll();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public boolean m13344e(String str) {
        boolean z;
        synchronized (this.f25012e) {
            z = !CollectionUtils.isEmpty((Queue) this.f25011d.get(str));
        }
        return z;
    }

    /* renamed from: c */
    public Queue m13341c(String str) {
        ArrayDeque arrayDeque = new ArrayDeque();
        AbstractC2546c3 abstractC2546c3 = (AbstractC2546c3) this.f25013f.get(str);
        if (abstractC2546c3 != null) {
            arrayDeque.add(abstractC2546c3);
        }
        synchronized (this.f25010c) {
            try {
                Queue queue = (Queue) this.f25011d.get(str);
                if (queue != null) {
                    arrayDeque.addAll(queue);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayDeque;
    }

    /* renamed from: d */
    public void m13343d(String str) {
        synchronized (this.f25015h) {
            try {
                this.f25008a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f25008a.m14635Q().m15050a("MediationAdLoadManagerV2", "Incrementing ad load failures count for ad unit ID: " + str);
                }
                Integer num = (Integer) this.f25014g.get(str);
                if (num == null) {
                    num = 0;
                }
                this.f25014g.put(str, Integer.valueOf(num.intValue() + 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    public void m13339a(String str, String str2, MaxAdFormat maxAdFormat, EnumC2602i enumC2602i, Map map, Map map2, Context context, AbstractC2671a.a aVar) {
        AbstractC2546c3 m13338f = (this.f25008a.m14710u0().m12942d() || AbstractC2817t7.m15233h(C2782l.m14609p())) ? null : m13338f(str);
        if (m13338f != null) {
            m13338f.m11955i(str2);
            m13338f.m11917B().m13440c().m13108a(aVar);
            aVar.onAdLoaded(m13338f);
            this.f25013f.put(str, m13338f);
            if (m13338f.m11932R().endsWith("load")) {
                aVar.onAdRevenuePaid(m13338f);
            }
        }
        c m13326a = m13326a(str, str2);
        if (m13326a.f25035b.compareAndSet(false, true)) {
            if (m13338f == null) {
                m13326a.f25037d = aVar;
            }
            Map m35727m = AbstractC8432xM.m35727m();
            m35727m.put("art", enumC2602i.m12536b());
            if (StringUtils.isValidString(str2)) {
                m35727m.put("alt", str2);
            }
            m13333a(str, maxAdFormat, map, map2, m35727m, context, new b(map, map2, m35727m, m13326a, maxAdFormat, SystemClock.elapsedRealtime(), System.currentTimeMillis(), this, this.f25008a, context, null));
            return;
        }
        if (m13326a.f25037d != null && m13326a.f25037d != aVar) {
            C2803p.m15048j("MediationAdLoadManagerV2", "Attempting to load ad for same ad unit id (" + str + ") while another ad load is already in progress!");
        }
        m13326a.f25037d = aVar;
    }

    /* renamed from: b */
    public int m13340b(String str) {
        int intValue;
        synchronized (this.f25015h) {
            try {
                Integer num = (Integer) this.f25014g.get(str);
                intValue = num != null ? num.intValue() : 0;
            } catch (Throwable th) {
                throw th;
            }
        }
        return intValue;
    }

    /* renamed from: c */
    public void m13342c(String str, String str2) {
        synchronized (this.f25010c) {
            this.f25009b.remove(m13334b(str, str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13333a(String str, MaxAdFormat maxAdFormat, Map map, Map map2, Map map3, Context context, AbstractC2671a.a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        C2566e3 c2566e3 = new C2566e3(str, maxAdFormat, map, map2, map3, m13325a(str, maxAdFormat));
        this.f25008a.m14706s0().m12642a((AbstractRunnableC2695n5) new C2825u5(c2566e3, context, this.f25008a, new a(elapsedRealtime, map3, str, c2566e3, context, aVar)), C2609i6.b.MEDIATION);
    }

    /* renamed from: a */
    private C2592h m13325a(String str, MaxAdFormat maxAdFormat) {
        if (((Boolean) this.f25008a.m14652a(C2548c5.f23603W4)).booleanValue()) {
            C2860y3 m14667a0 = this.f25008a.m14667a0();
            C2842w3 c2842w3 = C2842w3.f26254e;
            Map m15795a = m14667a0.m15795a(c2842w3, C2851x3.m15655a(str));
            C2842w3.a aVar = C2842w3.a.SESSION;
            int m13324a = m13324a(m15795a, aVar);
            C2842w3.a aVar2 = C2842w3.a.INSTALL;
            int m13324a2 = m13324a(m15795a, aVar2);
            Map m15795a2 = this.f25008a.m14667a0().m15795a(c2842w3, C2851x3.m15654a(maxAdFormat));
            return new C2592h(m13324a, m13324a2, m13324a(m15795a2, aVar), m13324a(m15795a2, aVar2));
        }
        return new C2592h(-1, -1, -1, -1);
    }

    /* renamed from: a */
    private int m13324a(Map map, C2842w3.a aVar) {
        Long l;
        if (map == null || (l = (Long) map.get(aVar.m15500b())) == null) {
            return -1;
        }
        return l.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13328a(AbstractC2546c3 abstractC2546c3) {
        synchronized (this.f25012e) {
            try {
                Queue queue = (Queue) this.f25011d.get(abstractC2546c3.getAdUnitId());
                if (queue == null) {
                    queue = new ArrayDeque();
                    this.f25011d.put(abstractC2546c3.getAdUnitId(), queue);
                }
                queue.add(abstractC2546c3);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: a */
    private c m13326a(String str, String str2) {
        c cVar;
        synchronized (this.f25010c) {
            try {
                String m13334b = m13334b(str, str2);
                cVar = (c) this.f25009b.get(m13334b);
                if (cVar == null) {
                    cVar = new c(str2, null);
                    this.f25009b.put(m13334b, cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m13332a(String str) {
        synchronized (this.f25015h) {
            try {
                this.f25008a.m14635Q();
                if (C2803p.m15039a()) {
                    this.f25008a.m14635Q().m15050a("MediationAdLoadManagerV2", "Clearing ad load failures count for ad unit ID: " + str);
                }
                this.f25014g.remove(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
