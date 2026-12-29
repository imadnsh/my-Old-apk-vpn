package com.google.android.gms.internal.ads;

import com.ironsource.mediationsdk.logger.IronSourceError;
import p000.AbstractC0804Lz;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzgh implements zzao {
    public final long zza;
    public final long zzb;
    public final long zzc;

    public zzgh(long j, long j2, long j3) {
        this.zza = j;
        this.zzb = j2;
        this.zzc = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzgh)) {
            return false;
        }
        zzgh zzghVar = (zzgh) obj;
        return this.zza == zzghVar.zza && this.zzb == zzghVar.zzb && this.zzc == zzghVar.zzc;
    }

    public final int hashCode() {
        int hashCode = Long.hashCode(this.zza) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE;
        return Long.hashCode(this.zzc) + ((Long.hashCode(this.zzb) + (hashCode * 31)) * 31);
    }

    public final String toString() {
        long j = this.zza;
        int length = String.valueOf(j).length();
        long j2 = this.zzb;
        int length2 = String.valueOf(j2).length();
        long j3 = this.zzc;
        StringBuilder sb = new StringBuilder(length + 48 + length2 + 12 + String.valueOf(j3).length());
        AbstractC0804Lz.m4607x(sb, "Mp4Timestamp: creation time=", j, ", modification time=");
        sb.append(j2);
        return MA2.m4661j(j3, ", timescale=", sb);
    }
}
