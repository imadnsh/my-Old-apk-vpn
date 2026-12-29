package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhye extends zziac {
    private final zzhyc zza;
    private final zzhyd zzb;

    private zzhye(zzhyc zzhycVar, zzhyd zzhydVar) {
        this.zza = zzhycVar;
        this.zzb = zzhydVar;
    }

    public static zzhye zzb(zzhyc zzhycVar, zzhyd zzhydVar) {
        return new zzhye(zzhycVar, zzhydVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhye)) {
            return false;
        }
        zzhye zzhyeVar = (zzhye) obj;
        return zzhyeVar.zza == this.zza && zzhyeVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Objects.hash(zzhye.class, this.zza, this.zzb);
    }

    public final String toString() {
        String zzhycVar = this.zza.toString();
        int length = zzhycVar.length();
        String zzhydVar = this.zzb.toString();
        StringBuilder sb = new StringBuilder(length + 47 + zzhydVar.length() + 1);
        AbstractC8323vk.m35210u(sb, "ML-DSA Parameters (ML-DSA instance: ", zzhycVar, ", variant: ", zzhydVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzb != zzhyd.zzb;
    }
}
