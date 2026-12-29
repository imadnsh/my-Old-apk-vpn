package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzalf implements zzaln {
    private final long[] zza;
    private final long[] zzb;
    private final long zzc;

    private zzalf(long[] jArr, long[] jArr2, long j) {
        this.zza = jArr;
        this.zzb = jArr2;
        this.zzc = j == C1848C.TIME_UNSET ? zzfq.zzt(jArr2[jArr2.length - 1]) : j;
    }

    public static zzalf zze(long j, zzakj zzakjVar, long j2) {
        int length = zzakjVar.zzd.length;
        int i = length + 1;
        long[] jArr = new long[i];
        long[] jArr2 = new long[i];
        jArr[0] = j;
        long j3 = 0;
        jArr2[0] = 0;
        for (int i2 = 1; i2 <= length; i2++) {
            int i3 = i2 - 1;
            j += zzakjVar.zzb + r0[i3];
            j3 += zzakjVar.zzc + zzakjVar.zze[i3];
            jArr[i2] = j;
            jArr2[i2] = j3;
        }
        return new zzalf(jArr, jArr2, j2);
    }

    private static Pair zzf(long j, long[] jArr, long[] jArr2) {
        int zzo = zzfq.zzo(jArr, j, true, true);
        long j2 = jArr[zzo];
        long j3 = jArr2[zzo];
        int i = zzo + 1;
        if (i == jArr.length) {
            return Pair.create(Long.valueOf(j2), Long.valueOf(j3));
        }
        return Pair.create(Long.valueOf(j), Long.valueOf(((long) ((jArr[i] == j2 ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (j - j2) / (r6 - j2)) * (jArr2[i] - j3))) + j3));
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        String str = zzfq.zza;
        Pair zzf = zzf(zzfq.zzs(Math.max(0L, Math.min(j, this.zzc))), this.zzb, this.zza);
        zzahs zzahsVar = new zzahs(zzfq.zzt(((Long) zzf.first).longValue()), ((Long) zzf.second).longValue());
        return new zzahp(zzahsVar, zzahsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzi(long j) {
        return zzfq.zzt(((Long) zzf(j, this.zza, this.zzb).second).longValue());
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzj() {
        return -1L;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final int zzk() {
        return C1848C.RATE_UNSET_INT;
    }
}
