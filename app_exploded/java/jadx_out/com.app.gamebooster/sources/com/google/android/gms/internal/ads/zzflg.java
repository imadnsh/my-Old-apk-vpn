package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzflg implements zzevc {
    final /* synthetic */ zzflh zza;

    public zzflg(zzflh zzflhVar) {
        Objects.requireNonNull(zzflhVar);
        this.zza = zzflhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final void zza() {
        zzflh zzflhVar = this.zza;
        synchronized (zzflhVar) {
            zzflhVar.zzw(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzflh zzflhVar = this.zza;
        zzdwx zzdwxVar = (zzdwx) obj;
        synchronized (zzflhVar) {
            try {
                zzflhVar.zzw(zzdwxVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeI)).booleanValue()) {
                    zzdwxVar.zzh().zza = zzflhVar.zzu();
                }
                zzflhVar.zzv().zzj();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
