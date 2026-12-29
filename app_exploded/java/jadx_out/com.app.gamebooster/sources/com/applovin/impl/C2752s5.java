package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.applovin.impl.AbstractC2732q5;
import com.applovin.impl.C2551c8;
import com.applovin.impl.C2563e0;
import com.applovin.impl.C2827u7;
import com.applovin.impl.sdk.C2782l;
import com.applovin.impl.sdk.C2803p;
import com.applovin.impl.sdk.p011ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p000.AbstractC13186t92;

/* renamed from: com.applovin.impl.s5 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
class C2752s5 extends AbstractC2732q5 {

    /* renamed from: r */
    private final C2827u7 f25475r;

    /* renamed from: com.applovin.impl.s5$a */
    public class a implements C2563e0.a {

        /* renamed from: a */
        final /* synthetic */ C2551c8 f25476a;

        public a(C2551c8 c2551c8) {
            this.f25476a = c2551c8;
        }

        @Override // com.applovin.impl.C2563e0.a
        /* renamed from: a */
        public void mo12047a(Uri uri) {
            if (uri != null) {
                this.f25476a.m12009a(uri);
                C2752s5.this.f25475r.m14359b(true);
                return;
            }
            C2803p c2803p = C2752s5.this.f25140c;
            if (C2803p.m15039a()) {
                C2752s5 c2752s5 = C2752s5.this;
                c2752s5.f25140c.m15053b(c2752s5.f25139b, "Failed to cache static companion ad");
            }
        }
    }

    /* renamed from: com.applovin.impl.s5$b */
    public class b implements AbstractC2732q5.c {

        /* renamed from: a */
        final /* synthetic */ C2551c8 f25478a;

        public b(C2551c8 c2551c8) {
            this.f25478a = c2551c8;
        }

        @Override // com.applovin.impl.AbstractC2732q5.c
        /* renamed from: a */
        public void mo13856a(String str) {
            this.f25478a.m12010a(str);
            C2752s5.this.f25475r.m14359b(true);
        }
    }

    /* renamed from: com.applovin.impl.s5$c */
    public class c implements AbstractC2732q5.c {

        /* renamed from: a */
        final /* synthetic */ C2551c8 f25480a;

        public c(C2551c8 c2551c8) {
            this.f25480a = c2551c8;
        }

        @Override // com.applovin.impl.AbstractC2732q5.c
        /* renamed from: a */
        public void mo13856a(String str) {
            this.f25480a.m12010a(str);
            C2752s5.this.f25475r.m14359b(true);
        }
    }

    /* renamed from: com.applovin.impl.s5$d */
    public class d implements C2563e0.a {

        /* renamed from: a */
        final /* synthetic */ C2611i8 f25482a;

        public d(C2611i8 c2611i8) {
            this.f25482a = c2611i8;
        }

        @Override // com.applovin.impl.C2563e0.a
        /* renamed from: a */
        public void mo12047a(Uri uri) {
            if (uri != null) {
                C2803p c2803p = C2752s5.this.f25140c;
                if (C2803p.m15039a()) {
                    C2752s5 c2752s5 = C2752s5.this;
                    c2752s5.f25140c.m15050a(c2752s5.f25139b, "Video file successfully cached into: " + uri);
                }
                this.f25482a.m12666a(uri);
                return;
            }
            C2803p c2803p2 = C2752s5.this.f25140c;
            if (C2803p.m15039a()) {
                C2752s5 c2752s52 = C2752s5.this;
                c2752s52.f25140c.m15053b(c2752s52.f25139b, "Failed to cache video file: " + this.f25482a);
            }
        }
    }

    /* renamed from: com.applovin.impl.s5$e */
    public class e implements AbstractC2732q5.c {
        public e() {
        }

        @Override // com.applovin.impl.AbstractC2732q5.c
        /* renamed from: a */
        public void mo13856a(String str) {
            if (C2752s5.this.f25475r.isOpenMeasurementEnabled()) {
                str = C2752s5.this.f25138a.m14684g0().m13602a(str, AbstractC2615j2.m12719a((AppLovinAdImpl) C2752s5.this.f25313g));
            }
            C2752s5.this.f25475r.m15309d(str);
            C2803p c2803p = C2752s5.this.f25140c;
            if (C2803p.m15039a()) {
                C2752s5 c2752s5 = C2752s5.this;
                c2752s5.f25140c.m15050a(c2752s5.f25139b, "Finish caching HTML template " + C2752s5.this.f25475r.m15313i1() + " for ad #" + C2752s5.this.f25475r.getAdIdNumber());
            }
        }
    }

    public C2752s5(C2827u7 c2827u7, C2782l c2782l, AppLovinAdLoadListener appLovinAdLoadListener) {
        super("TaskCacheVastAd", c2827u7, c2782l, appLovinAdLoadListener);
        this.f25475r = c2827u7;
    }

    /* renamed from: c */
    private String m14113c(String str) {
        for (String str2 : StringUtils.getRegexMatches(StringUtils.match(str, (String) this.f25138a.m14652a(C2548c5.f23787r5)), 1)) {
            if (!TextUtils.isEmpty(str2)) {
                Uri m13840a = m13840a(str2, Collections.EMPTY_LIST, false);
                if (m13840a != null) {
                    str = str.replace(str2, m13840a.toString());
                    this.f25313g.m14353a(m13840a.toString(), str2);
                } else if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Failed to cache JavaScript resource: " + str2);
                }
            }
        }
        return str;
    }

    /* renamed from: j */
    private void m14114j() {
        if (m13855i()) {
            return;
        }
        if (!this.f25475r.m15323u1()) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Companion ad caching disabled. Skipping...");
                return;
            }
            return;
        }
        C2855x7 m15312g1 = this.f25475r.m15312g1();
        if (m15312g1 == null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "No companion ad provided. Skipping...");
                return;
            }
            return;
        }
        C2551c8 m15691e = m15312g1.m15691e();
        if (m15691e == null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Failed to retrieve non-video resources from companion ad. Skipping...");
                return;
            }
            return;
        }
        Uri m12012c = m15691e.m12012c();
        String uri = m12012c != null ? m12012c.toString() : "";
        String m12011b = m15691e.m12011b();
        if (!URLUtil.isValidUrl(uri) && !StringUtils.isValidString(m12011b)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15057k(this.f25139b, "Companion ad does not have any resources attached. Skipping...");
                return;
            }
            return;
        }
        if (m15691e.m12013d() == C2551c8.a.STATIC) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Caching static companion ad at " + uri + "...");
            }
            Uri m13840a = m13840a(uri, Collections.EMPTY_LIST, false);
            if (m13840a != null) {
                m15691e.m12009a(m13840a);
                this.f25475r.m14359b(true);
                return;
            } else {
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Failed to cache static companion ad");
                    return;
                }
                return;
            }
        }
        if (m15691e.m12013d() != C2551c8.a.HTML) {
            if (m15691e.m12013d() == C2551c8.a.IFRAME && C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Skip caching of iFrame resource...");
                return;
            }
            return;
        }
        if (!StringUtils.isValidString(uri)) {
            if (C2803p.m15039a()) {
                AbstractC13186t92.m34600r("Caching provided HTML for companion ad. No fetch required. HTML: ", m12011b, this.f25140c, this.f25139b);
            }
            if (((Boolean) this.f25138a.m14652a(C2548c5.f23778q5)).booleanValue()) {
                m12011b = m14113c(m12011b);
            }
            m15691e.m12010a(m13844a(m12011b, Collections.EMPTY_LIST, this.f25475r));
            this.f25475r.m14359b(true);
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Begin caching HTML companion ad. Fetching from " + uri + "...");
        }
        String m13851c = m13851c(uri, (List) null, false);
        if (StringUtils.isValidString(m13851c)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "HTML fetched. Caching HTML now...");
            }
            m15691e.m12010a(m13844a(m13851c, Collections.EMPTY_LIST, this.f25475r));
            this.f25475r.m14359b(true);
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Unable to load companion ad resources from " + uri);
        }
    }

    /* renamed from: k */
    private void m14115k() {
        if (m13855i() || !AbstractC2591g8.m12453a(this.f25475r)) {
            return;
        }
        String m15313i1 = this.f25475r.m15313i1();
        if (!StringUtils.isValidString(m15313i1)) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Unable to load HTML template");
                return;
            }
            return;
        }
        String m13844a = m13844a(m15313i1, this.f25475r.m14338V(), this.f25313g);
        if (this.f25475r.isOpenMeasurementEnabled()) {
            m13844a = this.f25138a.m14684g0().m13602a(m13844a, AbstractC2615j2.m12719a((AppLovinAdImpl) this.f25313g));
        }
        this.f25475r.m15309d(m13844a);
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finish caching HTML template " + this.f25475r.m15313i1() + " for ad #" + this.f25475r.getAdIdNumber());
        }
    }

    /* renamed from: l */
    private void m14116l() {
        C2611i8 m15319q1;
        Uri m12670e;
        if (m13855i()) {
            return;
        }
        if (!this.f25475r.m15324v1()) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Video caching disabled. Skipping...");
                return;
            }
            return;
        }
        if (this.f25475r.m15318p1() == null || (m15319q1 = this.f25475r.m15319q1()) == null || (m12670e = m15319q1.m12670e()) == null) {
            return;
        }
        Uri m13850b = m13850b(m12670e.toString(), Collections.EMPTY_LIST, false);
        if (m13850b != null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Video file successfully cached into: " + m13850b);
            }
            m15319q1.m12666a(m13850b);
            return;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15053b(this.f25139b, "Failed to cache video file: " + m15319q1);
        }
    }

    /* renamed from: m */
    private AbstractCallableC2543c0 m14117m() {
        if (!this.f25475r.m15323u1()) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Companion ad caching disabled. Skipping...");
            }
            return null;
        }
        C2855x7 m15312g1 = this.f25475r.m15312g1();
        if (m15312g1 == null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "No companion ad provided. Skipping...");
            }
            return null;
        }
        C2551c8 m15691e = m15312g1.m15691e();
        if (m15691e == null) {
            if (C2803p.m15039a()) {
                this.f25140c.m15053b(this.f25139b, "Failed to retrieve non-video resources from companion ad. Skipping...");
            }
            return null;
        }
        Uri m12012c = m15691e.m12012c();
        String uri = m12012c != null ? m12012c.toString() : "";
        String m12011b = m15691e.m12011b();
        if (URLUtil.isValidUrl(uri) || StringUtils.isValidString(m12011b)) {
            if (m15691e.m12013d() == C2551c8.a.STATIC) {
                if (C2803p.m15039a()) {
                    this.f25140c.m15050a(this.f25139b, "Caching static companion ad at " + uri + "...");
                }
                return new C2563e0(uri, this.f25475r, Collections.EMPTY_LIST, false, this.f25315i, this.f25138a, new a(m15691e));
            }
            if (m15691e.m12013d() == C2551c8.a.HTML) {
                if (!StringUtils.isValidString(uri)) {
                    if (C2803p.m15039a()) {
                        AbstractC13186t92.m34600r("Caching provided HTML for companion ad. No fetch required. HTML: ", m12011b, this.f25140c, this.f25139b);
                    }
                    return m13841a(m12011b, Collections.EMPTY_LIST, new c(m15691e));
                }
                if (C2803p.m15039a()) {
                    this.f25140c.m15050a(this.f25139b, "Begin caching HTML companion ad. Fetching from " + uri + "...");
                }
                String m13851c = m13851c(uri, (List) null, false);
                if (StringUtils.isValidString(m13851c)) {
                    if (C2803p.m15039a()) {
                        this.f25140c.m15050a(this.f25139b, "HTML fetched. Caching HTML now...");
                    }
                    return m13841a(m13851c, Collections.EMPTY_LIST, new b(m15691e));
                }
                if (C2803p.m15039a()) {
                    this.f25140c.m15053b(this.f25139b, "Unable to load companion ad resources from " + uri);
                }
            } else if (m15691e.m12013d() == C2551c8.a.IFRAME && C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Skip caching of iFrame resource...");
            }
        } else if (C2803p.m15039a()) {
            this.f25140c.m15057k(this.f25139b, "Companion ad does not have any resources attached. Skipping...");
        }
        return null;
    }

    @Override // com.applovin.impl.AbstractC2732q5
    /* renamed from: e */
    public void mo13852e() {
        this.f25475r.getAdEventTracker().mo12822h();
        super.mo13852e();
    }

    /* renamed from: n */
    public C2553d0 m14118n() {
        if (!TextUtils.isEmpty(this.f25475r.m15313i1())) {
            return m13841a(this.f25475r.m15313i1(), this.f25475r.m14338V(), new e());
        }
        if (!C2803p.m15039a()) {
            return null;
        }
        this.f25140c.m15050a(this.f25139b, "Unable to load HTML template");
        return null;
    }

    /* renamed from: o */
    public C2563e0 m14119o() {
        C2611i8 m15319q1;
        Uri m12670e;
        if (!this.f25475r.m15324v1()) {
            if (C2803p.m15039a()) {
                this.f25140c.m15050a(this.f25139b, "Video caching disabled. Skipping...");
            }
            return null;
        }
        if (this.f25475r.m15318p1() == null || (m15319q1 = this.f25475r.m15319q1()) == null || (m12670e = m15319q1.m12670e()) == null) {
            return null;
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Caching video file " + m15319q1 + " creative...");
        }
        return m13843a(m12670e.toString(), Collections.EMPTY_LIST, false, new d(m15319q1));
    }

    @Override // com.applovin.impl.AbstractC2732q5, java.lang.Runnable
    public void run() {
        super.run();
        boolean mo14235D0 = this.f25475r.mo14235D0();
        if (C2803p.m15039a()) {
            C2803p c2803p = this.f25140c;
            String str = this.f25139b;
            StringBuilder sb = new StringBuilder("Begin caching for VAST ");
            sb.append(mo14235D0 ? "streaming " : "");
            sb.append("ad #");
            sb.append(this.f25313g.getAdIdNumber());
            sb.append("...");
            c2803p.m15050a(str, sb.toString());
        }
        if (mo14235D0) {
            if (!((Boolean) this.f25138a.m14652a(C2548c5.f23495J0)).booleanValue()) {
                if (this.f25475r.m15321s1()) {
                    mo13852e();
                }
                C2827u7.c m15314j1 = this.f25475r.m15314j1();
                C2827u7.c cVar = C2827u7.c.COMPANION_AD;
                if (m15314j1 == cVar) {
                    m14114j();
                    m14115k();
                } else {
                    m14116l();
                }
                if (!this.f25475r.m15321s1()) {
                    mo13852e();
                }
                if (this.f25475r.m15314j1() == cVar) {
                    m14116l();
                } else {
                    m14114j();
                    m14115k();
                }
            } else if (this.f25475r.m15321s1()) {
                mo13852e();
                ArrayList arrayList = new ArrayList();
                AbstractCallableC2543c0 m14117m = m14117m();
                if (m14117m != null) {
                    arrayList.add(m14117m);
                }
                C2553d0 m14118n = m14118n();
                if (m14118n != null) {
                    arrayList.add(m14118n);
                }
                C2563e0 m14119o = m14119o();
                if (m14119o != null) {
                    arrayList.add(m14119o);
                }
                m13845a(arrayList);
            } else {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                if (this.f25475r.m15314j1() == C2827u7.c.COMPANION_AD) {
                    AbstractCallableC2543c0 m14117m2 = m14117m();
                    if (m14117m2 != null) {
                        arrayList2.add(m14117m2);
                    }
                    C2553d0 m14118n2 = m14118n();
                    if (m14118n2 != null) {
                        arrayList2.add(m14118n2);
                    }
                    m13845a(arrayList2);
                    mo13852e();
                    C2563e0 m14119o2 = m14119o();
                    if (m14119o2 != null) {
                        arrayList3.add(m14119o2);
                    }
                    m13845a(arrayList3);
                } else {
                    C2563e0 m14119o3 = m14119o();
                    if (m14119o3 != null) {
                        arrayList2.add(m14119o3);
                    }
                    m13845a(arrayList2);
                    mo13852e();
                    AbstractCallableC2543c0 m14117m3 = m14117m();
                    if (m14117m3 != null) {
                        arrayList3.add(m14117m3);
                    }
                    C2553d0 m14118n3 = m14118n();
                    if (m14118n3 != null) {
                        arrayList3.add(m14118n3);
                    }
                    m13845a(arrayList3);
                }
            }
        } else if (((Boolean) this.f25138a.m14652a(C2548c5.f23495J0)).booleanValue()) {
            ArrayList arrayList4 = new ArrayList();
            AbstractCallableC2543c0 m14117m4 = m14117m();
            if (m14117m4 != null) {
                arrayList4.add(m14117m4);
            }
            C2563e0 m14119o4 = m14119o();
            if (m14119o4 != null) {
                arrayList4.add(m14119o4);
            }
            C2553d0 m14118n4 = m14118n();
            if (m14118n4 != null) {
                arrayList4.add(m14118n4);
            }
            m13845a(arrayList4);
            mo13852e();
        } else {
            m14114j();
            m14116l();
            m14115k();
            mo13852e();
        }
        if (C2803p.m15039a()) {
            this.f25140c.m15050a(this.f25139b, "Finished caching VAST ad #" + this.f25475r.getAdIdNumber());
        }
        this.f25475r.m15322t1();
        m13854h();
    }

    @Override // com.applovin.impl.AbstractC2732q5
    /* renamed from: a */
    public void mo13846a(int i) {
        this.f25475r.getAdEventTracker().m12820f();
        super.mo13846a(i);
    }
}
