package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxv extends zziad {
    private final zzhyb zza;
    private final zzidz zzb;

    private zzhxv(zzhyb zzhybVar, zzidz zzidzVar) {
        this.zza = zzhybVar;
        this.zzb = zzidzVar;
    }

    public static zzhxv zzc(zzhyb zzhybVar, zzidz zzidzVar) throws GeneralSecurityException {
        if (zzidzVar.zzd() != 32) {
            int zzd = zzidzVar.zzd();
            throw new GeneralSecurityException(AbstractC13186t92.m34591i(zzd, "Ed25519 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(zzd).length() + 65)));
        }
        if (Arrays.equals(zzhybVar.zzd().zzc(), zzhny.zza(zzhny.zzb(zzidzVar.zzc(zzhga.zza()))))) {
            return new zzhxv(zzhybVar, zzidzVar);
        }
        throw new GeneralSecurityException("Ed25519 keys mismatch");
    }

    @Override // com.google.android.gms.internal.ads.zziad, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza.zzf();
    }

    public final zzhxu zzd() {
        return this.zza.zzf();
    }

    public final zzhyb zze() {
        return this.zza;
    }

    public final zzidz zzf() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zziad
    public final /* synthetic */ zziae zzg() {
        return this.zza;
    }
}
