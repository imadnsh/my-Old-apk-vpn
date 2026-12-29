package com.google.android.gms.internal.ads;

import android.util.Range;
import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzael {
    private long zza;
    private long zzb;
    private double zzc;
    private Range zzd;

    public zzael(float f) {
        Range range = new Range(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), Double.valueOf(1.0d));
        this.zzd = range;
        this.zzc = ((Double) range.getUpper()).doubleValue();
        this.zza = C1848C.TIME_UNSET;
        this.zzb = C1848C.TIME_UNSET;
    }

    public final void zza(long j, long j2) {
        double doubleValue;
        zzgvz.zza(j != C1848C.TIME_UNSET);
        zzgvz.zza(j2 != C1848C.TIME_UNSET);
        long j3 = this.zza;
        if (j3 != C1848C.TIME_UNSET) {
            if (this.zzb != C1848C.TIME_UNSET && j != j3) {
                doubleValue = (j2 - r4) / (j - j3);
                this.zzc = (((Double) this.zzd.clamp(Double.valueOf(doubleValue))).doubleValue() * 0.20000000298023224d) + (this.zzc * 0.800000011920929d);
                this.zza = j;
                this.zzb = j2;
            }
        }
        doubleValue = ((Double) this.zzd.getUpper()).doubleValue();
        this.zzc = (((Double) this.zzd.clamp(Double.valueOf(doubleValue))).doubleValue() * 0.20000000298023224d) + (this.zzc * 0.800000011920929d);
        this.zza = j;
        this.zzb = j2;
    }

    public final long zzb(long j) {
        if (this.zza == C1848C.TIME_UNSET) {
            return C1848C.TIME_UNSET;
        }
        return (long) (((j - r0) * this.zzc) + this.zzb);
    }

    public final void zzc(float f) {
        zzgvz.zza(f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        this.zzd = new Range(Double.valueOf(FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE), Double.valueOf(1.0d / f));
        zzd();
    }

    public final void zzd() {
        this.zzc = ((Double) this.zzd.getUpper()).doubleValue();
        this.zza = C1848C.TIME_UNSET;
        this.zzb = C1848C.TIME_UNSET;
    }
}
