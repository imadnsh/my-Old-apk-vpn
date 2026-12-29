package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcqz implements zzeiu {
    final zzipo zza;
    final zzipo zzb;
    private final zzcqc zzc;
    private final zzcqz zzd = this;

    public zzcqz(zzcqc zzcqcVar, Context context) {
        this.zzc = zzcqcVar;
        zzekc zzc = zzekc.zzc(zzcqcVar.zzaH);
        this.zza = zzc;
        this.zzb = zzeju.zza(zzcqcVar.zzf, zzfpl.zza(), zzcpw.zza, zzcqcVar.zzaG, zzc, zzcqcVar.zzaI, zzcpt.zza, zzcqcVar.zzG, zzcqcVar.zzF);
    }

    @Override // com.google.android.gms.internal.ads.zzeiu
    public final zzeiy zza() {
        zzcqc zzcqcVar = this.zzc;
        zzipo zzipoVar = zzcqcVar.zzp;
        zzcoq zzI = zzcqcVar.zzI();
        return zzeiz.zza(zzcox.zzd(zzcqcVar.zzI()), zzfpr.zzc(), zzfpl.zzc(), zzipe.zzc(this.zzb), zzcpn.zzd(zzI), this, (zzeaw) zzipoVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzeiu
    public final zzeja zzb() {
        return new zzcra(this.zzc, this.zzd, null);
    }
}
