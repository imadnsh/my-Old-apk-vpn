package com.vungle.ads.internal.network;

import com.safedk.android.internal.partials.LiftoffMonetizeNetworkBridge;
import java.io.IOException;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Okio;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.network.j */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6165j extends ResponseBody {

    /* renamed from: a */
    public final ResponseBody f42298a;

    /* renamed from: b */
    public final BufferedSource f42299b;

    /* renamed from: c */
    public IOException f42300c;

    public C6165j(ResponseBody responseBody) {
        AbstractC10379bz0.m10865q(responseBody, "delegate");
        this.f42298a = responseBody;
        this.f42299b = Okio.buffer(new C6164i(this, LiftoffMonetizeNetworkBridge.retrofitExceptionCatchingRequestBody_source(responseBody)));
    }

    /* renamed from: a */
    public final void m28125a(IOException iOException) {
        this.f42300c = iOException;
    }

    @Override // okhttp3.ResponseBody, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f42298a.close();
    }

    @Override // okhttp3.ResponseBody
    public final long contentLength() {
        return this.f42298a.contentLength();
    }

    @Override // okhttp3.ResponseBody
    public final MediaType contentType() {
        return this.f42298a.contentType();
    }

    @Override // okhttp3.ResponseBody
    public final BufferedSource source() {
        return this.f42299b;
    }

    /* renamed from: a */
    public final void m28124a() {
        IOException iOException = this.f42300c;
        if (iOException != null) {
            throw iOException;
        }
    }
}
