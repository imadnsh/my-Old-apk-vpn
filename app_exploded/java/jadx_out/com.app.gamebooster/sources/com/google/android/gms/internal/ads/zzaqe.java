package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqe implements zzago {
    private final zzaqf zza = new zzaqf(null, 0, MimeTypes.AUDIO_AC3);
    private final zzey zzb = new zzey(2786);
    private boolean zzc;

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar = new zzey(10);
        int i = 0;
        while (true) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 10);
            zzeyVar.zzh(0);
            if (zzeyVar.zzx() != 4801587) {
                break;
            }
            zzeyVar.zzk(3);
            int zzG = zzeyVar.zzG();
            i += zzG + 10;
            zzagpVar.zzk(zzG);
        }
        zzagpVar.zzl();
        zzagpVar.zzk(i);
        int i2 = 0;
        int i3 = i;
        while (true) {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 6);
            zzeyVar.zzh(0);
            if (zzeyVar.zzt() != 2935) {
                zzagpVar.zzl();
                i3++;
                if (i3 - i >= 8192) {
                    return false;
                }
                zzagpVar.zzk(i3);
                i2 = 0;
            } else {
                i2++;
                if (i2 >= 4) {
                    return true;
                }
                int zzd = zzafo.zzd(zzeyVar.zzi());
                if (zzd == -1) {
                    return false;
                }
                zzagpVar.zzk(zzd - 6);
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
        int zza = zzagpVar.zza(zzeyVar.zzi(), 0, 2786);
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
