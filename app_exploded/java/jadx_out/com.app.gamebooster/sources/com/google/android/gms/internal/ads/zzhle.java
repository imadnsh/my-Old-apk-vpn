package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhle extends zzhhq {
    private final zzhld zza;

    private zzhle(zzhld zzhldVar) {
        this.zza = zzhldVar;
    }

    public static zzhle zzb(zzhld zzhldVar) {
        return new zzhle(zzhldVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhle) && ((zzhle) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhle.class, this.zza);
    }

    public final String toString() {
        String zzhldVar = this.zza.toString();
        return GD0.m2530l("XChaCha20Poly1305 Parameters (variant: ", zzhldVar, new StringBuilder(zzhldVar.length() + 40), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zza != zzhld.zzc;
    }

    public final zzhld zzc() {
        return this.zza;
    }
}
