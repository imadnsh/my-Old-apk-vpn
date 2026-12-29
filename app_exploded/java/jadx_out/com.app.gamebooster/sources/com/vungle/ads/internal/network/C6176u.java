package com.vungle.ads.internal.network;

import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.Buffer;
import okio.BufferedSink;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.network.u */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6176u extends RequestBody {

    /* renamed from: a */
    public final /* synthetic */ RequestBody f42335a;

    /* renamed from: b */
    public final /* synthetic */ Buffer f42336b;

    public C6176u(RequestBody requestBody, Buffer buffer) {
        this.f42335a = requestBody;
        this.f42336b = buffer;
    }

    @Override // okhttp3.RequestBody
    public final long contentLength() {
        return this.f42336b.size();
    }

    @Override // okhttp3.RequestBody
    /* renamed from: contentType */
    public final MediaType getContentType() {
        return this.f42335a.getContentType();
    }

    @Override // okhttp3.RequestBody
    public final void writeTo(BufferedSink bufferedSink) {
        AbstractC10379bz0.m10865q(bufferedSink, "sink");
        bufferedSink.write(this.f42336b.snapshot());
    }
}
