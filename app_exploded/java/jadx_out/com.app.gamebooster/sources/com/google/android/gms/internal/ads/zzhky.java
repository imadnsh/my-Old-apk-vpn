package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC13186t92;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhky extends zzhhp {
    private final zzhle zza;
    private final zzidz zzb;
    private final zzidx zzc;
    private final Integer zzd;

    private zzhky(zzhle zzhleVar, zzidz zzidzVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhleVar;
        this.zzb = zzidzVar;
        this.zzc = zzidxVar;
        this.zzd = num;
    }

    public static zzhky zzd(zzhld zzhldVar, zzidz zzidzVar, Integer num) throws GeneralSecurityException {
        zzidx zzb;
        zzhld zzhldVar2 = zzhld.zzc;
        if (zzhldVar != zzhldVar2 && num == null) {
            String zzhldVar3 = zzhldVar.toString();
            throw new GeneralSecurityException(GD0.m2530l("For given Variant ", zzhldVar3, new StringBuilder(zzhldVar3.length() + 62), " the value of idRequirement must be non-null"));
        }
        if (zzhldVar == zzhldVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzidzVar.zzd() != 32) {
            int zzd = zzidzVar.zzd();
            throw new GeneralSecurityException(AbstractC13186t92.m34591i(zzd, "XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(zzd).length() + 75)));
        }
        zzhle zzb2 = zzhle.zzb(zzhldVar);
        if (zzb2.zzc() == zzhldVar2) {
            zzb = zzhpo.zza;
        } else if (zzb2.zzc() == zzhld.zzb) {
            zzb = zzhpo.zza(num.intValue());
        } else {
            if (zzb2.zzc() != zzhld.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzb2.zzc().toString()));
            }
            zzb = zzhpo.zzb(num.intValue());
        }
        return new zzhky(zzb2, zzidzVar, zzb, num);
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

    public final zzhle zzf() {
        return this.zza;
    }
}
