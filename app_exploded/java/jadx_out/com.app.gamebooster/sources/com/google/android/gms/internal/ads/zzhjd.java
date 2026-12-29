package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import p000.AbstractC13186t92;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhjd extends zzhhp {
    private final zzhji zza;
    private final zzidz zzb;
    private final zzidx zzc;
    private final Integer zzd;

    private zzhjd(zzhji zzhjiVar, zzidz zzidzVar, zzidx zzidxVar, Integer num) {
        this.zza = zzhjiVar;
        this.zzb = zzidzVar;
        this.zzc = zzidxVar;
        this.zzd = num;
    }

    public static zzhjd zzd(zzhjh zzhjhVar, zzidz zzidzVar, Integer num) throws GeneralSecurityException {
        zzidx zzb;
        zzhjh zzhjhVar2 = zzhjh.zzc;
        if (zzhjhVar != zzhjhVar2 && num == null) {
            String zzhjhVar3 = zzhjhVar.toString();
            throw new GeneralSecurityException(GD0.m2530l("For given Variant ", zzhjhVar3, new StringBuilder(zzhjhVar3.length() + 62), " the value of idRequirement must be non-null"));
        }
        if (zzhjhVar == zzhjhVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzidzVar.zzd() != 32) {
            int zzd = zzidzVar.zzd();
            throw new GeneralSecurityException(AbstractC13186t92.m34591i(zzd, "ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ", new StringBuilder(String.valueOf(zzd).length() + 74)));
        }
        zzhji zzb2 = zzhji.zzb(zzhjhVar);
        if (zzb2.zzc() == zzhjhVar2) {
            zzb = zzhpo.zza;
        } else if (zzb2.zzc() == zzhjh.zzb) {
            zzb = zzhpo.zza(num.intValue());
        } else {
            if (zzb2.zzc() != zzhjh.zza) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzb2.zzc().toString()));
            }
            zzb = zzhpo.zzb(num.intValue());
        }
        return new zzhjd(zzb2, zzidzVar, zzb, num);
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

    public final zzhji zzf() {
        return this.zza;
    }
}
