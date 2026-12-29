package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzdwd {
    private final zzdea zza;
    private final zzdfj zzb;
    private final zzdfw zzc;
    private final zzdgn zzd;
    private final zzdjg zze;
    private final zzflq zzf;
    private final zzflt zzg;
    private final zzcuo zzh;

    public zzdwd(zzdea zzdeaVar, zzdfj zzdfjVar, zzdfw zzdfwVar, zzdgn zzdgnVar, zzdjg zzdjgVar, zzflq zzflqVar, zzflt zzfltVar, zzcuo zzcuoVar) {
        this.zza = zzdeaVar;
        this.zzb = zzdfjVar;
        this.zzc = zzdfwVar;
        this.zzd = zzdgnVar;
        this.zze = zzdjgVar;
        this.zzf = zzflqVar;
        this.zzg = zzfltVar;
        this.zzh = zzcuoVar;
    }

    public final void zza(zzdwi zzdwiVar) {
        final zzdfj zzdfjVar = this.zzb;
        zzdvw zzk = zzdwiVar.zzk();
        Objects.requireNonNull(zzdfjVar);
        zzk.zzm(this.zza, this.zzc, this.zzd, this.zze, new com.google.android.gms.ads.internal.overlay.zzad() { // from class: com.google.android.gms.internal.ads.zzdwc
            @Override // com.google.android.gms.ads.internal.overlay.zzad
            public final /* synthetic */ void zzl() {
                zzdfj.this.zzb();
            }
        });
        zzdwiVar.zzg(this.zzf, this.zzg, this.zzh);
    }
}
