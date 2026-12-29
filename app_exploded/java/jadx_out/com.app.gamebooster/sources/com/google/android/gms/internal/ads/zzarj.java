package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzarj implements zzafz {
    private final zzfn zza;
    private final zzey zzb = new zzey();

    public /* synthetic */ zzarj(zzfn zzfnVar, byte[] bArr) {
        this.zza = zzfnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    public final zzafy zza(zzagp zzagpVar, long j) throws IOException {
        int zzh;
        long zzn = zzagpVar.zzn();
        int min = (int) Math.min(20000L, zzagpVar.zzo() - zzn);
        zzey zzeyVar = this.zzb;
        zzeyVar.zza(min);
        zzagpVar.zzi(zzeyVar.zzi(), 0, min);
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (zzeyVar.zzd() >= 4) {
            if (zzark.zzh(zzeyVar.zzi(), zzeyVar.zzg()) != 442) {
                zzeyVar.zzk(1);
            } else {
                zzeyVar.zzk(4);
                long zze = zzarl.zze(zzeyVar);
                if (zze != C1848C.TIME_UNSET) {
                    long zze2 = this.zza.zze(zze);
                    if (zze2 > j) {
                        return j2 == C1848C.TIME_UNSET ? zzafy.zza(zze2, zzn) : zzafy.zzc(zzn + i2);
                    }
                    if (100000 + zze2 > j) {
                        return zzafy.zzc(zzn + zzeyVar.zzg());
                    }
                    i2 = zzeyVar.zzg();
                    j2 = zze2;
                }
                int zze3 = zzeyVar.zze();
                if (zzeyVar.zzd() >= 10) {
                    zzeyVar.zzk(9);
                    int zzs = zzeyVar.zzs() & 7;
                    if (zzeyVar.zzd() >= zzs) {
                        zzeyVar.zzk(zzs);
                        if (zzeyVar.zzd() >= 4) {
                            if (zzark.zzh(zzeyVar.zzi(), zzeyVar.zzg()) == 443) {
                                zzeyVar.zzk(4);
                                int zzt = zzeyVar.zzt();
                                if (zzeyVar.zzd() < zzt) {
                                    zzeyVar.zzh(zze3);
                                } else {
                                    zzeyVar.zzk(zzt);
                                }
                            }
                            while (true) {
                                if (zzeyVar.zzd() < 4 || (zzh = zzark.zzh(zzeyVar.zzi(), zzeyVar.zzg())) == 442 || zzh == 441 || (zzh >>> 8) != 1) {
                                    break;
                                }
                                zzeyVar.zzk(4);
                                if (zzeyVar.zzd() < 2) {
                                    zzeyVar.zzh(zze3);
                                    break;
                                }
                                zzeyVar.zzh(Math.min(zzeyVar.zze(), zzeyVar.zzg() + zzeyVar.zzt()));
                            }
                        } else {
                            zzeyVar.zzh(zze3);
                        }
                    } else {
                        zzeyVar.zzh(zze3);
                    }
                } else {
                    zzeyVar.zzh(zze3);
                }
                i = zzeyVar.zzg();
            }
        }
        return j2 != C1848C.TIME_UNSET ? zzafy.zzb(j2, zzn + i) : zzafy.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzafz
    public final void zzb() {
        byte[] bArr = zzfq.zzb;
        int length = bArr.length;
        this.zzb.zzb(bArr, 0);
    }
}
