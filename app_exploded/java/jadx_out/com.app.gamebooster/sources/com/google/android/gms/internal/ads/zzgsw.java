package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzgsw {
    private final zzgic zza;
    private final zzgff zzb;

    public zzgsw(zzgff zzgffVar, zzgic zzgicVar) {
        this.zza = zzgicVar;
        this.zzb = zzgffVar;
    }

    public final zzgsu zza(int i) {
        return new zzgsu(i, this.zzb, this.zza);
    }

    public final void zzb(int i) {
        this.zza.zzb(i - 1, -1L, null, null);
    }

    public final void zzc(int i, String str) {
        this.zza.zzb(i - 1, -1L, null, str);
    }

    public final void zzd(int i, Throwable th) {
        this.zza.zzb(i - 1, -1L, th, null);
    }

    public final ListenableFuture zze(int i, ListenableFuture listenableFuture) {
        zzgsu zza = zza(i);
        zza.zza();
        zzheh.zzs(listenableFuture, new zzgsv(this, zza), zzhey.zza());
        return listenableFuture;
    }

    public final void zzf(int i, Runnable runnable) {
        try {
            zza(i).zza();
            runnable.run();
        } finally {
        }
    }
}
