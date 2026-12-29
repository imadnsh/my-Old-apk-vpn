package com.google.android.gms.internal.ads;

import java.io.Closeable;
import java.io.IOException;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzavj extends zzioq implements Closeable {
    static {
        zziox.zzb(zzavj.class);
    }

    public zzavj(zzior zziorVar, zzavi zzaviVar) throws IOException {
        zzd(zziorVar, zziorVar.zzb(), zzaviVar);
    }

    @Override // com.google.android.gms.internal.ads.zzioq, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // com.google.android.gms.internal.ads.zzioq
    public final String toString() {
        String obj = this.zzc.toString();
        StringBuilder sb = new StringBuilder(MA2.m4657f(7, obj));
        sb.append("model(");
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
