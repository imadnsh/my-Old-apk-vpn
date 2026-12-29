package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhxk extends zziac {
    private final zzhxi zza;
    private final zzhxg zzb;
    private final zzhxh zzc;
    private final zzhxj zzd;

    public /* synthetic */ zzhxk(zzhxi zzhxiVar, zzhxg zzhxgVar, zzhxh zzhxhVar, zzhxj zzhxjVar, byte[] bArr) {
        this.zza = zzhxiVar;
        this.zzb = zzhxgVar;
        this.zzc = zzhxhVar;
        this.zzd = zzhxjVar;
    }

    public static zzhxf zzb() {
        return new zzhxf(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhxk)) {
            return false;
        }
        zzhxk zzhxkVar = (zzhxk) obj;
        return zzhxkVar.zza == this.zza && zzhxkVar.zzb == this.zzb && zzhxkVar.zzc == this.zzc && zzhxkVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhxk.class, this.zza, this.zzb, this.zzc, this.zzd);
    }

    public final String toString() {
        String zzhxjVar = this.zzd.toString();
        int length = zzhxjVar.length();
        String zzhxhVar = this.zzc.toString();
        int length2 = zzhxhVar.length();
        String zzhxiVar = this.zza.toString();
        int length3 = zzhxiVar.length();
        String zzhxgVar = this.zzb.toString();
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 12 + length3 + 9 + zzhxgVar.length() + 1);
        AbstractC8323vk.m35210u(sb, "ECDSA Parameters (variant: ", zzhxjVar, ", hashType: ", zzhxhVar);
        AbstractC8323vk.m35210u(sb, ", encoding: ", zzhxiVar, ", curve: ", zzhxgVar);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhxj.zzd;
    }

    public final zzhxi zzc() {
        return this.zza;
    }

    public final zzhxg zzd() {
        return this.zzb;
    }

    public final zzhxh zze() {
        return this.zzc;
    }

    public final zzhxj zzf() {
        return this.zzd;
    }
}
