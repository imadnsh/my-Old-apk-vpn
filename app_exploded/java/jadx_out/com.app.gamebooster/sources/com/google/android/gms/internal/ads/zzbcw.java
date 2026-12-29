package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbcw implements Runnable {
    final /* synthetic */ zzbcy zza;

    public zzbcw(zzbcy zzbcyVar) {
        Objects.requireNonNull(zzbcyVar);
        this.zza = zzbcyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzd();
    }
}
