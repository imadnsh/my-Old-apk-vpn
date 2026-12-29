package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.AbstractC0804Lz;
import p000.AbstractC8432xM;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhit extends zzhhq {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzhis zzd;

    public /* synthetic */ zzhit(int i, int i2, int i3, zzhis zzhisVar, byte[] bArr) {
        this.zza = i;
        this.zzd = zzhisVar;
    }

    public static zzhir zzb() {
        return new zzhir(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhit)) {
            return false;
        }
        zzhit zzhitVar = (zzhit) obj;
        return zzhitVar.zza == this.zza && zzhitVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Objects.hash(zzhit.class, Integer.valueOf(this.zza), 12, 16, this.zzd);
    }

    public final String toString() {
        String valueOf = String.valueOf(this.zzd);
        int length = valueOf.length();
        int length2 = String.valueOf(12).length();
        int length3 = String.valueOf(16).length();
        int i = this.zza;
        StringBuilder sb = new StringBuilder(AbstractC0804Lz.m4608y(MA2.m4672u(length, 30, length2, 10, length3), 15, String.valueOf(i).length(), 10));
        AbstractC8432xM.m35733s(i, "AesGcm Parameters (variant: ", valueOf, ", 12-byte IV, 16-byte tag, and ", sb);
        sb.append("-byte key)");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhgt
    public final boolean zza() {
        return this.zzd != zzhis.zzc;
    }

    public final int zzc() {
        return this.zza;
    }

    public final zzhis zzd() {
        return this.zzd;
    }
}
