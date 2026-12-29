package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqs implements zzeco {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    private final Context zze;
    private final zzbru zzf;
    private final zzcqc zzg;
    private final zzcqs zzh = this;

    public zzcqs(zzcqc zzcqcVar, Context context, zzbru zzbruVar) {
        this.zzg = zzcqcVar;
        this.zze = context;
        this.zzf = zzbruVar;
        zzipf zza = zzipg.zza(this);
        this.zza = zza;
        zzipf zza2 = zzipg.zza(zzbruVar);
        this.zzb = zza2;
        zzeck zzc = zzeck.zzc(zza2);
        this.zzc = zzc;
        this.zzd = zzipe.zza(zzecm.zza(zza, zzc));
    }

    public final zzecj zza() {
        return zzeck.zzd(this.zzf);
    }

    @Override // com.google.android.gms.internal.ads.zzeco
    public final zzecl zzb() {
        return (zzecl) this.zzd.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzeco
    public final zzecg zzc() {
        return new zzcqp(this.zzg, this.zzh, null);
    }

    public final /* synthetic */ Context zzd() {
        return this.zze;
    }
}
