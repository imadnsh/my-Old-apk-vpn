package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzefi implements zzasw {
    final /* synthetic */ zzefj zza;

    public zzefi(zzefj zzefjVar) {
        Objects.requireNonNull(zzefjVar);
        this.zza = zzefjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzasw
    public final void zza(int i) {
        zzasx zzd;
        try {
            zzfsi zza = zzfsj.zza();
            zza.zzh(i != 0 ? i != 1 ? i != 2 ? i != 3 ? 7 : 6 : 5 : 4 : 3);
            if (i == 0 && (zzd = this.zza.zzc().zzd()) != null) {
                zza.zzb(zzd.zzb());
                zza.zzc(zzd.zzc());
                zza.zzd(zzd.zzd());
                zza.zze(zzd.zze());
                zza.zzf(zzd.zzf());
                if (!TextUtils.isEmpty(zzd.zza())) {
                    zza.zza(zzd.zza());
                }
                if (!TextUtils.isEmpty(zzd.zzg())) {
                    zza.zzg(zzd.zzg());
                }
            }
            zzefj zzefjVar = this.zza;
            zzefjVar.zzc().zzc();
            zzeaw zzd2 = zzefjVar.zzd();
            String encodeToString = Base64.encodeToString(((zzfsj) zza.zzbu()).zzaN(), 1);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgf)).booleanValue()) {
                zzeav zza2 = zzd2.zza();
                zza2.zzc("action", "irda");
                zza2.zzc("irdd", encodeToString);
                zza2.zzf();
            }
            zzefjVar.zze().zzQ(true);
        } catch (Exception e) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgg)).booleanValue()) {
                zzefj zzefjVar2 = this.zza;
                if (zzefjVar2.zzb == null) {
                    zzefjVar2.zzb = zzcbc.zzc(zzefjVar2.zzb());
                }
                zzefjVar2.zzb.zzh(e, "InstallReferrerUnsampled.onInstallReferrerSetupFinished");
                return;
            }
            zzefj zzefjVar3 = this.zza;
            if (zzefjVar3.zza == null) {
                zzefjVar3.zza = zzcbc.zza(zzefjVar3.zzb());
            }
            zzefjVar3.zza.zzh(e, "InstallReferrer.onInstallReferrerSetupFinished");
        }
    }
}
