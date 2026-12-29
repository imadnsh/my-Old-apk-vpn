package com.applovin.impl;

import android.net.Uri;
import android.os.SystemClock;
import com.applovin.impl.AbstractC2732q5;
import com.applovin.impl.C2563e0;
import com.applovin.impl.C2609i6;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p011ad.C2769a;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import io.sentry.android.core.RunnableC7022t;
import io.sentry.util.C7391g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.r5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C2742r5 extends AbstractC2732q5 {

    /* renamed from: r */
    private final C2769a f25383r;

    /* renamed from: s */
    private final long f25384s;

    /* renamed from: t */
    private boolean f25385t;

    /* renamed from: u */
    private boolean f25386u;

    /* renamed from: com.applovin.impl.r5$a */
    public class a implements C2563e0.a {
        public a() {
        }

        @Override // com.applovin.impl.C2563e0.a
        /* renamed from: a */
        public void mo12047a(Uri uri) {
            if (uri != null) {
                C2742r5.this.f25383r.m14254q1();
                C2742r5.this.f25383r.m14238a(uri);
            }
        }
    }

    /* renamed from: com.applovin.impl.r5$b */
    public class b implements AbstractC2732q5.c {
        public b() {
        }

        @Override // com.applovin.impl.AbstractC2732q5.c
        /* renamed from: a */
        public void mo13856a(String str) {
            C2742r5.this.f25383r.m14240d(C2742r5.this.m13986c(str));
            C2742r5.this.f25383r.m14359b(true);
            C2803p c2803p = C2742r5.this.f25140c;
            if (C2803p.m15039a()) {
                C2742r5 c2742r5 = C2742r5.this;
                c2742r5.f25140c.m15050a(c2742r5.f25139b, "Finish caching non-video resources for ad #" + C2742r5.this.f25383r.getAdIdNumber());
            }
            C2742r5 c2742r52 = C2742r5.this;
            c2742r52.f25140c.m15056f(c2742r52.f25139b, "Ad updated with cachedHTML = " + C2742r5.this.f25383r.m14245h1());
        }
    }

    public C2742r5(C2769a c2769a, long j, C2782l c2782l, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheAppLovinAd", c2769a, c2782l, appLovinAdLoadListener);
        this.f25383r = c2769a;
        this.f25384s = j;
    }

    /* renamed from: j */
    private void m13987j() {
        if (m13855i()) {
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Caching non-optional HTML resources...");
        }
        this.f25383r.m14240d(m13986c(m13844a(this.f25383r.m14245h1(), this.f25383r.m14338V(), this.f25383r)));
        this.f25383r.m14359b(true);
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finish caching non-optional HTML resources for ad #" + this.f25383r.getAdIdNumber());
        }
        this.f25140c.m15056f(this.f25139b, "Ad HTML updated to reference locally cached non-optional resources = " + this.f25383r.m14245h1());
    }

    /* renamed from: k */
    private void m13988k() {
        Uri m13849b;
        if (m13855i() || (m13849b = m13849b(this.f25383r.m14252o1())) == null) {
            return;
        }
        this.f25383r.m14254q1();
        this.f25383r.m14238a(m13849b);
    }

    /* renamed from: l */
    private C2553d0 m13989l() {
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Caching HTML resources...");
        }
        return m13841a(this.f25383r.m14245h1(), this.f25383r.m14338V(), new b());
    }

    /* renamed from: m */
    private C2563e0 m13990m() {
        return m13842a(this.f25383r.m14252o1(), new a());
    }

    /* renamed from: n */
    private void m13991n() {
        if (m13855i()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f25383r.m14315J());
        arrayList.addAll(this.f25383r.m14364c0());
        if (CollectionUtils.isEmpty(arrayList)) {
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Caching optional HTML resources...");
        }
        String m14245h1 = this.f25383r.m14245h1();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Caching optional resource: ", str, this.f25140c, this.f25139b);
            }
            int m14835a = this.f25138a.m14624I().m14835a(str, this.f25313g);
            Map m12719a = AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g);
            String m14839a = this.f25138a.m14624I().m14839a(C2782l.m14609p(), str, this.f25383r.getCachePrefix(), this.f25383r.m14338V(), true, true, m14835a, this.f25315i, m12719a);
            if (StringUtils.isValidString(m14839a)) {
                if (C2803p.m15039a()) {
                    AbstractC13186t92.m34600r("Updating HTML with cached optional resource: ", m14839a, this.f25140c, this.f25139b);
                }
                this.f25383r.m14353a(m14839a, str);
                m14245h1 = m14245h1.replace(str, m14839a);
                this.f25383r.m14240d(m14245h1);
            } else {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Failed to cache optional resource: " + str);
                }
                m13848a(str, "cacheOptionalHtmlResource", m12719a);
            }
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finish caching optional HTML resources for ad #" + this.f25383r.getAdIdNumber());
        }
    }

    /* renamed from: o */
    private void m13992o() {
        Long l = (Long) this.f25138a.m14652a(C2548c5.f23631a1);
        if (l.longValue() <= 0) {
            mo13852e();
            return;
        }
        long m14242e1 = (this.f25383r.m14242e1() - l.longValue()) - (SystemClock.elapsedRealtime() - this.f25384s);
        if (m14242e1 > 0) {
            this.f25138a.m14706s0().m12643a(new C2854x6(this.f25138a, "delayAdLoadSuccessCallback", new RunnableC7022t(this, 23)), C2609i6.b.CACHING, m14242e1);
        } else {
            mo13852e();
        }
    }

    /* renamed from: b */
    public void m13993b(boolean z) {
        this.f25386u = z;
    }

    /* renamed from: c */
    public void m13994c(boolean z) {
        this.f25385t = z;
    }

    @Override // com.applovin.impl.AbstractC2732q5, java.lang.Runnable
    public void run() {
        super.run();
        boolean mo14235D0 = this.f25383r.mo14235D0();
        boolean z = this.f25386u;
        if (mo14235D0 || z) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Begin caching for streaming ad #" + this.f25383r.getAdIdNumber() + "...");
            }
            if (((Boolean) this.f25138a.m14652a(C2548c5.f23495J0)).booleanValue()) {
                ArrayList arrayList = new ArrayList();
                if (!mo14235D0) {
                    mo13852e();
                    C2553d0 m13989l = m13989l();
                    if (m13989l != null) {
                        arrayList.add(m13989l);
                    }
                } else if (this.f25385t) {
                    mo13852e();
                    C2553d0 m13989l2 = m13989l();
                    if (m13989l2 != null) {
                        arrayList.add(m13989l2);
                    }
                    C2563e0 m13990m = m13990m();
                    if (m13990m != null) {
                        arrayList.add(m13990m);
                    }
                } else {
                    C2553d0 m13989l3 = m13989l();
                    if (m13989l3 != null) {
                        m13845a(Arrays.asList(m13989l3));
                    }
                    mo13852e();
                    C2563e0 m13990m2 = m13990m();
                    if (m13990m2 != null) {
                        arrayList.add(m13990m2);
                    }
                }
                m13845a(arrayList);
                mo13852e();
            } else if (mo14235D0) {
                if (this.f25385t) {
                    mo13852e();
                }
                m13987j();
                if (!this.f25385t) {
                    mo13852e();
                }
                m13988k();
            } else {
                mo13852e();
                m13987j();
            }
        } else {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Begin processing for non-streaming ad #" + this.f25383r.getAdIdNumber() + "...");
            }
            if (this.f25383r.m14246i1() != null) {
                this.f25383r.m14246i1().m11984c(this.f25315i, new C7391g(this, 3));
                this.f25383r.m14246i1().m11982b();
            }
            if (((Boolean) this.f25138a.m14652a(C2548c5.f23495J0)).booleanValue()) {
                ArrayList arrayList2 = new ArrayList();
                C2553d0 m13989l4 = m13989l();
                if (m13989l4 != null) {
                    arrayList2.add(m13989l4);
                }
                C2563e0 m13990m3 = m13990m();
                if (m13990m3 != null) {
                    arrayList2.add(m13990m3);
                }
                m13845a(arrayList2);
                m13992o();
                if (this.f25383r.m14246i1() != null) {
                    this.f25383r.m14246i1().m11980a();
                }
                m13991n();
                mo13852e();
            } else {
                m13987j();
                m13988k();
                m13992o();
                if (this.f25383r.m14246i1() != null) {
                    this.f25383r.m14246i1().m11980a();
                }
                m13991n();
                mo13852e();
            }
        }
        m13854h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m13986c(String str) {
        if (AbstractC2817t7.m15237j(C2782l.m14609p())) {
            str = AbstractC2817t7.m15211c(str);
        }
        if (!this.f25383r.isOpenMeasurementEnabled()) {
            return str;
        }
        return this.f25138a.m14684g0().m13602a(str, AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g));
    }
}
