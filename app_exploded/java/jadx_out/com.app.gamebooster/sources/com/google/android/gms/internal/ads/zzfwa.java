package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfwa extends zzcds {
    private zzcdm zza;
    private zzfuk zzb;
    private String zzc;

    public zzfwa(zzcdm zzcdmVar, zzfuk zzfukVar, String str) {
        this.zza = zzcdmVar;
        this.zzb = zzfukVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zze() {
        zzfuk zzfukVar = this.zzb;
        zzcdm zzcdmVar = this.zza;
        if (zzcdmVar == null || zzfukVar == null) {
            return;
        }
        zzfukVar.zza(zzcdmVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzf(int i) {
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.internal.ads.zzcdt
    public final void zzg(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfuk zzfukVar = this.zzb;
        if (this.zza == null || zzfukVar == null) {
            return;
        }
        String loadAdError = zzeVar.zzb().toString();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(String.valueOf(loadAdError).length() + 51 + String.valueOf(str).length());
        sb.append("Failed to load rewarded ad with error: ");
        sb.append(loadAdError);
        sb.append(", adUnitId: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.zzi(sb.toString());
        ((zzfvj) zzfukVar).zza.zzI(zzeVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
