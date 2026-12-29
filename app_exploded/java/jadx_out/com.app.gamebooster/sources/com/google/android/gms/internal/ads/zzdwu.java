package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdwu implements zzbrm {
    private final zzdfj zza;
    private final zzcdf zzb;
    private final String zzc;
    private final String zzd;

    public zzdwu(zzdfj zzdfjVar, zzflq zzflqVar) {
        this.zza = zzdfjVar;
        this.zzb = zzflqVar.zzl;
        this.zzc = zzflqVar.zzj;
        this.zzd = zzflqVar.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zza() {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zzb(zzcdf zzcdfVar) {
        int i;
        String str;
        zzcdf zzcdfVar2 = this.zzb;
        if (zzcdfVar2 != null) {
            zzcdfVar = zzcdfVar2;
        }
        if (zzcdfVar != null) {
            str = zzcdfVar.zza;
            i = zzcdfVar.zzb;
        } else {
            i = 1;
            str = "";
        }
        this.zza.zze(new zzccq(str, i), this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zzc() {
        this.zza.zzf();
    }
}
