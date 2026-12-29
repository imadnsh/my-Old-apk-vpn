package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhsu extends zzhsx {
    private final zzhsv zza;
    private final zzidz zzb;

    private zzhsu(zzhsv zzhsvVar, zzidz zzidzVar) {
        this.zza = zzhsvVar;
        this.zzb = zzidzVar;
    }

    public static zzhsu zzc(zzhsv zzhsvVar, zzidz zzidzVar) throws GeneralSecurityException {
        if (zzhsvVar.zzc() == zzidzVar.zzd()) {
            return new zzhsu(zzhsvVar, zzidzVar);
        }
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.android.gms.internal.ads.zzhsx, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return null;
    }

    public final zzidz zzd() {
        return this.zzb;
    }
}
