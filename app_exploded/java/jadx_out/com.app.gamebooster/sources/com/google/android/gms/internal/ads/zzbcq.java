package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbcq implements Runnable {
    final /* synthetic */ zzbcr zza;

    public zzbcq(zzbcr zzbcrVar) {
        Objects.requireNonNull(zzbcrVar);
        this.zza = zzbcrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbjr.zza(this.zza.zza);
    }
}
