package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhhe implements zzhgy {
    private zzhhe() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgc zza(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        zzhpn zza = zzhpn.zza();
        return !zza.zzf(zzhgxVar) ? new zzhou(zzhgxVar, zzhhgVar) : zza.zzg(zzhgxVar, zzhhgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgx zzb(zzhgc zzhgcVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        return zzhpn.zza().zzh(zzhgcVar, zzhhgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgz zzc(zzhgt zzhgtVar) throws GeneralSecurityException {
        return zzhpn.zza().zzk(zzhgtVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgt zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        zzhpn zza = zzhpn.zza();
        return !zza.zzi(zzhgzVar) ? new zzhov(zzhgzVar) : zza.zzj(zzhgzVar);
    }

    public /* synthetic */ zzhhe(byte[] bArr) {
    }
}
