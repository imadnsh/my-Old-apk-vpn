package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.sdk.controller.InterfaceC5312f;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewError;
import com.vungle.ads.WebViewRenderProcessUnresponsive;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.C6251r0;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.embeddedbrowser.C5919o;
import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.model.C6019c2;
import com.vungle.ads.internal.model.C6047h1;
import com.vungle.ads.internal.model.C6059j3;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6112u1;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.network.C6168m;
import com.vungle.ads.internal.network.C6171p;
import com.vungle.ads.internal.network.C6173r;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.omsdk.C6190e;
import com.vungle.ads.internal.p022ui.C6309k;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.p022ui.view.C6330j;
import com.vungle.ads.internal.p022ui.view.InterfaceC6334n;
import com.vungle.ads.internal.p022ui.view.InterfaceC6335o;
import com.vungle.ads.internal.platform.C6199c;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6340a0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6362u;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC13019s81;
import p000.AbstractC7626li;
import p000.NA2;
import p000.OM0;

/* renamed from: com.vungle.ads.internal.presenter.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6235u implements InterfaceC6334n, InterfaceC6335o {

    /* renamed from: A */
    public static final Set f42438A = AbstractC7626li.m32280R0(new String[]{"open", "openNonMraid", "openAppStore", "openPrivacy"});

    /* renamed from: B */
    public static final Map f42439B = AbstractC10949fW0.m29437j0(new Pair("checkpoint.0", Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), new Pair("clickUrl", Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT));

    /* renamed from: a */
    public final C6330j f42440a;

    /* renamed from: b */
    public final C6071m0 f42441b;

    /* renamed from: c */
    public final C6124w3 f42442c;

    /* renamed from: d */
    public final C6337x f42443d;

    /* renamed from: e */
    public Executor f42444e;

    /* renamed from: f */
    public final C6190e f42445f;

    /* renamed from: g */
    public final InterfaceC6202f f42446g;

    /* renamed from: h */
    public long f42447h;

    /* renamed from: i */
    public C6204a f42448i;

    /* renamed from: j */
    public C5919o f42449j;

    /* renamed from: k */
    public boolean f42450k;

    /* renamed from: l */
    public final AtomicBoolean f42451l;

    /* renamed from: m */
    public final AtomicBoolean f42452m;

    /* renamed from: n */
    public Long f42453n;

    /* renamed from: o */
    public String f42454o;

    /* renamed from: p */
    public final Lazy f42455p;

    /* renamed from: q */
    public final Lazy f42456q;

    /* renamed from: r */
    public final Lazy f42457r;

    /* renamed from: s */
    public final Lazy f42458s;

    /* renamed from: t */
    public InterfaceC6213e0 f42459t;

    /* renamed from: u */
    public InterfaceC6211d0 f42460u;

    /* renamed from: v */
    public final Lazy f42461v;

    /* renamed from: w */
    public final Lazy f42462w;

    /* renamed from: x */
    public boolean f42463x;

    /* renamed from: y */
    public final Lazy f42464y;

    /* renamed from: z */
    public long f42465z;

    public C6235u(C6330j c6330j, C6071m0 c6071m0, C6124w3 c6124w3, C6337x c6337x, C5940j c5940j, C6190e c6190e, InterfaceC6202f interfaceC6202f) {
        AbstractC10379bz0.m10865q(c6330j, "adWidget");
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        AbstractC10379bz0.m10865q(c6337x, "vungleWebClient");
        AbstractC10379bz0.m10865q(c5940j, "executor");
        AbstractC10379bz0.m10865q(c6190e, "omTracker");
        AbstractC10379bz0.m10865q(interfaceC6202f, "platform");
        this.f42440a = c6330j;
        this.f42441b = c6071m0;
        this.f42442c = c6124w3;
        this.f42443d = c6337x;
        this.f42444e = c5940j;
        this.f42445f = c6190e;
        this.f42446g = interfaceC6202f;
        this.f42449j = C5919o.f41767a;
        this.f42451l = new AtomicBoolean(false);
        this.f42452m = new AtomicBoolean(false);
        Context context = c6330j.getContext();
        AbstractC10379bz0.m10864p(context, "adWidget.context");
        OM0 om0 = OM0.f10861a;
        this.f42455p = AbstractC13019s81.m34079V(om0, new C6231q(context));
        Context context2 = c6330j.getContext();
        AbstractC10379bz0.m10864p(context2, "adWidget.context");
        this.f42456q = AbstractC13019s81.m34079V(om0, new C6232r(context2));
        Context context3 = c6330j.getContext();
        AbstractC10379bz0.m10864p(context3, "adWidget.context");
        this.f42457r = AbstractC13019s81.m34079V(om0, new C6233s(context3));
        Context context4 = c6330j.getContext();
        AbstractC10379bz0.m10864p(context4, "adWidget.context");
        this.f42458s = AbstractC13019s81.m34079V(om0, new C6234t(context4));
        this.f42461v = AbstractC13019s81.m34078U(C6230p.f42433a);
        this.f42462w = AbstractC13019s81.m34078U(new C6227m(this));
        this.f42464y = AbstractC13019s81.m34078U(new C6212e(this));
    }

    /* renamed from: c */
    public final C6362u m28273c() {
        return (C6362u) this.f42462w.getValue();
    }

    /* renamed from: d */
    public final C6173r m28274d() {
        return (C6173r) this.f42458s.getValue();
    }

    /* renamed from: e */
    public final void m28275e() {
        if (this.f42463x) {
            this.f42440a.m28451a("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        }
    }

    /* renamed from: f */
    public final void m28276f() {
        Boolean bool;
        C6204a c6204a = this.f42448i;
        if (c6204a != null) {
            c6204a.m28227a("successfulView", null, this.f42442c.f42219a);
        }
        if (this.f42442c.m28055j()) {
            ConfigManager.INSTANCE.getClass();
            C6059j3 c6059j3 = ConfigManager.f41602a;
            if (!((c6059j3 == null || (bool = c6059j3.f42056i) == null) ? false : bool.booleanValue()) || this.f42452m.getAndSet(true)) {
                return;
            }
            this.f42444e.execute(new NA2(this, 0));
        }
    }

    /* renamed from: g */
    public final void m28277g() {
        m28263a((VungleError) new WebViewRenderProcessUnresponsive("fatal=true"), true, (String) null);
    }

    /* renamed from: h */
    public final void m28278h() {
        this.f42443d.m28474a();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0196  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28279i() {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.presenter.C6235u.m28279i():void");
    }

    /* renamed from: j */
    public final void m28280j() {
        Long l = this.f42453n;
        if (l != null) {
            List m27948b = this.f42441b.m27948b("ad.close", String.valueOf(System.currentTimeMillis() - l.longValue()), String.valueOf(((C6199c) this.f42446g).m28209k()));
            if (m27948b != null) {
                Iterator it = m27948b.iterator();
                while (it.hasNext()) {
                    C6171p c6171p = new C6171p((String) it.next());
                    c6171p.f42317i = "ad.close";
                    c6171p.f42318j = m28273c();
                    m28274d().m28159a(c6171p.m28142a(), false);
                }
            }
        }
    }

    /* renamed from: k */
    public final boolean m28281k() {
        C6019c2 c6019c2;
        Long l;
        C6019c2 c6019c22;
        Boolean bool;
        ConfigManager.INSTANCE.getClass();
        C6059j3 c6059j3 = ConfigManager.f41602a;
        if ((c6059j3 == null || (c6019c22 = c6059j3.f42064q) == null || (bool = c6019c22.f41960a) == null) ? false : bool.booleanValue()) {
            return false;
        }
        if (this.f42447h == 0) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.f42447h;
        C6059j3 c6059j32 = ConfigManager.f41602a;
        return currentTimeMillis > ((c6059j32 == null || (c6019c2 = c6059j32.f42064q) == null || (l = c6019c2.f41961b) == null) ? Long.MAX_VALUE : l.longValue());
    }

    /* renamed from: c */
    public static final void m28257c(C6235u c6235u) {
        AbstractC10379bz0.m10865q(c6235u, "this$0");
        c6235u.m28280j();
    }

    /* renamed from: d */
    public static final void m28258d(C6235u c6235u) {
        AbstractC10379bz0.m10865q(c6235u, "this$0");
        String m28047b = c6235u.f42442c.m28047b();
        List list = null;
        String str = null;
        C6168m m28086a = ((VungleApiClient) c6235u.f42455p.getValue()).m28086a(new C6112u1(list, str, c6235u.f42453n, c6235u.f42441b.m27952e(), m28047b, c6235u.f42454o, (C6047h1) null, Sdk.SDKError.Reason.INVALID_CONFIG_RESPONSE_VALUE));
        if (m28086a != null) {
            m28086a.m28129a(new C6224k(c6235u));
            return;
        }
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28588b("MRAIDPresenter", "Invalid ri call.");
        StringBuilder m17298a = AbstractC3251l.m17298a("Error RI API for placement: ");
        m17298a.append(c6235u.f42442c.m28047b());
        new NetworkUnreachable(m17298a.toString()).setLogEntry$vungle_ads_release(c6235u.m28273c()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* renamed from: a */
    public final void m28264a(C6204a c6204a) {
        this.f42448i = c6204a;
    }

    /* renamed from: b */
    public final void m28272b() {
        if (this.f42442c.m28050e() || this.f42442c.m28053h() || this.f42442c.m28051f()) {
            this.f42449j.m27752b(this);
        } else {
            this.f42449j.m27750a(this);
        }
        C6204a c6204a = this.f42448i;
        if (c6204a != null) {
            c6204a.m28227a("end", null, this.f42442c.f42219a);
        }
    }

    /* renamed from: e */
    public static final void m28259e(C6235u c6235u) {
        AbstractC10379bz0.m10865q(c6235u, "this$0");
        c6235u.f42463x = true;
    }

    /* renamed from: a */
    public final void m28265a(InterfaceC6213e0 interfaceC6213e0) {
        this.f42459t = interfaceC6213e0;
    }

    /* renamed from: a */
    public final void m28266a(C6309k c6309k) {
        this.f42460u = c6309k;
    }

    /* renamed from: a */
    public final void m28261a(int i) {
        long j;
        AdSession adSession;
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("MRAIDPresenter", "detach()");
        boolean z2 = (i & 1) != 0;
        boolean z3 = (i & 2) != 0;
        C6337x c6337x = this.f42443d;
        c6337x.f42740q = null;
        c6337x.f42738o = null;
        if (!z2 && z3 && !this.f42451l.getAndSet(true)) {
            m28272b();
        }
        C6190e c6190e = this.f42445f;
        if (!c6190e.f42357b || (adSession = c6190e.f42358c) == null) {
            j = 0;
        } else {
            adSession.finish();
            j = C6190e.f42355d;
        }
        c6190e.f42357b = false;
        c6190e.f42358c = null;
        this.f42440a.m28449a(j);
    }

    /* renamed from: a */
    public final void m28262a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("MRAIDPresenter", "user interaction");
            this.f42447h = System.currentTimeMillis();
            ((C6251r0) this.f42464y.getValue()).m28291a(motionEvent);
        }
    }

    /* renamed from: a */
    public final void m28260a() {
        if (AbstractC6340a0.m28501a()) {
            this.f42444e.execute(new NA2(this, 1));
        } else {
            m28280j();
        }
        AbstractC6340a0.m28500a(new C6214f(this));
    }

    /* renamed from: a */
    public final void m28267a(String str) {
        Handler handler = AbstractC6340a0.f42746a;
        AbstractC6340a0.m28500a(new C6228n(this));
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
        c6003m2.f41936c = 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        analyticsClient.m27570a(c6003m2, m28273c(), str);
        analyticsClient.m27574c(Sdk.SDKError.Reason.INLINE_INSTALL_ERROR, String.valueOf(str), m28273c());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0257, code lost:
    
        if (r6 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0259, code lost:
    
        r5 = "Invalid CTA Url";
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0262, code lost:
    
        new com.vungle.ads.InvalidCTAUrl(r5).setLogEntry$vungle_ads_release(m28273c()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x025c, code lost:
    
        r5 = p000.AbstractC9327Mm1.m4803j(')', "Invalid CTA Url (", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0256, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0274, code lost:
    
        if (m28281k() == false) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0276, code lost:
    
        r26.f42447h = 0;
        r1 = r26.f42441b.m27958k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0280, code lost:
    
        if (r1 == null) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0282, code lost:
    
        r1 = r1.f42011D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0286, code lost:
    
        if (r1 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0289, code lost:
    
        r14 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x028a, code lost:
    
        m28270a("open", r14, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0285, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x028e, code lost:
    
        r26.f42447h = 0;
        r3 = r26.f42441b.m27950c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0298, code lost:
    
        if (r3 == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x029a, code lost:
    
        r14 = r3.m27903b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x029e, code lost:
    
        r3 = com.vungle.ads.internal.embeddedbrowser.AbstractC5904e0.m27709a(com.vungle.ads.internal.util.AbstractC6361t.m28557a(com.google.firebase.analytics.FirebaseAnalytics.Param.INDEX, r28), r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x02ae, code lost:
    
        if (p000.AbstractC10379bz0.m10859k(r3, com.vungle.ads.internal.embeddedbrowser.C5900c0.f41722a) != false) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x02b0, code lost:
    
        r1 = r26.f42440a.getContext();
        p000.AbstractC10379bz0.m10864p(r1, "adWidget.context");
        com.vungle.ads.internal.embeddedbrowser.AbstractC5909h.m27729a(r1, r0, r2, r3, com.vungle.ads.internal.embeddedbrowser.EnumC5906f0.TEMPLATE, m28273c(), new com.vungle.ads.internal.presenter.C6216g(r26, r2), r26.f42449j, r26, new com.vungle.ads.internal.presenter.C6220i(r26), new com.vungle.ads.internal.presenter.C6222j(r26));
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02db, code lost:
    
        r0 = r26.f42440a.getContext();
        p000.AbstractC10379bz0.m10864p(r0, "adWidget.context");
        r0 = com.vungle.ads.internal.util.C6355n.m28538a(r2, r0, r0, m28273c(), new com.vungle.ads.internal.presenter.C6216g(r26, r2), false, 32);
        r1 = r26.f42448i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0302, code lost:
    
        if (r1 == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0304, code lost:
    
        r1.m28227a("open", "adClick", r26.f42442c.m28047b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x030d, code lost:
    
        if (r0 == false) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x030f, code lost:
    
        r0 = r26.f42448i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0311, code lost:
    
        if (r0 == null) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x0313, code lost:
    
        r0.m28227a("open", "adLeftApplication", r26.f42442c.m28047b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x023e, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x022c, code lost:
    
        if (r27.equals("openNonMraid") == false) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0218, code lost:
    
        if (r27.equals("open") == false) goto L273;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0230, code lost:
    
        r0 = r26.f42441b.m27950c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0236, code lost:
    
        if (r0 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0238, code lost:
    
        r2 = r0.m27902a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x023f, code lost:
    
        r0 = com.vungle.ads.internal.util.AbstractC6361t.m28557a("url", r28);
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0247, code lost:
    
        if (com.vungle.ads.internal.util.AbstractC6357p.m28547a(r0) != false) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0249, code lost:
    
        r6 = r26.f42441b.m27958k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0251, code lost:
    
        if (r6 == null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0253, code lost:
    
        r6 = r6.f42011D;
     */
    /* JADX WARN: Removed duplicated region for block: B:290:0x068e  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0693  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0690  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28268a(java.lang.String r27, p000.C10908fC0 r28) {
        /*
            Method dump skipped, instructions count: 1836
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.presenter.C6235u.m28268a(java.lang.String, fC0):void");
    }

    /* renamed from: a */
    public final void m28269a(String str, String str2) {
        AbstractC10379bz0.m10865q(str, InterfaceC5312f.b.f37475g);
        AbstractC10379bz0.m10865q(str2, "url");
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28586a("MRAIDPresenter", new C6229o(str, str2));
        if (f42438A.contains(str)) {
            m28270a(str, str2, false);
        }
    }

    /* renamed from: a */
    public final void m28270a(String str, String str2, boolean z) {
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT);
        StringBuilder sb = new StringBuilder("command: ");
        sb.append(str);
        sb.append(", mainFrame: ");
        sb.append(z);
        if (str2 != null) {
            sb.append(", url: ");
            sb.append(str2);
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "StringBuilder().apply(builderAction).toString()");
        c6003m2.m27801a(sb2);
        AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, c6003m2, m28273c(), 4);
    }

    /* renamed from: a */
    public final void m28271a(boolean z, String str) {
        AbstractC10379bz0.m10865q(str, "errorDesc");
        if (z) {
            WebViewError webViewError = new WebViewError(str);
            webViewError.setLogEntry$vungle_ads_release(m28273c()).logErrorNoReturnValue$vungle_ads_release();
            C6204a c6204a = this.f42448i;
            if (c6204a != null) {
                c6204a.m28226a(webViewError, this.f42442c.f42219a);
            }
            m28260a();
        }
    }

    /* renamed from: a */
    public final void m28263a(VungleError vungleError, boolean z, String str) {
        boolean z2 = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("handleWebViewException: ");
        m17298a.append(vungleError.getLocalizedMessage());
        m17298a.append(", fatal: ");
        m17298a.append(z);
        m17298a.append(", errorMsg: ");
        m17298a.append(str);
        AbstractC6363v.m28588b("MRAIDPresenter", m17298a.toString());
        vungleError.setLogEntry$vungle_ads_release(m28273c()).logErrorNoReturnValue$vungle_ads_release();
        if (z) {
            C6204a c6204a = this.f42448i;
            if (c6204a != null) {
                c6204a.m28226a(vungleError, this.f42442c.f42219a);
            }
            m28260a();
        }
    }
}
