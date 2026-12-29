package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzjk {
    private final long zza;
    private final long zzb;
    private long zzc = C1848C.TIME_UNSET;
    private long zzd = C1848C.TIME_UNSET;
    private long zzf = C1848C.TIME_UNSET;
    private long zzg = C1848C.TIME_UNSET;
    private float zzj = 0.97f;
    private float zzi = 1.03f;
    private float zzk = 1.0f;
    private long zzl = C1848C.TIME_UNSET;
    private long zze = C1848C.TIME_UNSET;
    private long zzh = C1848C.TIME_UNSET;
    private long zzm = C1848C.TIME_UNSET;
    private long zzn = C1848C.TIME_UNSET;

    public /* synthetic */ zzjk(float f, float f2, long j, float f3, long j2, long j3, float f4, byte[] bArr) {
        this.zza = j2;
        this.zzb = j3;
    }

    private final void zzf() {
        long j;
        long j2 = this.zzc;
        if (j2 != C1848C.TIME_UNSET) {
            j = this.zzd;
            if (j == C1848C.TIME_UNSET) {
                long j3 = this.zzf;
                if (j3 != C1848C.TIME_UNSET && j2 < j3) {
                    j2 = j3;
                }
                j = this.zzg;
                if (j == C1848C.TIME_UNSET || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.zze == j) {
            return;
        }
        this.zze = j;
        this.zzh = j;
        this.zzm = C1848C.TIME_UNSET;
        this.zzn = C1848C.TIME_UNSET;
        this.zzl = C1848C.TIME_UNSET;
    }

    private static long zzg(long j, long j2, float f) {
        return (long) ((j2 * 9.999871E-4f) + (j * 0.999f));
    }

    public final void zza(zzaf zzafVar) {
        long j = zzafVar.zza;
        this.zzc = zzfq.zzt(C1848C.TIME_UNSET);
        this.zzf = zzfq.zzt(C1848C.TIME_UNSET);
        this.zzg = zzfq.zzt(C1848C.TIME_UNSET);
        this.zzj = 0.97f;
        this.zzi = 1.03f;
        zzf();
    }

    public final void zzb(long j) {
        this.zzd = j;
        zzf();
    }

    public final void zzc() {
        long j = this.zzh;
        if (j == C1848C.TIME_UNSET) {
            return;
        }
        long j2 = j + this.zzb;
        this.zzh = j2;
        long j3 = this.zzg;
        if (j3 != C1848C.TIME_UNSET && j2 > j3) {
            this.zzh = j3;
        }
        this.zzl = C1848C.TIME_UNSET;
    }

    public final float zzd(long j, long j2) {
        long max;
        if (this.zzc == C1848C.TIME_UNSET) {
            return 1.0f;
        }
        long j3 = j - j2;
        long j4 = this.zzm;
        if (j4 == C1848C.TIME_UNSET) {
            this.zzm = j3;
            this.zzn = 0L;
        } else {
            long max2 = Math.max(j3, zzg(j4, j3, 0.999f));
            this.zzm = max2;
            this.zzn = zzg(this.zzn, Math.abs(j3 - max2), 0.999f);
        }
        if (this.zzl != C1848C.TIME_UNSET && SystemClock.elapsedRealtime() - this.zzl < 1000) {
            return this.zzk;
        }
        this.zzl = SystemClock.elapsedRealtime();
        long j5 = (this.zzn * 3) + this.zzm;
        if (this.zzh > j5) {
            long zzt = zzfq.zzt(1000L);
            float f = this.zzk - 1.0f;
            float f2 = this.zzi - 1.0f;
            long j6 = this.zze;
            float f3 = zzt;
            long j7 = this.zzh - (((long) (f * f3)) + ((long) (f2 * f3)));
            long[] jArr = {j5, j6, j7};
            max = jArr[0];
            for (int i = 1; i < 3; i++) {
                long j8 = jArr[i];
                if (j8 > max) {
                    max = j8;
                }
            }
            this.zzh = max;
        } else {
            long max3 = j - ((long) (Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.zzk - 1.0f) / 1.0E-7f));
            long j9 = this.zzh;
            String str = zzfq.zza;
            max = Math.max(j9, Math.min(max3, j5));
            this.zzh = max;
            long j10 = this.zzg;
            if (j10 != C1848C.TIME_UNSET && max > j10) {
                this.zzh = j10;
                max = j10;
            }
        }
        long j11 = j - max;
        if (Math.abs(j11) < this.zza) {
            this.zzk = 1.0f;
            return 1.0f;
        }
        float max4 = Math.max(this.zzj, Math.min((j11 * 1.0E-7f) + 1.0f, this.zzi));
        this.zzk = max4;
        return max4;
    }

    public final long zze() {
        return this.zzh;
    }
}
