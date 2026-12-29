package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqh implements zzago {
    private final zzaqi zza = new zzaqi(null, 0, MimeTypes.AUDIO_AC4);
    private final zzey zzb = new zzey(16384);
    private boolean zzc;

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        int i;
        zzey zzeyVar = new zzey(10);
        int i2 = 0;
        while (true) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 10);
            zzeyVar.zzh(0);
            if (zzeyVar.zzx() != 4801587) {
                break;
            }
            zzeyVar.zzk(3);
            int zzG = zzeyVar.zzG();
            i2 += zzG + 10;
            zzagpVar.zzk(zzG);
        }
        zzagpVar.zzl();
        zzagpVar.zzk(i2);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            zzagpVar.zzi(zzeyVar.zzi(), 0, 7);
            zzeyVar.zzh(0);
            int zzt = zzeyVar.zzt();
            if (zzt == 44096 || zzt == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] zzi = zzeyVar.zzi();
                if (zzi.length < 7) {
                    i = -1;
                } else {
                    int i6 = ((zzi[2] & 255) << 8) | (zzi[3] & 255);
                    if (i6 == 65535) {
                        i6 = ((zzi[4] & 255) << 16) | ((zzi[5] & 255) << 8) | (zzi[6] & 255);
                    } else {
                        i5 = 4;
                    }
                    if (zzt == 44097) {
                        i5 += 2;
                    }
                    i = i6 + i5;
                }
                if (i == -1) {
                    return false;
                }
                zzagpVar.zzk(i - 7);
            } else {
                zzagpVar.zzl();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                zzagpVar.zzk(i4);
                i3 = 0;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zza.zzb(zzagrVar, new zzasd(Integer.MIN_VALUE, 0, 1));
        zzagrVar.zzw();
        zzagrVar.zzx(new zzahq(C1848C.TIME_UNSET, 0L));
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        zzey zzeyVar = this.zzb;
        int zza = zzagpVar.zza(zzeyVar.zzi(), 0, 16384);
        if (zza == -1) {
            return -1;
        }
        zzeyVar.zzh(0);
        zzeyVar.zzf(zza);
        if (!this.zzc) {
            this.zza.zzc(0L, 4);
            this.zzc = true;
        }
        this.zza.zzd(zzeyVar);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzc = false;
        this.zza.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }
}
