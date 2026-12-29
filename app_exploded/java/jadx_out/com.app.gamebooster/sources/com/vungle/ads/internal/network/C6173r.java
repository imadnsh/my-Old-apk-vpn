package com.vungle.ads.internal.network;

import com.vungle.ads.internal.executor.C5940j;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.signals.C6269j;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.PathProvider;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.regex.Pattern;
import p000.AbstractC10379bz0;
import p000.AbstractC11188gw2;
import p000.AbstractC12586pY0;
import p000.AbstractC13190tB0;
import p000.AbstractC13426uh0;
import p000.C11574jI1;
import p000.C13027sB0;
import p000.C14084yj1;
import p000.G20;
import p000.GF0;
import p000.IF1;
import p000.Ti2;

/* renamed from: com.vungle.ads.internal.network.r */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6173r {

    /* renamed from: a */
    public final VungleApiClient f42329a;

    /* renamed from: b */
    public final Executor f42330b;

    /* renamed from: c */
    public final C6269j f42331c;

    /* renamed from: d */
    public final FilePreferences f42332d;

    /* renamed from: e */
    public final Object f42333e;

    public C6173r(VungleApiClient vungleApiClient, C5940j c5940j, C5940j c5940j2, PathProvider pathProvider, C6269j c6269j) {
        AbstractC10379bz0.m10865q(vungleApiClient, "vungleApiClient");
        AbstractC10379bz0.m10865q(c5940j, "ioExecutor");
        AbstractC10379bz0.m10865q(c5940j2, "jobExecutor");
        AbstractC10379bz0.m10865q(pathProvider, "pathProvider");
        this.f42329a = vungleApiClient;
        this.f42330b = c5940j2;
        this.f42331c = c6269j;
        this.f42332d = FilePreferences.f42364d.m28194a(c5940j, pathProvider, "vngFailedTpats");
        this.f42333e = new Object();
    }

    /* renamed from: b */
    public final void m28161b() {
        for (Map.Entry entry : m28158a().entrySet()) {
            String str = (String) entry.getKey();
            C6154d c6154d = (C6154d) entry.getValue();
            C6171p c6171p = new C6171p(str);
            c6171p.f42315g = true;
            c6171p.f42313e = Boolean.FALSE;
            c6171p.f42311c = c6154d.f42278b;
            c6171p.f42312d = c6154d.f42279c;
            c6171p.f42316h = c6154d.f42281e;
            C6171p m28137a = c6171p.m28137a(c6154d.f42277a);
            m28137a.f42317i = c6154d.f42282f;
            m28159a(m28137a.m28142a(), true);
        }
    }

    /* renamed from: a */
    public final void m28159a(C6172q c6172q, boolean z) {
        AbstractC10379bz0.m10865q(c6172q, "request");
        String m28155i = c6172q.m28155i();
        AbstractC10379bz0.m10865q(m28155i, "url");
        C6269j c6269j = this.f42331c;
        String m28352d = c6269j != null ? c6269j.m28352d() : null;
        if (m28352d == null) {
            m28352d = "";
        }
        if (m28352d.length() > 0) {
            String quote = Pattern.quote("{{{session_id}}}");
            AbstractC10379bz0.m10864p(quote, "quote(Constants.SESSION_ID)");
            Pattern compile = Pattern.compile(quote);
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            m28155i = compile.matcher(m28155i).replaceAll(m28352d);
            AbstractC10379bz0.m10864p(m28155i, "replaceAll(...)");
        }
        this.f42330b.execute(new G20(this, c6172q, m28155i, z));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0073, code lost:
    
        if (r3 < r11.m28151e()) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0075, code lost:
    
        r0 = com.vungle.ads.internal.protos.Sdk.SDKError.Reason.TPAT_RETRY_FAILED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        r3 = com.iab.omid.library.vungle.internal.AbstractC3251l.m17298a("tpat key: ");
        r3.append(r11.f42327i);
        r3.append(", error: ");
        r3.append(r12.f42160a);
        r3.append(", errorIsTerminal: ");
        r3.append(r12.f42161b);
        r3.append(" url: ");
        r3.append(r5);
        r3 = r3.toString();
        r4 = com.vungle.ads.internal.util.AbstractC6364w.f42790a;
        com.vungle.ads.internal.util.AbstractC6363v.m28588b("TpatSender", r3);
        new com.vungle.ads.TpatError(r0, r3).setLogEntry$vungle_ads_release(r11.f42328j).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0078, code lost:
    
        r0 = com.vungle.ads.internal.protos.Sdk.SDKError.Reason.TPAT_ERROR;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m28157a(com.vungle.ads.internal.network.C6173r r10, com.vungle.ads.internal.network.C6172q r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 401
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.network.C6173r.m28157a(com.vungle.ads.internal.network.r, com.vungle.ads.internal.network.q, java.lang.String, boolean):void");
    }

    /* renamed from: a */
    public final Map m28158a() {
        Object m34972o;
        String string = this.f42332d.getString("FAILED_TPATS");
        if (string != null) {
            try {
                C13027sB0 c13027sB0 = AbstractC13190tB0.f57600d;
                C14084yj1 c14084yj1 = c13027sB0.f57602b;
                GF0 gf0 = GF0.f4863c;
                m34972o = (Map) c13027sB0.m34608b(AbstractC12586pY0.m33263F(c14084yj1, IF1.f6249a.mo3770d(IF1.m3438c(AbstractC11188gw2.m29876I(IF1.m3439d(String.class)), AbstractC11188gw2.m29876I(IF1.m3439d(C6154d.class))))), string);
            } catch (Throwable th) {
                m34972o = AbstractC13426uh0.m34972o(th);
            }
            Throwable m31478a = C11574jI1.m31478a(m34972o);
            if (m31478a != null) {
                boolean z = AbstractC6364w.f42790a;
                AbstractC6363v.m28588b("TpatSender", "Failed to decode stored tpats: " + m31478a);
            }
            if (C11574jI1.m31478a(m34972o) != null) {
                m34972o = new LinkedHashMap();
            }
            Map map = (Map) m34972o;
            if (map != null) {
                return map;
            }
        }
        return new LinkedHashMap();
    }

    /* renamed from: a */
    public final void m28160a(Map map) {
        Object m34972o;
        try {
            FilePreferences filePreferences = this.f42332d;
            C13027sB0 c13027sB0 = AbstractC13190tB0.f57600d;
            C14084yj1 c14084yj1 = c13027sB0.f57602b;
            GF0 gf0 = GF0.f4863c;
            filePreferences.m28187a("FAILED_TPATS", c13027sB0.m34609c(AbstractC12586pY0.m33263F(c14084yj1, IF1.f6249a.mo3770d(IF1.m3438c(AbstractC11188gw2.m29876I(IF1.m3439d(String.class)), AbstractC11188gw2.m29876I(IF1.m3439d(C6154d.class))))), map)).m28192b();
            m34972o = Ti2.f14964a;
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        if (C11574jI1.m31478a(m34972o) != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28588b("TpatSender", "Failed to encode the about to storing tpats: " + map);
        }
    }
}
