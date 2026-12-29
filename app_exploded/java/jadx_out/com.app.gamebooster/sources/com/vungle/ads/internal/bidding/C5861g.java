package com.vungle.ads.internal.bidding;

import android.content.Context;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.GzipEncodeError;
import com.vungle.ads.JsonEncodeError;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.C6021c4;
import com.vungle.ads.internal.model.C6132y1;
import com.vungle.ads.internal.model.C6139z3;
import com.vungle.ads.internal.network.AbstractC6163h0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6339a;
import com.vungle.ads.internal.util.AbstractC6360s;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import com.vungle.ads.internal.util.C6345d;
import com.vungle.ads.internal.util.C6362u;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13019s81;
import p000.AbstractC13190tB0;
import p000.IF1;
import p000.InterfaceC13254te0;
import p000.OM0;

/* renamed from: com.vungle.ads.internal.bidding.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C5861g {

    /* renamed from: a */
    public final Context f41630a;

    /* renamed from: b */
    public final InterfaceC13254te0 f41631b;

    /* renamed from: c */
    public C6003m2 f41632c;

    /* renamed from: d */
    public int f41633d;

    /* renamed from: e */
    public final AbstractC13190tB0 f41634e;

    /* renamed from: f */
    public long f41635f;

    public C5861g(Context context, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "currentTimeMillis");
        this.f41630a = context;
        this.f41631b = interfaceC13254te0;
        this.f41632c = new C6003m2(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUESTED);
        this.f41634e = AbstractC12586pY0.m33275c(C5860f.f41629a);
        C6345d c6345d = C6345d.f42751f;
        AbstractC6339a.m28496a(new C5856b(this));
    }

    /* renamed from: a */
    public final String m27634a() {
        VungleApiClient vungleApiClient = (VungleApiClient) AbstractC13019s81.m34079V(OM0.f10861a, new C5859e(this.f41630a)).getValue();
        ConfigManager.INSTANCE.getClass();
        C6132y1 m28084a = vungleApiClient.m28084a(!ConfigManager.m27610v(), ConfigManager.m27592d());
        C6021c4 c6021c4 = new C6021c4(m28084a.m28060a(), m28084a.m28065d(), m28084a.m28063b(), new C6139z3(AbstractC6163h0.m28123d()), this.f41633d);
        AbstractC13190tB0 abstractC13190tB0 = this.f41634e;
        return abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6021c4.class)), c6021c4);
    }

    /* renamed from: b */
    public final C5858d m27635b() {
        this.f41633d++;
        AnalyticsClient.m27563a(AnalyticsClient.INSTANCE, this.f41632c, (C6362u) null, 6);
        try {
            String m27634a = m27634a();
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("BidTokenEncoder", "BidToken: " + m27634a);
            try {
                String str = "6:" + AbstractC6360s.m28556a(m27634a);
                AbstractC6363v.m28583a("BidTokenEncoder", "After conversion: " + str);
                return new C5858d(str, "");
            } catch (Throwable th) {
                StringBuilder m17298a = AbstractC3251l.m17298a("Fail to gzip token data. ");
                m17298a.append(th.getLocalizedMessage());
                String sb = m17298a.toString();
                new GzipEncodeError(sb).logErrorNoReturnValue$vungle_ads_release();
                return new C5858d("", sb);
            }
        } catch (Throwable th2) {
            StringBuilder m17298a2 = AbstractC3251l.m17298a("Failed to encode TokenParameters. ");
            m17298a2.append(th2.getLocalizedMessage());
            String sb2 = m17298a2.toString();
            new JsonEncodeError(sb2).logErrorNoReturnValue$vungle_ads_release();
            return new C5858d("", sb2);
        }
    }

    /* renamed from: c */
    public final void m27636c() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("BidTokenEncoder", "BidTokenEncoder#onBackground()");
        this.f41635f = ((Number) this.f41631b.invoke()).longValue();
    }

    /* renamed from: d */
    public final void m27637d() {
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("BidTokenEncoder", "BidTokenEncoder#onForeground()");
        ConfigManager.INSTANCE.getClass();
        if (((Number) this.f41631b.invoke()).longValue() > this.f41635f + ConfigManager.m27605q()) {
            this.f41633d = 0;
            this.f41635f = 0L;
        }
    }
}
