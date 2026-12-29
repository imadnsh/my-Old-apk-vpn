package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqm implements zzfig {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    private final Context zzg;
    private final com.google.android.gms.ads.internal.client.zzr zzh;
    private final String zzi;
    private final zzcqc zzj;

    public zzcqm(zzcqc zzcqcVar, Context context, String str, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        this.zzj = zzcqcVar;
        this.zzg = context;
        this.zzh = zzrVar;
        this.zzi = str;
        zzipf zza = zzipg.zza(context);
        this.zza = zza;
        zzipf zza2 = zzipg.zza(zzrVar);
        this.zzb = zza2;
        zzipo zza3 = zzipe.zza(zzeuo.zza(zzcqcVar.zzp));
        this.zzc = zza3;
        zzipo zza4 = zzipe.zza(zzeut.zza());
        this.zzd = zza4;
        zzipo zza5 = zzipe.zza(zzdjk.zza());
        this.zze = zza5;
        this.zzf = zzipe.zza(zzfie.zza(zza, zzcqcVar.zza, zza2, zzcqcVar.zzaf, zza3, zza4, zzfml.zza(), zza5));
    }

    @Override // com.google.android.gms.internal.ads.zzfig
    public final zzetr zza() {
        zzfid zzfidVar = (zzfid) this.zzf.zzb();
        zzeun zzeunVar = (zzeun) this.zzc.zzb();
        zzcqc zzcqcVar = this.zzj;
        zzipo zzipoVar = zzcqcVar.zzp;
        return new zzetr(this.zzg, this.zzh, this.zzi, zzfidVar, zzeunVar, zzcpn.zzd(zzcqcVar.zzI()), (zzeaw) zzipoVar.zzb());
    }
}
