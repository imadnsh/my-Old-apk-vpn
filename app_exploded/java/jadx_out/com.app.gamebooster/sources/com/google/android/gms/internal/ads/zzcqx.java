package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqx implements zzfjw {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    final zzipo zzg;
    private final zzcqc zzh;

    public zzcqx(zzcqc zzcqcVar, Context context, String str, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        this.zzh = zzcqcVar;
        zzipf zza = zzipg.zza(context);
        this.zza = zza;
        zzipf zza2 = zzipg.zza(zzrVar);
        this.zzb = zza2;
        zzipf zza3 = zzipg.zza(str);
        this.zzc = zza3;
        zzipo zzipoVar = zzcqcVar.zzp;
        zzipo zza4 = zzipe.zza(zzeuo.zza(zzipoVar));
        this.zzd = zza4;
        zzipo zza5 = zzipe.zza(zzfkv.zza(zzcqcVar.zzbz));
        this.zze = zza5;
        zzipo zza6 = zzipe.zza(zzfju.zza(zza, zzcqcVar.zza, zzcqcVar.zzaf, zza4, zza5, zzfml.zza()));
        this.zzf = zza6;
        this.zzg = zzipe.zza(zzeuw.zza(zza, zza2, zza3, zza6, zza4, zza5, zzcqcVar.zzi, zzcqcVar.zzai, zzipoVar));
    }

    @Override // com.google.android.gms.internal.ads.zzfjw
    public final zzeuv zza() {
        return (zzeuv) this.zzg.zzb();
    }
}
