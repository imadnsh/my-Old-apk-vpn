package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.math.RoundingMode;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzall {
    public static int zza(long j, long j2) {
        if (j <= 0 || j2 <= 0) {
            return C1848C.RATE_UNSET_INT;
        }
        long zzw = zzfq.zzw(j, 8000000L, j2, RoundingMode.HALF_UP);
        return (zzw <= 0 || zzw > 2147483647L) ? C1848C.RATE_UNSET_INT : (int) zzw;
    }
}
