package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzepx implements zzhed {
    final /* synthetic */ zzflq zza;
    final /* synthetic */ zzepy zzb;

    public zzepx(zzepy zzepyVar, zzflq zzflqVar) {
        this.zza = zzflqVar;
        Objects.requireNonNull(zzepyVar);
        this.zzb = zzepyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzepy zzepyVar = this.zzb;
        synchronized (zzepyVar) {
            try {
                zzepz zzc = zzepyVar.zzc();
                zzflq zzflqVar = this.zza;
                zzc.zzc(th, zzflqVar);
                zzflq zza = zzepyVar.zzc().zza();
                if (zzflqVar.zzav) {
                    while (zza != null) {
                        zzepyVar.zzb(zza);
                        zza = zzepyVar.zzc().zza();
                    }
                } else if (zza != null) {
                    zzepyVar.zzb(zza);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzepy zzepyVar = this.zzb;
        zzeqp zzeqpVar = (zzeqp) obj;
        synchronized (zzepyVar) {
            try {
                zzepyVar.zzc().zzb(zzeqpVar, this.zza);
                zzflq zza = zzepyVar.zzc().zza();
                if (zza != null) {
                    zzepyVar.zzb(zza);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
