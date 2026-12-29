package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import p000.AbstractC0804Lz;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzalq implements zzaln {
    private final long zza;
    private final int zzb;
    private final long zzc;
    private final int zzd;
    private final long zze;
    private final long zzf;
    private final long[] zzg;

    private zzalq(long j, int i, long j2, long j3, long[] jArr) {
        this.zza = j;
        this.zzb = i;
        this.zzc = j2;
        this.zzd = zzall.zza(j3 - i, j2);
        this.zze = j3;
        this.zzg = jArr;
        this.zzf = j3 != -1 ? j + j3 : -1L;
    }

    public static zzalq zze(zzalp zzalpVar, long j, long j2) {
        long zzb = zzalpVar.zzb();
        if (zzb == C1848C.TIME_UNSET) {
            return null;
        }
        long j3 = zzalpVar.zzc;
        if (j3 != -1 && j2 != -1 && j + j3 != j2) {
            long j4 = j2 - j;
            int length = String.valueOf(j4).length();
            StringBuilder sb = new StringBuilder(String.valueOf(j3).length() + length + 53 + 23);
            AbstractC0804Lz.m4607x(sb, "Data size mismatch between stream (", j4, ") and Xing frame (");
            sb.append(j3);
            sb.append("), using smaller value.");
            zzeh.zzb("XingSeeker", sb.toString());
            j3 = Math.min(j3, j4);
        }
        zzahl zzahlVar = zzalpVar.zza;
        long[] jArr = zzalpVar.zzg;
        return new zzalq(j, zzahlVar.zzc, zzb, j3, jArr);
    }

    private final long zzf(int i) {
        return (this.zzc * i) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return this.zzg != null;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        if (!zzb()) {
            zzahs zzahsVar = new zzahs(0L, this.zza + this.zzb);
            return new zzahp(zzahsVar, zzahsVar);
        }
        long j2 = this.zzc;
        String str = zzfq.zza;
        long max = Math.max(0L, Math.min(j, j2));
        double d = (max * 100.0d) / j2;
        double d2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        if (d > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = this.zzg;
                jArr.getClass();
                double d3 = jArr[i];
                d2 = (((i == 99 ? 256.0d : jArr[i + 1]) - d3) * (d - i)) + d3;
            }
        }
        long j3 = this.zze;
        zzahs zzahsVar2 = new zzahs(max, this.zza + Math.max(this.zzb, Math.min(Math.round((d2 / 256.0d) * j3), j3 - 1)));
        return new zzahp(zzahsVar2, zzahsVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzi(long j) {
        if (!zzb()) {
            return 0L;
        }
        long j2 = j - this.zza;
        if (j2 <= this.zzb) {
            return 0L;
        }
        long[] jArr = this.zzg;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.zze;
        int zzo = zzfq.zzo(jArr, (long) d, true, true);
        long zzf = zzf(zzo);
        long j3 = jArr[zzo];
        int i = zzo + 1;
        long zzf2 = zzf(i);
        return Math.round((j3 == (zzo == 99 ? 256L : jArr[i]) ? FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE : (d - j3) / (r0 - j3)) * (zzf2 - zzf)) + zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final long zzj() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzaln
    public final int zzk() {
        return this.zzd;
    }
}
