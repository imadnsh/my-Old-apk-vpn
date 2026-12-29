package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcyn implements zzdfq, zzbfr, zzdje {
    private final zzflq zza;
    private final zzdeu zzb;
    private final zzdfz zzc;
    private final zzdgv zzf;
    private final AtomicBoolean zzd = new AtomicBoolean();
    private final AtomicBoolean zze = new AtomicBoolean();
    private final AtomicBoolean zzg = new AtomicBoolean();

    public zzcyn(zzflq zzflqVar, zzdeu zzdeuVar, zzdfz zzdfzVar, zzdgv zzdgvVar) {
        this.zza = zzflqVar;
        this.zzb = zzdeuVar;
        this.zzc = zzdfzVar;
        this.zzf = zzdgvVar;
    }

    private final void zzd() {
        if (this.zzd.compareAndSet(false, true)) {
            this.zzb.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdI() {
        if (this.zza.zze == 4) {
            zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdje
    public final void zzdJ() {
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final void zzdk(zzbfq zzbfqVar) {
        int i = this.zza.zze;
        if (i == 1) {
            if (zzbfqVar.zzj) {
                zzd();
            }
        } else if (i == 4 && zzbfqVar.zzj && this.zzg.compareAndSet(false, true)) {
            this.zzf.zza();
        }
        if (zzbfqVar.zzj && this.zze.compareAndSet(false, true)) {
            this.zzc.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdfq
    public final synchronized void zzg() {
        int i = this.zza.zze;
        if (i == 1 || i == 4 || i == 3) {
            return;
        }
        zzd();
    }
}
