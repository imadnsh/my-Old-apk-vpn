package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.PlaybackException;
import java.math.RoundingMode;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzud implements zztt {
    public zzud(zzuc zzucVar) {
    }

    public static final int zza(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        if (i3 == 0) {
            return zzhcr.zza(((i5 * 500000) * i4) / C1848C.MICROS_PER_SECOND);
        }
        if (i3 == 1) {
            return zzhcr.zza((zzb(i2) * 50000000) / C1848C.MICROS_PER_SECOND);
        }
        if (i2 == 5) {
            i7 = 500000;
        } else if (i2 == 8) {
            i7 = PlaybackException.CUSTOM_ERROR_CODE_BASE;
            i2 = 8;
        } else {
            i7 = 250000;
        }
        return zzhcr.zza((i7 * (i6 != -1 ? zzhcj.zzb(i6, 8, RoundingMode.CEILING) : zzb(i2))) / C1848C.MICROS_PER_SECOND);
    }

    private static int zzb(int i) {
        int zzf = zzags.zzf(i);
        zzgvz.zzh(zzf != -2147483647);
        return zzf;
    }
}
