package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzene implements zzend {
    public final zzend zza;
    private final zzgvq zzb;

    public zzene(zzend zzendVar, zzgvq zzgvqVar) {
        this.zza = zzendVar;
        this.zzb = zzgvqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        return this.zza.zza(zzfmbVar, zzflqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final ListenableFuture zzb(zzfmb zzfmbVar, zzflq zzflqVar) {
        return zzheh.zzk(this.zza.zzb(zzfmbVar, zzflqVar), this.zzb, zzcgv.zza);
    }
}
