package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqh implements zzfgs {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    private final zzcqc zzg;

    public zzcqh(zzcqc zzcqcVar, Context context, String str) {
        this.zzg = zzcqcVar;
        zzipf zza = zzipg.zza(context);
        this.zza = zza;
        zzipf zza2 = zzipg.zza(str);
        this.zzb = zza2;
        zzipo zzipoVar = zzcqcVar.zzbz;
        zzfjj zzc = zzfjj.zzc(zza, zzipoVar, zzcqcVar.zzbA);
        this.zzc = zzc;
        zzipo zza3 = zzipe.zza(zzfhq.zza(zzipoVar));
        this.zzd = zza3;
        zzipo zzipoVar2 = zzcqcVar.zza;
        zzipo zzipoVar3 = zzcqcVar.zzaf;
        zzfml zza4 = zzfml.zza();
        zzipo zzipoVar4 = zzcqcVar.zzi;
        zzipo zza5 = zzipe.zza(zzfhs.zza(zza, zzipoVar2, zzipoVar3, zzc, zza3, zza4, zzipoVar4));
        this.zze = zza5;
        this.zzf = zzipe.zza(zzfhy.zza(zzipoVar3, zza, zza2, zza5, zza3, zzipoVar4, zzcqcVar.zzp));
    }

    @Override // com.google.android.gms.internal.ads.zzfgs
    public final zzfhx zza() {
        return (zzfhx) this.zzf.zzb();
    }
}
