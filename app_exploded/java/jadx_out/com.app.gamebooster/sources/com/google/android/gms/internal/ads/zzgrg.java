package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgrg implements zzgqp {
    private final ExecutorService zza;
    private final zzgsw zzb;

    public zzgrg(ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = executorService;
        this.zzb = zzgswVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zza() {
        return zzheh.zza(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzb() {
        ListenableFuture zzd = zzheh.zzd(zzgrf.zza, this.zza);
        this.zzb.zze(20311, zzd);
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzc(zzgil zzgilVar, byte[] bArr, byte[] bArr2) {
        return zzheh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzd(zzgil zzgilVar, byte[] bArr) {
        return zzheh.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final ListenableFuture zze() {
        return zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final ListenableFuture zzf() {
        ListenableFuture zzd = zzheh.zzd(zzgre.zza, this.zza);
        this.zzb.zze(20312, zzd);
        return zzd;
    }
}
