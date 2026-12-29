package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgqn implements zzgqh {
    private final zzgof zza;
    private final ExecutorService zzb;
    private final zzgsw zzc;

    public zzgqn(zzgof zzgofVar, ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = zzgofVar;
        this.zzb = executorService;
        this.zzc = zzgswVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zza() {
        return zzheh.zza(Boolean.TRUE);
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzb() {
        ListenableFuture zzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgqm
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgqn.this.zzf();
            }
        }, this.zzb);
        this.zzc.zze(15302, zzd);
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzc(final zzgil zzgilVar, final byte[] bArr, final byte[] bArr2) {
        ListenableFuture zzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgql
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzgqn.this.zzi(zzgilVar, bArr, bArr2);
                return null;
            }
        }, this.zzb);
        this.zzc.zze(15321, zzd);
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqg
    public final ListenableFuture zzd(final zzgil zzgilVar, final byte[] bArr) {
        ListenableFuture zzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgqk
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzgqn.this.zzh(zzgilVar, bArr);
                return null;
            }
        }, this.zzb);
        this.zzc.zze(15305, zzd);
        return zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzgqh
    public final ListenableFuture zze() {
        ListenableFuture zzd = zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgqj
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgqn.this.zzg();
            }
        }, this.zzb);
        this.zzc.zze(15314, zzd);
        return zzd;
    }

    public final /* synthetic */ zzgil zzf() {
        zzgil zzc = this.zza.zzc(1);
        return zzc == null ? zzgil.zzi() : zzc;
    }

    public final /* synthetic */ zzgbh zzg() {
        return this.zza.zzb(1);
    }

    public final /* synthetic */ Void zzh(zzgil zzgilVar, byte[] bArr) {
        this.zza.zza(zzgilVar, null, bArr);
        return null;
    }

    public final /* synthetic */ Void zzi(zzgil zzgilVar, byte[] bArr, byte[] bArr2) {
        this.zza.zza(zzgilVar, bArr, bArr2);
        return null;
    }
}
