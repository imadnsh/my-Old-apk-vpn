package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfuu extends com.google.android.gms.ads.internal.client.zzbj {
    private com.google.android.gms.ads.internal.client.zzbu zza;
    private zzfuk zzb;
    private String zzc;

    public zzfuu(com.google.android.gms.ads.internal.client.zzbu zzbuVar, zzfuk zzfukVar, String str) {
        this.zza = zzbuVar;
        this.zzb = zzfukVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zza() {
        zzfuk zzfukVar = this.zzb;
        com.google.android.gms.ads.internal.client.zzbu zzbuVar = this.zza;
        if (zzbuVar == null || zzfukVar == null) {
            return;
        }
        zzfukVar.zza(zzbuVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbk
    public final void zzb(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfuk zzfukVar = this.zzb;
        if (this.zza == null || zzfukVar == null) {
            return;
        }
        String loadAdError = zzeVar.zzb().toString();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(loadAdError.length() + 57 + String.valueOf(str).length());
        sb.append("Failed to load interstitial ad with error: ");
        sb.append(loadAdError);
        sb.append(" for ad unit: ");
        sb.append(str);
        com.google.android.gms.ads.internal.util.client.zzo.zzi(sb.toString());
        ((zzfvj) zzfukVar).zza.zzI(zzeVar);
        this.zza = null;
        this.zzb = null;
        this.zzc = null;
    }
}
