package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdwn {
    private final zzdea zza;
    private final zzdfj zzb;
    private final zzdfw zzc;
    private final zzdgn zzd;
    private final zzdjg zze;
    private final zzdmh zzf;
    private final zzeaw zzg;
    private final zzftx zzh;
    private final zzelr zzi;
    private final zzcuo zzj;

    public zzdwn(zzdea zzdeaVar, zzdfj zzdfjVar, zzdfw zzdfwVar, zzdgn zzdgnVar, zzdjg zzdjgVar, zzdmh zzdmhVar, zzeaw zzeawVar, zzftx zzftxVar, zzelr zzelrVar, zzcuo zzcuoVar) {
        this.zza = zzdeaVar;
        this.zzb = zzdfjVar;
        this.zzc = zzdfwVar;
        this.zzd = zzdgnVar;
        this.zze = zzdjgVar;
        this.zzf = zzdmhVar;
        this.zzg = zzeawVar;
        this.zzh = zzftxVar;
        this.zzi = zzelrVar;
        this.zzj = zzcuoVar;
    }

    public final void zza(zzdwo zzdwoVar, zzcly zzclyVar) {
        zzdwl zzb = zzdwoVar.zzb();
        final zzdfj zzdfjVar = this.zzb;
        Objects.requireNonNull(zzdfjVar);
        zzb.zzn(this.zza, this.zzc, this.zzd, this.zze, new com.google.android.gms.ads.internal.overlay.zzad() { // from class: com.google.android.gms.internal.ads.zzdwm
            @Override // com.google.android.gms.ads.internal.overlay.zzad
            public final /* synthetic */ void zzl() {
                zzdfj.this.zzb();
            }
        }, this.zzf);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlU)).booleanValue() || zzclyVar == null || zzclyVar.zzP() == null) {
            return;
        }
        zzcnx zzP = zzclyVar.zzP();
        zzcuo zzcuoVar = this.zzj;
        zzelr zzelrVar = this.zzi;
        zzP.zzd(zzcuoVar, zzelrVar, this.zzh);
        zzP.zze(zzcuoVar, zzelrVar, this.zzg);
    }
}
