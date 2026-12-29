package com.vungle.ads.internal.network;

import com.ironsource.C3597R5;
import com.ironsource.C4933c7;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.internal.model.C6059j3;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6112u1;
import com.vungle.ads.internal.model.C6132y1;
import com.vungle.ads.internal.network.converters.C6151b;
import com.vungle.ads.internal.network.converters.C6153d;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import p000.AbstractC10379bz0;
import p000.AbstractC12586pY0;
import p000.AbstractC13190tB0;
import p000.AbstractC8207tz;
import p000.C10428cG1;
import p000.IF1;

/* renamed from: com.vungle.ads.internal.network.g0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6161g0 {

    /* renamed from: c */
    public static final AbstractC13190tB0 f42290c = AbstractC12586pY0.m33275c(C6155d0.f42283a);

    /* renamed from: d */
    public static final C10428cG1 f42291d = new C10428cG1("[^\\t\\x20-\\x7E]");

    /* renamed from: a */
    public final Call.Factory f42292a;

    /* renamed from: b */
    public final C6151b f42293b;

    public C6161g0(OkHttpClient okHttpClient) {
        AbstractC10379bz0.m10865q(okHttpClient, "okHttpClient");
        this.f42292a = okHttpClient;
        this.f42293b = new C6151b();
    }

    /* renamed from: b */
    public final C6168m m28112b(String str, String str2, C6132y1 c6132y1) {
        AbstractC10379bz0.m10865q(str, C4933c7.f34685d0);
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(c6132y1, "body");
        try {
            AbstractC13190tB0 abstractC13190tB0 = f42290c;
            try {
                return new C6168m(this.f42292a.newCall(m28106a(this, str, str2, null, null, 12).post(RequestBody.INSTANCE.create(abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6132y1.class)), c6132y1), (MediaType) null)).build()), new C6153d(IF1.m3439d(C6059j3.class)));
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: c */
    public final C6168m m28114c(String str, String str2, C6132y1 c6132y1) {
        AbstractC10379bz0.m10865q(str, C4933c7.f34685d0);
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(c6132y1, "body");
        try {
            AbstractC13190tB0 abstractC13190tB0 = f42290c;
            try {
                return new C6168m(this.f42292a.newCall(m28106a(this, str, str2, null, null, 12).post(RequestBody.INSTANCE.create(abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6132y1.class)), c6132y1), (MediaType) null)).build()), this.f42293b);
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public static Request.Builder m28106a(C6161g0 c6161g0, String str, String str2, String str3, Map map, int i) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            map = null;
        }
        c6161g0.getClass();
        Request.Builder addHeader = new Request.Builder().url(str2).addHeader("User-Agent", AbstractC6157e0.m28104a(str)).addHeader("Vungle-Version", "7.1.0").addHeader("Content-Type", C3597R5.f29669M);
        if (map != null) {
            Headers.Builder builder = new Headers.Builder();
            for (Map.Entry entry : map.entrySet()) {
                try {
                    builder.add((String) entry.getKey(), AbstractC6157e0.m28104a((String) entry.getValue()));
                } catch (IllegalArgumentException unused) {
                    boolean z = AbstractC6364w.f42790a;
                    AbstractC6363v.m28586a("VungleApiImpl", C6159f0.f42286a);
                }
            }
            addHeader.headers(builder.build());
        }
        if (str3 != null) {
            addHeader.addHeader("X-Vungle-Placement-Ref-Id", AbstractC6157e0.m28104a(str3));
        }
        String m28121c = AbstractC6163h0.m28121c();
        if (m28121c != null) {
            addHeader.addHeader("X-VUNGLE-APP-VERSION", AbstractC6157e0.m28104a(m28121c));
        }
        String m28119b = AbstractC6163h0.m28119b();
        if (m28119b != null) {
            addHeader.addHeader("X-Vungle-App-Id", AbstractC6157e0.m28104a(m28119b));
        }
        return addHeader;
    }

    /* renamed from: b */
    public final C6168m m28113b(String str, String str2, RequestBody requestBody) {
        AbstractC10379bz0.m10865q(str, C4933c7.f34685d0);
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestBody, "requestBody");
        return new C6168m(this.f42292a.newCall(m28107a(str, HttpUrl.INSTANCE.get(str2).newBuilder().build()).post(requestBody).build()), this.f42293b);
    }

    /* renamed from: c */
    public final C6168m m28115c(String str, String str2, RequestBody requestBody) {
        AbstractC10379bz0.m10865q(str, C4933c7.f34685d0);
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestBody, "requestBody");
        return new C6168m(this.f42292a.newCall(m28107a(str, HttpUrl.INSTANCE.get(str2).newBuilder().build()).post(requestBody).build()), this.f42293b);
    }

    /* renamed from: a */
    public static Request.Builder m28107a(String str, HttpUrl httpUrl) {
        Request.Builder addHeader = new Request.Builder().url(httpUrl).addHeader("User-Agent", AbstractC6157e0.m28104a(str)).addHeader("Vungle-Version", "7.1.0").addHeader("Content-Type", CommonGatewayClient.HEADER_PROTOBUF);
        String m28119b = AbstractC6163h0.m28119b();
        if (m28119b != null) {
            addHeader.addHeader("X-Vungle-App-Id", AbstractC6157e0.m28104a(m28119b));
        }
        String m28121c = AbstractC6163h0.m28121c();
        if (m28121c != null) {
            addHeader.addHeader("X-VUNGLE-APP-VERSION", AbstractC6157e0.m28104a(m28121c));
        }
        return addHeader;
    }

    /* renamed from: a */
    public final C6168m m28108a(String str, String str2, C6132y1 c6132y1) {
        List m28042a;
        AbstractC10379bz0.m10865q(str, C4933c7.f34685d0);
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(c6132y1, "body");
        try {
            AbstractC13190tB0 abstractC13190tB0 = f42290c;
            String m34609c = abstractC13190tB0.m34609c(AbstractC12586pY0.m33263F(abstractC13190tB0.f57602b, IF1.m3439d(C6132y1.class)), c6132y1);
            C6112u1 m28064c = c6132y1.m28064c();
            try {
                return new C6168m(this.f42292a.newCall(m28106a(this, str, str2, (m28064c == null || (m28042a = m28064c.m28042a()) == null) ? null : (String) AbstractC8207tz.m34797S0(m28042a), null, 8).post(RequestBody.INSTANCE.create(m34609c, (MediaType) null)).build()), new C6153d(IF1.m3439d(C6071m0.class)));
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: a */
    public final C6168m m28109a(String str, String str2, EnumC6160g enumC6160g, Map map, RequestBody requestBody) {
        Request build;
        AbstractC10379bz0.m10865q(str, C4933c7.f34685d0);
        AbstractC10379bz0.m10865q(str2, "url");
        AbstractC10379bz0.m10865q(enumC6160g, "requestType");
        Request.Builder m28106a = m28106a(this, str, str2, null, map, 4);
        int ordinal = enumC6160g.ordinal();
        if (ordinal == 0) {
            build = m28106a.get().build();
        } else {
            if (ordinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            if (requestBody == null) {
                requestBody = RequestBody.Companion.create$default(RequestBody.INSTANCE, new byte[0], (MediaType) null, 0, 0, 6, (Object) null);
            }
            build = m28106a.post(requestBody).build();
        }
        return new C6168m(this.f42292a.newCall(build), this.f42293b);
    }

    /* renamed from: a */
    public final C6168m m28110a(String str, String str2, RequestBody requestBody) {
        AbstractC10379bz0.m10865q(str, C4933c7.f34685d0);
        AbstractC10379bz0.m10865q(str2, "path");
        AbstractC10379bz0.m10865q(requestBody, "requestBody");
        return new C6168m(this.f42292a.newCall(m28107a(str, HttpUrl.INSTANCE.get(str2).newBuilder().build()).post(requestBody).build()), this.f42293b);
    }

    /* renamed from: a */
    public final C6168m m28111a(RequestBody requestBody) {
        AbstractC10379bz0.m10865q(requestBody, "requestBody");
        return new C6168m(this.f42292a.newCall(m28106a(this, "debug", HttpUrl.INSTANCE.get("https://events.ads.vungle.com/rtadebugging").newBuilder().build().getUrl(), null, null, 12).post(requestBody).build()), this.f42293b);
    }
}
