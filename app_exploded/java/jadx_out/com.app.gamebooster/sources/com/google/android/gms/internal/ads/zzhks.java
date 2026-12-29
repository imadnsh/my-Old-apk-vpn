package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC13186t92;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhks extends zzhhp {
    private final zzhkx zza;
    private final zzidz zzb;
    private final zzidx zzc;
    private final Integer zzd;

    private zzhks(zzhkx zzhkxVar, zzidz zzidzVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhkxVar;
        this.zzb = zzidzVar;
        this.zzc = zzidxVar;
        this.zzd = num;
    }

    public static zzhks zzd(zzhkx zzhkxVar, zzidz zzidzVar, Integer num) throws GeneralSecurityException {
        zzidx zzb;
        zzhkw zzc = zzhkxVar.zzc();
        zzhkw zzhkwVar = zzhkw.zzb;
        if (zzc != zzhkwVar && num == null) {
            String zzhkwVar2 = zzhkxVar.zzc().toString();
            throw new GeneralSecurityException(GD0.m2530l("For given Variant ", zzhkwVar2, new StringBuilder(zzhkwVar2.length() + 62), " the value of idRequirement must be non-null"));
        }
        if (zzhkxVar.zzc() == zzhkwVar && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzidzVar.zzd() != 32) {
            int zzd = zzidzVar.zzd();
            throw new GeneralSecurityException(AbstractC13186t92.m34591i(zzd, "XAesGcmKey key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(zzd).length() + 68)));
        }
        if (zzhkxVar.zzc() == zzhkwVar) {
            zzb = zzhpo.zza;
        } else {
            if (zzhkxVar.zzc() != zzhkw.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzhkxVar.zzc().toString()));
            }
            zzb = zzhpo.zzb(num.intValue());
        }
        return new zzhks(zzhkxVar, zzidzVar, zzb, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhhp, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzhhp
    public final zzidx zzc() {
        return this.zzc;
    }

    public final zzidz zze() {
        return this.zzb;
    }

    public final zzhkx zzf() {
        return this.zza;
    }
}
