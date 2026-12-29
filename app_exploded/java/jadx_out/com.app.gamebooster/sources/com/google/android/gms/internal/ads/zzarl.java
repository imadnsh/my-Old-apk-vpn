package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzarl {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzfn zza = new zzfn(0);
    private long zzf = C1848C.TIME_UNSET;
    private long zzg = C1848C.TIME_UNSET;
    private long zzh = C1848C.TIME_UNSET;
    private final zzey zzb = new zzey();

    public static long zze(zzey zzeyVar) {
        int zzg = zzeyVar.zzg();
        if (zzeyVar.zzd() < 9) {
            return C1848C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        zzeyVar.zzm(bArr, 0, 9);
        zzeyVar.zzh(zzg);
        byte b = bArr[0];
        if ((b & 196) != 68) {
            return C1848C.TIME_UNSET;
        }
        byte b2 = bArr[2];
        if ((b2 & 4) != 4) {
            return C1848C.TIME_UNSET;
        }
        byte b3 = bArr[4];
        if ((b3 & 4) != 4 || (bArr[5] & 1) != 1 || (bArr[8] & 3) != 3) {
            return C1848C.TIME_UNSET;
        }
        long j = b;
        long j2 = b2;
        long j3 = (248 & j2) >> 3;
        long j4 = (j2 & 3) << 13;
        return j4 | ((bArr[1] & 255) << 20) | ((j & 3) << 28) | (((j & 56) >> 3) << 30) | (j3 << 15) | ((bArr[3] & 255) << 5) | ((b3 & 248) >> 3);
    }

    private final int zzf(zzagp zzagpVar) {
        byte[] bArr = zzfq.zzb;
        int length = bArr.length;
        this.zzb.zzb(bArr, 0);
        this.zzc = true;
        zzagpVar.zzl();
        return 0;
    }

    private static final int zzg(byte[] bArr, int i) {
        return (bArr[i + 3] & 255) | ((bArr[i] & 255) << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final zzfn zzb() {
        return this.zza;
    }

    public final int zzc(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        boolean z = this.zze;
        long j = C1848C.TIME_UNSET;
        if (!z) {
            long zzo = zzagpVar.zzo();
            int min = (int) Math.min(20000L, zzo);
            long j2 = zzo - min;
            if (zzagpVar.zzn() != j2) {
                zzahoVar.zza = j2;
                return 1;
            }
            zzey zzeyVar = this.zzb;
            zzeyVar.zza(min);
            zzagpVar.zzl();
            zzagpVar.zzi(zzeyVar.zzi(), 0, min);
            int zzg = zzeyVar.zzg();
            int zze = zzeyVar.zze() - 4;
            while (true) {
                if (zze < zzg) {
                    break;
                }
                if (zzg(zzeyVar.zzi(), zze) == 442) {
                    zzeyVar.zzh(zze + 4);
                    long zze2 = zze(zzeyVar);
                    if (zze2 != C1848C.TIME_UNSET) {
                        j = zze2;
                        break;
                    }
                }
                zze--;
            }
            this.zzg = j;
            this.zze = true;
            return 0;
        }
        if (this.zzg == C1848C.TIME_UNSET) {
            zzf(zzagpVar);
            return 0;
        }
        if (this.zzd) {
            long j3 = this.zzf;
            if (j3 == C1848C.TIME_UNSET) {
                zzf(zzagpVar);
                return 0;
            }
            zzfn zzfnVar = this.zza;
            this.zzh = zzfnVar.zzf(this.zzg) - zzfnVar.zze(j3);
            zzf(zzagpVar);
            return 0;
        }
        int min2 = (int) Math.min(20000L, zzagpVar.zzo());
        if (zzagpVar.zzn() != 0) {
            zzahoVar.zza = 0L;
            return 1;
        }
        zzey zzeyVar2 = this.zzb;
        zzeyVar2.zza(min2);
        zzagpVar.zzl();
        zzagpVar.zzi(zzeyVar2.zzi(), 0, min2);
        int zzg2 = zzeyVar2.zzg();
        int zze3 = zzeyVar2.zze();
        while (true) {
            if (zzg2 >= zze3 - 3) {
                break;
            }
            if (zzg(zzeyVar2.zzi(), zzg2) == 442) {
                zzeyVar2.zzh(zzg2 + 4);
                long zze4 = zze(zzeyVar2);
                if (zze4 != C1848C.TIME_UNSET) {
                    j = zze4;
                    break;
                }
            }
            zzg2++;
        }
        this.zzf = j;
        this.zzd = true;
        return 0;
    }

    public final long zzd() {
        return this.zzh;
    }
}
