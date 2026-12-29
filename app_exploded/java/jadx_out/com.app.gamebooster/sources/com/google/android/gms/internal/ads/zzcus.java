package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzcus implements zzdef {
    private final zzflt zza;
    private final zzfmb zzb;
    private final zzftt zzc;
    private final zzftx zzd;

    public zzcus(zzfmb zzfmbVar, zzftx zzftxVar, zzftt zzfttVar) {
        this.zzb = zzfmbVar;
        this.zzd = zzftxVar;
        this.zzc = zzfttVar;
        this.zza = zzfmbVar.zzb.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zzd.zza(this.zzc.zza(this.zzb, null, false, "", "", this.zza.zza, null, null), null);
    }
}
