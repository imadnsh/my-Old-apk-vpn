package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdyh {
    private final zzeaw zza;

    public zzdyh(zzeaw zzeawVar) {
        this.zza = zzeawVar;
    }

    public final boolean zza(zzgdm zzgdmVar) {
        if (zzgdmVar.zzj()) {
            zzeav zza = this.zza.zza();
            zza.zzc("action", "aq_ad_closed");
            zza.zzc("gqi", zzgdmVar.zza());
            zza.zzc("aq_ad_duration", String.valueOf(zzgdmVar.zzb()));
            zza.zzc("aq_ad_bounce_cnt", String.valueOf(zzgdmVar.zzc()));
            zza.zzc("aq_time_away", String.valueOf(zzgdmVar.zzg()));
            return zza.zze().equals(com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
        }
        zzeav zza2 = this.zza.zza();
        zza2.zzc("action", "aq_ad_kill");
        zza2.zzc("gqi", zzgdmVar.zza());
        zza2.zzc("aq_ad_duration", String.valueOf(zzgdmVar.zzb()));
        zza2.zzc("aq_ad_bounce_cnt", String.valueOf(zzgdmVar.zzc()));
        zza2.zzc("aq_time_away", String.valueOf(zzgdmVar.zzg()));
        zza2.zzc("aq_is_os_kill", String.valueOf(zzgdmVar.zze()));
        return zza2.zze().equals(com.google.android.gms.ads.internal.util.client.zzt.SUCCESS);
    }
}
