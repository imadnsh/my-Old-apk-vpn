package com.google.android.gms.internal.ads;

import p000.AbstractC0804Lz;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzalr implements zzahv {
    public final int zza;
    public final long zzb;
    public final int zzc;

    public zzalr(int i, long j, int i2) {
        this.zza = i;
        this.zzb = j;
        this.zzc = i2;
    }

    public final String toString() {
        String zzA = zzfq.zzA(this.zza);
        int length = zzA.length();
        long j = this.zzb;
        int length2 = String.valueOf(j).length();
        int i = this.zzc;
        StringBuilder sb = new StringBuilder(MA2.m4672u(length, 29, length2, 16, String.valueOf(i).length()) + 1);
        AbstractC0804Lz.m4606w("AtomSizeTooSmall{type=", zzA, sb, ", size=");
        sb.append(j);
        sb.append(", minHeaderSize=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }
}
