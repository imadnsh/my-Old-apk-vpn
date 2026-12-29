package com.vungle.ads.internal.network;

import java.io.IOException;
import okio.Buffer;
import okio.BufferedSource;
import okio.ForwardingSource;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.network.i */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C6164i extends ForwardingSource {

    /* renamed from: a */
    public final /* synthetic */ C6165j f42297a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6164i(C6165j c6165j, BufferedSource bufferedSource) {
        super(bufferedSource);
        this.f42297a = c6165j;
    }

    @Override // okio.ForwardingSource, okio.Source
    public final long read(Buffer buffer, long j) {
        AbstractC10379bz0.m10865q(buffer, "sink");
        try {
            return super.read(buffer, j);
        } catch (IOException e) {
            this.f42297a.m28125a(e);
            throw e;
        }
    }
}
