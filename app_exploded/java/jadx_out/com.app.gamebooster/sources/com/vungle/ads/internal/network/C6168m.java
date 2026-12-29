package com.vungle.ads.internal.network;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import com.vungle.ads.internal.network.converters.InterfaceC6150a;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import okhttp3.Call;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.Buffer;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C11411iI1;
import p000.C11574jI1;

/* renamed from: com.vungle.ads.internal.network.m */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6168m {

    /* renamed from: a */
    public final Call f42305a;

    /* renamed from: b */
    public final InterfaceC6150a f42306b;

    static {
        new C6162h();
    }

    public C6168m(Call call, InterfaceC6150a interfaceC6150a) {
        AbstractC10379bz0.m10865q(call, "rawCall");
        AbstractC10379bz0.m10865q(interfaceC6150a, "responseConverter");
        this.f42305a = call;
        this.f42306b = interfaceC6150a;
    }

    /* renamed from: a */
    public final void m28129a(InterfaceC6144a interfaceC6144a) {
        Call call;
        AbstractC10379bz0.m10865q(interfaceC6144a, "callback");
        synchronized (this) {
            call = this.f42305a;
        }
        LiftoffMonetizeNetworkBridge.okhttp3CallEnqueue(call, new C6167l(this, interfaceC6144a));
    }

    /* renamed from: a */
    public final C6170o m28127a() {
        Call call;
        Object m34972o;
        synchronized (this) {
            call = this.f42305a;
        }
        try {
            m34972o = m28128a(LiftoffMonetizeNetworkBridge.okhttp3CallExecute(call));
        } catch (Throwable th) {
            m34972o = AbstractC13426uh0.m34972o(th);
        }
        Throwable m31478a = C11574jI1.m31478a(m34972o);
        if (m31478a != null) {
            boolean z = AbstractC6364w.f42790a;
            StringBuilder m17298a = AbstractC3251l.m17298a("[execute] Failed to parse response:  ");
            m17298a.append(m31478a.getLocalizedMessage());
            AbstractC6363v.m28588b("OkHttpCall", m17298a.toString());
        }
        if (m34972o instanceof C11411iI1) {
            m34972o = null;
        }
        return (C6170o) m34972o;
    }

    /* renamed from: a */
    public final C6170o m28128a(Response response) {
        ResponseBody okhttp3Response_body = LiftoffMonetizeNetworkBridge.okhttp3Response_body(response);
        if (okhttp3Response_body == null) {
            return null;
        }
        Response build = response.newBuilder().body(new C6166k(okhttp3Response_body.get$contentType(), okhttp3Response_body.getContentLength())).build();
        int code = build.code();
        if (code >= 200 && code < 300) {
            if (code != 204 && code != 205) {
                C6165j c6165j = new C6165j(okhttp3Response_body);
                try {
                    return AbstractC6169n.m28130a(this.f42306b.mo28100a(c6165j), build);
                } catch (Throwable th) {
                    c6165j.m28124a();
                    throw th;
                }
            }
            okhttp3Response_body.close();
            return AbstractC6169n.m28130a(null, build);
        }
        try {
            Buffer buffer = new Buffer();
            LiftoffMonetizeNetworkBridge.retrofitExceptionCatchingRequestBody_source(okhttp3Response_body).readAll(buffer);
            ResponseBody.INSTANCE.create(buffer, okhttp3Response_body.get$contentType(), okhttp3Response_body.getContentLength());
            C6170o m28131a = AbstractC6169n.m28131a(build);
            okhttp3Response_body.close();
            return m28131a;
        } finally {
        }
    }
}
