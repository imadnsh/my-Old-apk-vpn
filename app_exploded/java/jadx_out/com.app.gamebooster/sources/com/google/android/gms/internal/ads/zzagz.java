package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagz implements zzahr {
    private final zzahb zza;
    private final long zzb;

    public zzagz(zzahb zzahbVar, long j) {
        this.zza = zzahbVar;
        this.zzb = j;
    }

    private final zzahs zze(long j, long j2) {
        return new zzahs((j * C1848C.MICROS_PER_SECOND) / this.zza.zze, this.zzb + j2);
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        zzahb zzahbVar = this.zza;
        zzaha zzahaVar = zzahbVar.zzk;
        zzahaVar.getClass();
        long zzb = zzahbVar.zzb(j);
        long[] jArr = zzahaVar.zza;
        int zzo = zzfq.zzo(jArr, zzb, true, false);
        long j2 = zzo == -1 ? 0L : jArr[zzo];
        long[] jArr2 = zzahaVar.zzb;
        zzahs zze = zze(j2, zzo != -1 ? jArr2[zzo] : 0L);
        if (zze.zzb == j || zzo == jArr.length - 1) {
            return new zzahp(zze, zze);
        }
        int i = zzo + 1;
        return new zzahp(zze, zze(jArr[i], jArr2[i]));
    }
}
