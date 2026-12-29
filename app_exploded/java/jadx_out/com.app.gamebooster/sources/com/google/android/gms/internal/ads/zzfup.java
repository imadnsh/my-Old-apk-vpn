package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfup extends zzbhm {
    private zzfuk zza;
    private String zzb;

    public zzfup(zzfuk zzfukVar, String str) {
        this.zza = zzfukVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbhn
    public final void zza(zzbhk zzbhkVar) {
        zzfuk zzfukVar = this.zza;
        if (zzfukVar == null) {
            return;
        }
        zzfukVar.zza(zzbhkVar);
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhn
    public final void zzb(int i) {
        this.zza = null;
        this.zzb = null;
    }

    @Override // com.google.android.gms.internal.ads.zzbhn
    public final void zzc(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfuk zzfukVar = this.zza;
        if (zzfukVar == null) {
            return;
        }
        String loadAdError = zzeVar.zzb().toString();
        String str = this.zzb;
        StringBuilder sb = new StringBuilder(loadAdError.length() + 60 + String.valueOf(str).length());
        sb.append("Failed to load app open ad with error parcel: ");
        sb.append(loadAdError);
        sb.append(" for ad unit: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.zzi(sb.toString());
        ((zzfvj) zzfukVar).zza.zzI(zzeVar);
        this.zza = null;
        this.zzb = null;
    }
}
