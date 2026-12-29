package com.vungle.ads.internal.signals;

import android.content.Context;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6039f4;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.platform.AbstractC6201e;
import com.vungle.ads.internal.session.C6259b;
import com.vungle.ads.internal.util.AbstractC6339a;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6345d;
import com.vungle.ads.internal.util.PathProvider;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13190tB0;
import p000.IF1;
import p000.OM0;

/* renamed from: com.vungle.ads.internal.signals.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6269j {

    /* renamed from: a */
    public final Context f42553a;

    /* renamed from: b */
    public final AbstractC13190tB0 f42554b;

    /* renamed from: c */
    public long f42555c;

    /* renamed from: d */
    public long f42556d;

    /* renamed from: e */
    public long f42557e;

    /* renamed from: f */
    public int f42558f;

    /* renamed from: g */
    public long f42559g;

    /* renamed from: h */
    public C6262c f42560h;

    /* renamed from: i */
    public ConcurrentHashMap f42561i;

    /* renamed from: j */
    public final Lazy f42562j;

    /* renamed from: k */
    public C6259b f42563k;

    public C6269j(Context context) {
        AbstractC10379bz0.m10865q(context, "context");
        this.f42553a = context;
        this.f42554b = AbstractC12586pY0.m33275c(C6264e.f42548a);
        this.f42556d = System.currentTimeMillis();
        this.f42558f = -1;
        this.f42561i = new ConcurrentHashMap();
        OM0 om0 = OM0.f10861a;
        this.f42562j = AbstractC13019s81.m34079V(om0, new C6266g(context));
        m28353e();
        this.f42559g = m28351c().m28186a("vungle_signal_session_creation_time", -1L);
        m28354f();
        this.f42560h = new C6262c(this.f42558f);
        C6259b c6259b = new C6259b(context, this.f42560h.m28332a(), m28341a(AbstractC13019s81.m34079V(om0, new C6267h(context))), m28343b(AbstractC13019s81.m34079V(om0, new C6268i(context))));
        this.f42563k = c6259b;
        this.f42560h.m28334a(c6259b.m28329b());
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28586a("SignalManager", new C6263d(this));
        try {
            this.f42560h.m28333a(!AbstractC6201e.m28217a() ? 1 : 0);
            this.f42560h.m28340e(AbstractC6201e.m28223f(context) ? 1 : 0);
            this.f42560h.m28338c(AbstractC6201e.m28221d(context) ? 1 : 0);
            this.f42560h.m28339d(AbstractC6201e.m28220c(context));
            this.f42560h.m28336b(AbstractC6201e.m28222e(context) ? 1 : 0);
        } catch (Exception e) {
            boolean z2 = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("Failed to collect device signals: ");
            m17298a.append(e.getLocalizedMessage());
            AbstractC6363v.m28588b("SignalManager", m17298a.toString());
        }
    }

    /* renamed from: b */
    public final C6262c m28348b() {
        return this.f42560h;
    }

    /* renamed from: c */
    public final FilePreferences m28351c() {
        return (FilePreferences) this.f42562j.getValue();
    }

    /* renamed from: d */
    public final String m28352d() {
        return this.f42560h.f42536b;
    }

    /* renamed from: e */
    public final void m28353e() {
        C6345d c6345d = C6345d.f42751f;
        AbstractC6339a.m28496a(new C6265f(this));
    }

    /* renamed from: f */
    public final void m28354f() {
        if (this.f42558f == -1) {
            this.f42558f = m28351c().m28185a("vungle_signal_session_count", 0);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.f42559g;
        long j2 = currentTimeMillis - j;
        if (j < 0 || j2 >= 86400000) {
            this.f42558f = 1;
            m28351c().m28191b("vungle_signal_session_creation_time", currentTimeMillis);
            this.f42559g = currentTimeMillis;
        } else {
            this.f42558f++;
        }
        m28351c().m28190b("vungle_signal_session_count", this.f42558f);
        m28351c().m28192b();
    }

    /* renamed from: a */
    public static final InterfaceC5931a m28341a(Lazy lazy) {
        return (InterfaceC5931a) lazy.getValue();
    }

    /* renamed from: b */
    public static final PathProvider m28343b(Lazy lazy) {
        return (PathProvider) lazy.getValue();
    }

    /* renamed from: a */
    public final synchronized C6272m m28344a(String str) {
        long currentTimeMillis;
        Long l;
        try {
            AbstractC10379bz0.m10865q(str, "placementId");
            currentTimeMillis = System.currentTimeMillis();
            l = this.f42561i.containsKey(str) ? (Long) this.f42561i.get(str) : null;
            this.f42561i.put(str, Long.valueOf(currentTimeMillis));
        } catch (Throwable th) {
            throw th;
        }
        return new C6272m(l, currentTimeMillis);
    }

    /* renamed from: b */
    public final void m28349b(C6039f4 c6039f4) {
        AbstractC10379bz0.m10865q(c6039f4, "unclosedAd");
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m27610v()) {
            return;
        }
        this.f42563k.m28330b(c6039f4);
    }

    /* renamed from: b */
    public final void m28350b(String str) {
        if (str == null || str.length() == 0 || this.f42560h.f42538d.isEmpty()) {
            return;
        }
        ((C6272m) this.f42560h.f42538d.get(0)).f42568c = str;
    }

    /* renamed from: a */
    public final void m28347a(C6039f4 c6039f4) {
        AbstractC10379bz0.m10865q(c6039f4, "unclosedAd");
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m27610v()) {
            return;
        }
        this.f42563k.m28327a(c6039f4);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0044, code lost:
    
        if (r4.intValue() == 2) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0050, code lost:
    
        if (r4.intValue() == 1) goto L15;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m28346a(android.content.Context r4, com.vungle.ads.internal.signals.C6272m r5) {
        /*
            r3 = this;
            java.lang.String r0 = "signaledAd"
            p000.AbstractC10379bz0.m10865q(r5, r0)
            com.vungle.ads.internal.signals.c r0 = r3.f42560h
            java.util.List r0 = r0.m28335b()
            r0.clear()
            com.vungle.ads.internal.signals.c r0 = r3.f42560h
            java.util.List r0 = r0.m28335b()
            r0.add(r5)
            com.vungle.ads.internal.signals.c r5 = r3.f42560h
            java.util.List r5 = r5.m28335b()
            r0 = 0
            java.lang.Object r5 = r5.get(r0)
            com.vungle.ads.internal.signals.m r5 = (com.vungle.ads.internal.signals.C6272m) r5
            if (r4 != 0) goto L28
            android.content.Context r4 = r3.f42553a
        L28:
            android.content.res.Resources r4 = r4.getResources()
            if (r4 == 0) goto L3b
            android.content.res.Configuration r4 = r4.getConfiguration()
            if (r4 == 0) goto L3b
            int r4 = r4.orientation
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L3c
        L3b:
            r4 = 0
        L3c:
            if (r4 != 0) goto L3f
            goto L48
        L3f:
            int r1 = r4.intValue()
            r2 = 2
            if (r1 != r2) goto L48
        L46:
            r0 = r2
            goto L5e
        L48:
            if (r4 != 0) goto L4b
            goto L53
        L4b:
            int r1 = r4.intValue()
            r2 = 1
            if (r1 != r2) goto L53
            goto L46
        L53:
            if (r4 != 0) goto L56
            goto L5d
        L56:
            int r4 = r4.intValue()
            if (r4 != 0) goto L5d
            goto L5e
        L5d:
            r0 = -1
        L5e:
            r5.m28357a(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.signals.C6269j.m28346a(android.content.Context, com.vungle.ads.internal.signals.m):void");
    }

    /* renamed from: a */
    public final String m28345a() {
        this.f42560h.f42539e = (System.currentTimeMillis() + this.f42557e) - this.f42556d;
        try {
            AbstractC13190tB0 abstractC13190tB0 = this.f42554b;
            return "2:".concat(abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6262c.class)), this.f42560h));
        } catch (Throwable unused) {
            return null;
        }
    }
}
