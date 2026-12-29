package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzgit {
    private final zzioz zza;
    private final zzioz zzb;
    private final zzioz zzc;
    private final zzioz zzd;
    private final ExecutorService zze;
    private final zzgsw zzf;
    private final int zzg;

    public zzgit(zzioz zziozVar, zzioz zziozVar2, zzioz zziozVar3, zzioz zziozVar4, zzgfx zzgfxVar, ExecutorService executorService, zzgsw zzgswVar) {
        this.zza = zziozVar;
        this.zzb = zziozVar2;
        this.zzc = zziozVar3;
        this.zzd = zziozVar4;
        this.zze = executorService;
        this.zzf = zzgswVar;
        this.zzg = zzgfxVar.zzO();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final ListenableFuture zzd(final int i) {
        return (zzhdy) zzheh.zzj(zzhdy.zzw(zzheh.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgip
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return zzgit.this.zzc(i);
            }
        }, this.zze)), zzgiq.zza, zzhey.zza());
    }

    public final /* synthetic */ zzgsw zza() {
        return this.zzf;
    }

    public final ListenableFuture zzb(int i, boolean z) {
        ListenableFuture zzd = zzd(i);
        return (!z || i == this.zzg) ? zzd : (zzhdy) zzheh.zzj((zzhdy) zzheh.zzg(zzhdy.zzw(zzd), Throwable.class, zzgis.zza, zzhey.zza()), new zzgio(this), zzhey.zza());
    }

    public final /* synthetic */ zzgim zzc(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return (zzgim) this.zza.zzb();
        }
        if (i2 == 2) {
            return (zzgim) this.zzb.zzb();
        }
        if (i2 == 3) {
            return (zzgim) this.zzc.zzb();
        }
        if (i2 == 4) {
            return (zzgim) this.zzd.zzb();
        }
        throw new IllegalArgumentException();
    }

    public final /* synthetic */ int zze() {
        return this.zzg;
    }
}
