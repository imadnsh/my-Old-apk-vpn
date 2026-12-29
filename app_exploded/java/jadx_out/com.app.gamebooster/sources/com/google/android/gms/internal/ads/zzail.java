package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.math.RoundingMode;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzail implements zzaig {
    public final int zza;
    public final int zzb;
    public final int zzc;
    public final int zzd;
    public final int zze;
    public final int zzf;

    private zzail(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.zza = i;
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = i5;
        this.zze = i6;
        this.zzf = i7;
    }

    public static zzail zzb(zzey zzeyVar) {
        int zzC = zzeyVar.zzC();
        zzeyVar.zzk(12);
        int zzC2 = zzeyVar.zzC();
        int zzC3 = zzeyVar.zzC();
        int zzC4 = zzeyVar.zzC();
        zzeyVar.zzk(4);
        int zzC5 = zzeyVar.zzC();
        int zzC6 = zzeyVar.zzC();
        zzeyVar.zzk(4);
        return new zzail(zzC, zzC2, zzC3, zzC4, zzC5, zzC6, zzeyVar.zzC());
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zza() {
        return 1752331379;
    }

    public final int zzc() {
        int i = this.zza;
        if (i == 1935960438) {
            return 2;
        }
        if (i == 1935963489) {
            return 1;
        }
        if (i == 1937012852) {
            return 3;
        }
        zzeh.zzc("AviStreamHeaderChunk", "Found unsupported streamType fourCC: ".concat(String.valueOf(Integer.toHexString(i))));
        return -1;
    }

    public final long zzd() {
        long j = this.zzb;
        return zzfq.zzw(this.zzd, j * C1848C.MICROS_PER_SECOND, this.zzc, RoundingMode.DOWN);
    }
}
