package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.nio.charset.StandardCharsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzalp {
    public final zzahl zza;
    public final long zzb;
    public final long zzc;
    public final zzalk zzd;
    public final int zze;
    public final int zzf;
    public final long[] zzg;

    private zzalp(zzahl zzahlVar, long j, long j2, long[] jArr, zzalk zzalkVar, int i, int i2) {
        this.zza = new zzahl(zzahlVar);
        this.zzb = j;
        this.zzc = j2;
        this.zzg = jArr;
        this.zzd = zzalkVar;
        this.zze = i;
        this.zzf = i2;
    }

    public static zzalp zza(zzahl zzahlVar, zzey zzeyVar) {
        long[] jArr;
        int i;
        int i2;
        int zzB = zzeyVar.zzB();
        int zzH = (zzB & 1) != 0 ? zzeyVar.zzH() : -1;
        long zzz = (zzB & 2) != 0 ? zzeyVar.zzz() : -1L;
        zzalk zzalkVar = null;
        if ((zzB & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i3 = 0; i3 < 100; i3++) {
                jArr2[i3] = zzeyVar.zzs();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((zzB & 8) != 0) {
            zzeyVar.zzk(4);
        }
        if (zzeyVar.zzd() >= 24) {
            String zzK = zzeyVar.zzK(9, StandardCharsets.UTF_8);
            zzeyVar.zzk(2);
            zzalkVar = zzalk.zzb(Float.intBitsToFloat(zzeyVar.zzB()), zzeyVar.zzt(), zzeyVar.zzt());
            zzeyVar.zzk(2);
            int zzx = zzeyVar.zzx();
            int i4 = zzx >> 12;
            int i5 = zzx & 4095;
            if (zzK.startsWith("LAME") || zzK.startsWith("Lavf") || zzK.startsWith("Lavc")) {
                i4 += 529;
                i5 = Math.max(0, i5 - 529);
            }
            i = i4;
            i2 = i5;
        } else {
            i = -1;
            i2 = -1;
        }
        return new zzalp(zzahlVar, zzH, zzz, jArr, zzalkVar, i, i2);
    }

    public final long zzb() {
        int i;
        long j = this.zzb;
        if (j == -1 || j == 0) {
            return C1848C.TIME_UNSET;
        }
        zzahl zzahlVar = this.zza;
        long j2 = zzahlVar.zzg;
        long j3 = j * j2;
        if (this.zze != -1 && (i = this.zzf) != -1) {
            j3 -= r9 + i;
        }
        return j3 > 0 ? zzfq.zzu(j3 - 1, zzahlVar.zzd) : C1848C.TIME_UNSET;
    }
}
