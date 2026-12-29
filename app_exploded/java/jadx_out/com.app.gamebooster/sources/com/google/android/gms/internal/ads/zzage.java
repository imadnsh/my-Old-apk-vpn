package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class zzage implements zzahr {
    private final long zza;
    private final long zzb;
    private final int zzc;
    private final long zzd;
    private final int zze;
    private final long zzf;
    private final boolean zzg;

    public zzage(long j, long j2, int i, int i2, boolean z, boolean z2) {
        long zzi;
        this.zza = j;
        this.zzb = j2;
        this.zzc = i2 == -1 ? 1 : i2;
        this.zze = i;
        this.zzg = z2;
        if (j == -1) {
            this.zzd = -1L;
            zzi = C1848C.TIME_UNSET;
        } else {
            this.zzd = j - j2;
            zzi = zzi(j, j2, i);
        }
        this.zzf = zzi;
    }

    private static long zzi(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / i;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public long zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return this.zzd != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public zzahp zzc(long j) {
        long j2 = this.zzd;
        if (j2 == -1) {
            zzahs zzahsVar = new zzahs(0L, this.zzb);
            return new zzahp(zzahsVar, zzahsVar);
        }
        long j3 = this.zzc;
        long j4 = (((this.zze * j) / 8000000) / j3) * j3;
        if (j2 != -1) {
            j4 = Math.min(j4, j2 - j3);
        }
        long max = this.zzb + Math.max(j4, 0L);
        long zze = zze(max);
        zzahs zzahsVar2 = new zzahs(zze, max);
        if (j2 != -1 && zze < j) {
            long j5 = max + j3;
            if (j5 < this.zza) {
                return new zzahp(zzahsVar2, new zzahs(zze(j5), j5));
            }
        }
        return new zzahp(zzahsVar2, zzahsVar2);
    }

    public final long zze(long j) {
        return zzi(j, this.zzb, this.zze);
    }

    public final long zzf() {
        return this.zzb;
    }

    public final int zzg() {
        return this.zzc;
    }

    public final int zzh() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzm() {
        return this.zzg;
    }
}
