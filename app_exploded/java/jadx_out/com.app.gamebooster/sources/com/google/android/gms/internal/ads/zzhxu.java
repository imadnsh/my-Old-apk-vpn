package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxu extends zziac {
    private final zzhxt zza;

    private zzhxu(zzhxt zzhxtVar) {
        this.zza = zzhxtVar;
    }

    public static zzhxu zzb(zzhxt zzhxtVar) {
        return new zzhxu(zzhxtVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhxu) && ((zzhxu) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhxu.class, this.zza);
    }

    public final String toString() {
        String zzhxtVar = this.zza.toString();
        return GD0.m2530l("Ed25519 Parameters (variant: ", zzhxtVar, new StringBuilder(zzhxtVar.length() + 30), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zza != zzhxt.zzd;
    }

    public final zzhxt zzc() {
        return this.zza;
    }
}
