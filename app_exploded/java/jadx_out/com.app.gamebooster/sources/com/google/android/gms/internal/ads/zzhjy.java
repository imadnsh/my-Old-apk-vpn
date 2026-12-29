package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhjy extends zzhhp {
    private final zzhkc zza;
    private final zzidx zzb;
    private final Integer zzc;

    private zzhjy(zzhkc zzhkcVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhkcVar;
        this.zzb = zzidxVar;
        this.zzc = num;
    }

    public static zzhjy zzd(zzhkc zzhkcVar, Integer num) throws GeneralSecurityException {
        zzidx zzb;
        if (zzhkcVar.zzc() == zzhkb.zzb) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            zzb = zzhpo.zza;
        } else {
            if (zzhkcVar.zzc() != zzhkb.zza) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(zzhkcVar.zzc())));
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            zzb = zzhpo.zzb(num.intValue());
        }
        return new zzhjy(zzhkcVar, zzb, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhhp, com.google.android.gms.internal.ads.zzhgc
    public final /* synthetic */ zzhgt zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzhgc
    public final Integer zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzhhp
    public final zzidx zzc() {
        return this.zzb;
    }

    public final zzhkc zze() {
        return this.zza;
    }
}
