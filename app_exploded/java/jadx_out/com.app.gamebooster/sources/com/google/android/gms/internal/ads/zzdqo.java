package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdqo implements zzbfr {
    final /* synthetic */ String zza;
    final /* synthetic */ zzdqz zzb;

    public zzdqo(zzdqz zzdqzVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzdqzVar);
        this.zzb = zzdqzVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbfr
    public final void zzdk(zzbfq zzbfqVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcC)).booleanValue()) {
            synchronized (this) {
                try {
                    if (zzbfqVar.zzj) {
                        zzdqz zzdqzVar = this.zzb;
                        if (zzdqzVar.zzaa() != null) {
                            zzdqzVar.zzab().put(this.zza, Boolean.TRUE);
                            if (zzdqzVar.zzaa() == null) {
                                return;
                            } else {
                                zzdqzVar.zzu(zzdqzVar.zzaa().zzdG(), zzdqzVar.zzaa().zzh(), zzdqzVar.zzaa().zzi(), true);
                            }
                        }
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (zzbfqVar.zzj) {
            zzdqz zzdqzVar2 = this.zzb;
            if (zzdqzVar2.zzaa() != null) {
                zzdqzVar2.zzab().put(this.zza, Boolean.TRUE);
                if (zzdqzVar2.zzaa() == null) {
                    return;
                }
                zzdqzVar2.zzu(zzdqzVar2.zzaa().zzdG(), zzdqzVar2.zzaa().zzh(), zzdqzVar2.zzaa().zzi(), true);
            }
        }
    }
}
