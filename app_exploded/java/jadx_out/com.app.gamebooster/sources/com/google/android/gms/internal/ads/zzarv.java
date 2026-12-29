package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzarv {
    private boolean zzc;
    private boolean zzd;
    private boolean zze;
    private final zzfn zza = new zzfn(0);
    private long zzf = C1848C.TIME_UNSET;
    private long zzg = C1848C.TIME_UNSET;
    private long zzh = C1848C.TIME_UNSET;
    private final zzey zzb = new zzey();

    public zzarv(int i) {
    }

    private final int zze(zzagp zzagpVar) {
        byte[] bArr = zzfq.zzb;
        int length = bArr.length;
        this.zzb.zzb(bArr, 0);
        this.zzc = true;
        zzagpVar.zzl();
        return 0;
    }

    public final boolean zza() {
        return this.zzc;
    }

    public final int zzb(zzagp zzagpVar, zzaho zzahoVar, int i) throws IOException {
        if (i <= 0) {
            zze(zzagpVar);
            return 0;
        }
        boolean z = this.zze;
        long j = C1848C.TIME_UNSET;
        if (z) {
            if (this.zzg == C1848C.TIME_UNSET) {
                zze(zzagpVar);
                return 0;
            }
            if (this.zzd) {
                long j2 = this.zzf;
                if (j2 == C1848C.TIME_UNSET) {
                    zze(zzagpVar);
                    return 0;
                }
                zzfn zzfnVar = this.zza;
                this.zzh = zzfnVar.zzf(this.zzg) - zzfnVar.zze(j2);
                zze(zzagpVar);
                return 0;
            }
            int min = (int) Math.min(112800L, zzagpVar.zzo());
            if (zzagpVar.zzn() != 0) {
                zzahoVar.zza = 0L;
                return 1;
            }
            zzey zzeyVar = this.zzb;
            zzeyVar.zza(min);
            zzagpVar.zzl();
            zzagpVar.zzi(zzeyVar.zzi(), 0, min);
            int zzg = zzeyVar.zzg();
            int zze = zzeyVar.zze();
            while (true) {
                if (zzg >= zze) {
                    break;
                }
                if (zzeyVar.zzi()[zzg] == 71) {
                    long zzb = zzasf.zzb(zzeyVar, zzg, i);
                    if (zzb != C1848C.TIME_UNSET) {
                        j = zzb;
                        break;
                    }
                }
                zzg++;
            }
            this.zzf = j;
            this.zzd = true;
            return 0;
        }
        long zzo = zzagpVar.zzo();
        int min2 = (int) Math.min(112800L, zzo);
        long j3 = zzo - min2;
        if (zzagpVar.zzn() != j3) {
            zzahoVar.zza = j3;
            return 1;
        }
        zzey zzeyVar2 = this.zzb;
        zzeyVar2.zza(min2);
        zzagpVar.zzl();
        zzagpVar.zzi(zzeyVar2.zzi(), 0, min2);
        int zzg2 = zzeyVar2.zzg();
        int zze2 = zzeyVar2.zze();
        int i2 = zze2 - 188;
        while (true) {
            if (i2 < zzg2) {
                break;
            }
            byte[] zzi = zzeyVar2.zzi();
            int i3 = -4;
            int i4 = 0;
            while (true) {
                if (i3 > 4) {
                    break;
                }
                int i5 = (i3 * 188) + i2;
                if (i5 < zzg2 || i5 >= zze2 || zzi[i5] != 71) {
                    i4 = 0;
                } else {
                    i4++;
                    if (i4 == 5) {
                        long zzb2 = zzasf.zzb(zzeyVar2, i2, i);
                        if (zzb2 != C1848C.TIME_UNSET) {
                            j = zzb2;
                            break;
                        }
                    }
                }
                i3++;
            }
            i2--;
        }
        this.zzg = j;
        this.zze = true;
        return 0;
    }

    public final long zzc() {
        return this.zzh;
    }

    public final zzfn zzd() {
        return this.zza;
    }
}
