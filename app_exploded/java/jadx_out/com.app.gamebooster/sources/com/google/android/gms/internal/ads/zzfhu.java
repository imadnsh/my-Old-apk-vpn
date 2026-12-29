package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzfhu implements zzevc {
    final /* synthetic */ zzfhx zza;

    public zzfhu(zzfhx zzfhxVar) {
        Objects.requireNonNull(zzfhxVar);
        this.zza = zzfhxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final void zza() {
        zzfhx zzfhxVar = this.zza;
        synchronized (zzfhxVar) {
            zzfhxVar.zza = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcwk zzcwkVar = (zzcwk) obj;
        zzfhx zzfhxVar = this.zza;
        synchronized (zzfhxVar) {
            try {
                zzcwk zzcwkVar2 = zzfhxVar.zza;
                if (zzcwkVar2 != null) {
                    zzcwkVar2.zzd();
                }
                zzfhxVar.zza = zzcwkVar;
                zzcwkVar.zza(zzfhxVar);
                zzfhxVar.zzU().zzt(new zzcwl(zzcwkVar, zzfhxVar, zzfhxVar.zzU(), zzfhxVar.zzV()));
                zzcwkVar.zzj();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
