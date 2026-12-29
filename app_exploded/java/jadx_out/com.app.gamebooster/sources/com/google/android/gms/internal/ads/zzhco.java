package com.google.android.gms.internal.ads;

import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzhco {
    private long[] zza;
    private int zzb = 0;

    public zzhco(int i) {
        this.zza = new long[i];
    }

    public final zzhco zza(long j) {
        int i = this.zzb;
        int i2 = i + 1;
        long[] jArr = this.zza;
        int length = jArr.length;
        if (i2 > length) {
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                int highestOneBit = Integer.highestOneBit(i);
                i3 = highestOneBit + highestOneBit;
            }
            if (i3 < 0) {
                i3 = Integer.MAX_VALUE;
            }
            this.zza = Arrays.copyOf(jArr, i3);
        }
        long[] jArr2 = this.zza;
        int i4 = this.zzb;
        jArr2[i4] = j;
        this.zzb = i4 + 1;
        return this;
    }

    public final zzhcp zzb() {
        zzhcp zzhcpVar;
        int i = this.zzb;
        if (i != 0) {
            return new zzhcp(this.zza, 0, i, null);
        }
        zzhcpVar = zzhcp.zza;
        return zzhcpVar;
    }
}
