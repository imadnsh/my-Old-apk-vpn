package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgqt implements zzgqp {
    private final zzgho zza;
    private final zzgho zzb;
    private final zzioz zzc;
    private final zzgsw zzd;
    private final ExecutorService zze;

    public zzgqt(zzgho zzghoVar, zzgho zzghoVar2, zzioz zziozVar, ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = zzghoVar;
        this.zzb = zzghoVar2;
        this.zzc = zziozVar;
        this.zzd = zzgswVar;
        this.zze = executorService;
    }

    private final ListenableFuture zzi(zzgil zzgilVar) {
        ListenableFuture zzb = this.zza.zzb(zzgilVar);
        this.zzd.zze(20303, zzb);
        return zzb;
    }

    private final ListenableFuture zzj(byte[] bArr) {
        ListenableFuture zzb = this.zzb.zzb(bArr);
        this.zzd.zze(20305, zzb);
        return zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zza() {
        return zzheh.zza(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzb() {
        ListenableFuture zza = this.zza.zza();
        this.zzd.zze(20302, zza);
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzc(final zzgil zzgilVar, byte[] bArr, byte[] bArr2) {
        ListenableFuture zzb = ((zzgho) this.zzc.zzb()).zzb(bArr);
        this.zzd.zze(20307, zzb);
        return (zzhdy) zzheh.zzj(zzhdy.zzw(zzheh.zzl(zzb, zzj(bArr2))), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgqr
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgqt.this.zzh(zzgilVar, (List) obj);
            }
        }, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzd(final zzgil zzgilVar, byte[] bArr) {
        return (zzhdy) zzheh.zzj(zzhdy.zzw(zzj(bArr)), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzgqq
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzgqt.this.zzg(zzgilVar, (Void) obj);
            }
        }, zzhey.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final ListenableFuture zze() {
        ListenableFuture zza = this.zzb.zza();
        this.zzd.zze(20304, zza);
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzgqp
    public final ListenableFuture zzf() {
        ListenableFuture zzd = zzheh.zzd(zzgqs.zza, this.zze);
        this.zzd.zze(20312, zzd);
        return zzd;
    }

    public final /* synthetic */ ListenableFuture zzg(zzgil zzgilVar, Void r2) {
        return zzi(zzgilVar);
    }

    public final /* synthetic */ ListenableFuture zzh(zzgil zzgilVar, List list) {
        return zzi(zzgilVar);
    }
}
