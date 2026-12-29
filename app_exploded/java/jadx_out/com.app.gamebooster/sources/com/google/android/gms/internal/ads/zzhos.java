package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class zzhos implements zzhgd {
    final String zza;
    final Class zzb;
    final int zzc;

    public zzhos(String str, Class cls, int i, zziiq zziiqVar) {
        this.zza = str;
        this.zzb = cls;
        this.zzc = i;
    }

    public static zzhgu zze(String str, Class cls, zziiq zziiqVar) {
        return new zzhor(str, cls, zziiqVar);
    }

    public static zzhgd zzf(String str, Class cls, int i, zziiq zziiqVar) {
        return new zzhos(str, cls, i, zziiqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhgd
    public final Object zza(zzifx zzifxVar) throws GeneralSecurityException {
        return zzhpj.zza().zzd(zzhpn.zza().zzg(zzhgx.zza(this.zza, zzifxVar, zzhqi.zzc(this.zzc), zzhqi.zzd(5), null), zzhga.zza()), this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzhgd
    public final String zzb() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgd
    public final Class zzc() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzhgd
    public final zzhvg zzd(zzifx zzifxVar) throws GeneralSecurityException {
        zzhgx zzh = zzhpn.zza().zzh(zzhpd.zza().zzc(zzhpn.zza().zzj(zzhgz.zza(this.zza, zzhgw.zzd, zzifxVar)), null), zzhga.zza());
        zzhvf zzc = zzhvg.zzc();
        zzc.zza(zzh.zzb());
        zzc.zzb(zzh.zzc());
        zzc.zzc(zzhqi.zzb(zzh.zzd()));
        return (zzhvg) zzc.zzbu();
    }
}
