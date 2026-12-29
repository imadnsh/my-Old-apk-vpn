package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC13186t92;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhyb extends zziae {
    private final zzhxu zza;
    private final zzidx zzb;
    private final zzidx zzc;
    private final Integer zzd;

    private zzhyb(zzhxu zzhxuVar, zzidx zzidxVar, zzidx zzidxVar2, Integer num) {
        this.zza = zzhxuVar;
        this.zzb = zzidxVar;
        this.zzc = zzidxVar2;
        this.zzd = num;
    }

    public static zzhyb zzc(zzhxt zzhxtVar, zzidx zzidxVar, Integer num) throws GeneralSecurityException {
        zzidx zza;
        zzhxu zzb = zzhxu.zzb(zzhxtVar);
        zzhxt zzhxtVar2 = zzhxt.zzd;
        if (!zzhxtVar.equals(zzhxtVar2) && num == null) {
            String zzhxtVar3 = zzhxtVar.toString();
            throw new GeneralSecurityException(GD0.m2530l("For given Variant ", zzhxtVar3, new StringBuilder(zzhxtVar3.length() + 62), " the value of idRequirement must be non-null"));
        }
        if (zzhxtVar.equals(zzhxtVar2) && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzidxVar.zzd() != 32) {
            int zzd = zzidxVar.zzd();
            throw new GeneralSecurityException(AbstractC13186t92.m34591i(zzd, "Ed25519 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(zzd).length() + 65)));
        }
        if (zzb.zzc() == zzhxtVar2) {
            zza = zzhpo.zza;
        } else if (zzb.zzc() == zzhxt.zzb || zzb.zzc() == zzhxt.zzc) {
            zza = zzhpo.zza(num.intValue());
        } else {
            if (zzb.zzc() != zzhxt.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzb.zzc().toString()));
            }
            zza = zzhpo.zzb(num.intValue());
        }
        return new zzhyb(zzb, zzidxVar, zza, num);
    }

    @Override // com.google.android.gms.internal.ads.zziae, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return this.zzd;
    }

    public final zzidx zzd() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zziae
    public final zzidx zze() {
        return this.zzc;
    }

    public final zzhxu zzf() {
        return this.zza;
    }
}
