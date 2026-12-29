package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final /* synthetic */ class zzhhm implements zzhqg {
    static final /* synthetic */ zzhhm zza = new zzhhm();

    private /* synthetic */ zzhhm() {
    }

    @Override // com.google.android.gms.internal.ads.zzhqg
    public final /* synthetic */ Object zza(zzhgl zzhglVar) {
        zzhgc zza2 = zzhglVar.zza();
        if (zza2 instanceof zzhhu) {
            return zzics.zzb((zzhhu) zza2);
        }
        if (zza2 instanceof zzhim) {
            return zzicf.zzb((zzhim) zza2);
        }
        if (zza2 instanceof zzhiv) {
            return zzhnj.zzb((zzhiv) zza2);
        }
        if (zza2 instanceof zzhie) {
            return zzice.zzb((zzhie) zza2);
        }
        if (zza2 instanceof zzhjd) {
            zzhjd zzhjdVar = (zzhjd) zza2;
            return zzhmd.zzd() ? zzhmd.zzb(zzhjdVar) : zzick.zzb(zzhjdVar);
        }
        if (zza2 instanceof zzhky) {
            zzhky zzhkyVar = (zzhky) zza2;
            return zzhmd.zzd() ? zzhnb.zzb(zzhkyVar) : zzidw.zzb(zzhkyVar);
        }
        if (zza2 instanceof zzhks) {
            return zzhmv.zzb((zzhks) zza2);
        }
        throw new GeneralSecurityException("Unknown key class: ".concat(String.valueOf(zza2.getClass())));
    }
}
