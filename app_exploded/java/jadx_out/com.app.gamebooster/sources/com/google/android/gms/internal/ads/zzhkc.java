package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC8323vk;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhkc extends zzhhq {
    private final zzhkb zza;
    private final String zzb;
    private final zzhka zzc;
    private final zzhhq zzd;

    public /* synthetic */ zzhkc(zzhkb zzhkbVar, String str, zzhka zzhkaVar, zzhhq zzhhqVar, byte[] bArr) {
        this.zza = zzhkbVar;
        this.zzb = str;
        this.zzc = zzhkaVar;
        this.zzd = zzhhqVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhkc)) {
            return false;
        }
        zzhkc zzhkcVar = (zzhkc) obj;
        return zzhkcVar.zzc.equals(this.zzc) && zzhkcVar.zzd.equals(this.zzd) && zzhkcVar.zzb.equals(this.zzb) && zzhkcVar.zza.equals(this.zza);
    }

    public final int hashCode() {
        return Objects.hash(zzhkc.class, this.zzb, this.zzc, this.zzd, this.zza);
    }

    public final String toString() {
        zzhkb zzhkbVar = this.zza;
        zzhhq zzhhqVar = this.zzd;
        String valueOf = String.valueOf(this.zzc);
        String valueOf2 = String.valueOf(zzhhqVar);
        String valueOf3 = String.valueOf(zzhkbVar);
        String str = this.zzb;
        int length = String.valueOf(str).length();
        int length2 = valueOf.length();
        StringBuilder sb = new StringBuilder(length + 64 + length2 + 27 + valueOf2.length() + 11 + valueOf3.length() + 1);
        AbstractC8323vk.m35210u(sb, "LegacyKmsEnvelopeAead Parameters (kekUri: ", str, ", dekParsingStrategy: ", valueOf);
        AbstractC8323vk.m35210u(sb, ", dekParametersForNewKeys: ", valueOf2, ", variant: ", valueOf3);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zza != zzhkb.zzb;
    }

    public final String zzb() {
        return this.zzb;
    }

    public final zzhkb zzc() {
        return this.zza;
    }

    public final zzhhq zzd() {
        return this.zzd;
    }
}
