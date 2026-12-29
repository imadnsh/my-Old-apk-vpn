package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcrd implements zzflk {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    final zzipo zzg;
    final zzipo zzh;
    private final zzcqc zzi;

    public zzcrd(zzcqc zzcqcVar, Context context, String str) {
        this.zzi = zzcqcVar;
        zzipf zza = zzipg.zza(context);
        this.zza = zza;
        zzipo zzipoVar = zzcqcVar.zzbz;
        zzfjk zzc = zzfjk.zzc(zza, zzipoVar, zzcqcVar.zzbA);
        this.zzb = zzc;
        zzipo zza2 = zzipe.zza(zzfkv.zza(zzipoVar));
        this.zzc = zza2;
        zzipo zza3 = zzipe.zza(zzfmh.zza());
        this.zzd = zza3;
        zzipo zza4 = zzipe.zza(zzfle.zza(zza, zzcqcVar.zza, zzcqcVar.zzaf, zzc, zza2, zzfml.zza(), zza3));
        this.zze = zza4;
        this.zzf = zzipe.zza(zzflo.zza(zza4, zza2, zza3));
        zzipf zzc2 = zzipg.zzc(str);
        this.zzg = zzc2;
        this.zzh = zzipe.zza(zzfli.zza(zzc2, zza4, zza, zza2, zza3, zzcqcVar.zzi, zzcqcVar.zzai, zzcqcVar.zzp));
    }

    @Override // com.google.android.gms.internal.ads.zzflk
    public final zzfln zza() {
        return (zzfln) this.zzf.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzflk
    public final zzflh zzb() {
        return (zzflh) this.zzh.zzb();
    }
}
