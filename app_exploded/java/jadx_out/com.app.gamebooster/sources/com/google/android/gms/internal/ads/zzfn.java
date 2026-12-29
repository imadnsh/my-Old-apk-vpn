package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.util.TimestampAdjuster;
import java.math.RoundingMode;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzfn {
    private long zza;
    private long zzb;
    private long zzc;
    private final ThreadLocal zzd = new ThreadLocal();

    public zzfn(long j) {
        zzd(0L);
    }

    public static long zzi(long j) {
        return zzfq.zzw(j, C1848C.MICROS_PER_SECOND, 90000L, RoundingMode.DOWN);
    }

    public static long zzj(long j) {
        return zzfq.zzw(j, 90000L, C1848C.MICROS_PER_SECOND, RoundingMode.DOWN);
    }

    public final synchronized long zza() {
        long j = this.zza;
        return (j == Long.MAX_VALUE || j == TimestampAdjuster.MODE_SHARED) ? C1848C.TIME_UNSET : j;
    }

    public final synchronized long zzb() {
        long j;
        try {
            j = this.zzc;
        } catch (Throwable th) {
            throw th;
        }
        return j != C1848C.TIME_UNSET ? j + this.zzb : zza();
    }

    public final synchronized long zzc() {
        return this.zzb;
    }

    public final synchronized void zzd(long j) {
        this.zza = j;
        this.zzb = j == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.zzc = C1848C.TIME_UNSET;
    }

    public final synchronized long zze(long j) {
        if (j == C1848C.TIME_UNSET) {
            return C1848C.TIME_UNSET;
        }
        try {
            long j2 = this.zzc;
            if (j2 != C1848C.TIME_UNSET) {
                long zzj = zzj(j2);
                long j3 = (4294967296L + zzj) / 8589934592L;
                long j4 = (((-1) + j3) * 8589934592L) + j;
                long j5 = (j3 * 8589934592L) + j;
                j = Math.abs(j4 - zzj) < Math.abs(j5 - zzj) ? j4 : j5;
            }
            return zzg(zzi(j));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long zzf(long j) {
        if (j == C1848C.TIME_UNSET) {
            return C1848C.TIME_UNSET;
        }
        try {
            long j2 = this.zzc;
            if (j2 != C1848C.TIME_UNSET) {
                long zzj = zzj(j2);
                long j3 = zzj / 8589934592L;
                long j4 = (j3 * 8589934592L) + j;
                j = j4 >= zzj ? j4 : ((j3 + 1) * 8589934592L) + j;
            }
            return zzg(zzi(j));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized long zzg(long j) {
        if (j == C1848C.TIME_UNSET) {
            return C1848C.TIME_UNSET;
        }
        try {
            if (!zzh()) {
                long j2 = this.zza;
                if (j2 == TimestampAdjuster.MODE_SHARED) {
                    Long l = (Long) this.zzd.get();
                    if (l == null) {
                        throw null;
                    }
                    j2 = l.longValue();
                }
                this.zzb = j2 - j;
                notifyAll();
            }
            this.zzc = j;
            return j + this.zzb;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean zzh() {
        return this.zzb != C1848C.TIME_UNSET;
    }
}
