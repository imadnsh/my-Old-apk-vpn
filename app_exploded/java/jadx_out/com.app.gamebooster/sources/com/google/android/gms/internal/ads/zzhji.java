package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhji extends zzhhq {
    private final zzhjh zza;

    private zzhji(zzhjh zzhjhVar) {
        this.zza = zzhjhVar;
    }

    public static zzhji zzb(zzhjh zzhjhVar) {
        return new zzhji(zzhjhVar);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zzhji) && ((zzhji) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Objects.hash(zzhji.class, this.zza);
    }

    public final String toString() {
        String zzhjhVar = this.zza.toString();
        return GD0.m2530l("ChaCha20Poly1305 Parameters (variant: ", zzhjhVar, new StringBuilder(zzhjhVar.length() + 39), ")");
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zza != zzhjh.zzc;
    }

    public final zzhjh zzc() {
        return this.zza;
    }
}
