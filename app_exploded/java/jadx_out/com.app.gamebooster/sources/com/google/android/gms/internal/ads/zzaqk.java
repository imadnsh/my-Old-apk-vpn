package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import androidx.media3.common.MimeTypes;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaqk implements zzago {
    private final zzaql zza;
    private final zzey zzb;
    private final zzey zzc;
    private final zzet zzd;
    private zzagr zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private boolean zzi;

    public zzaqk() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final boolean zza(zzagp zzagpVar) throws IOException {
        zzey zzeyVar;
        int i = 0;
        while (true) {
            zzeyVar = this.zzc;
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
        if (this.zzg == -1) {
            this.zzg = i;
        }
        int i2 = 0;
        int i3 = 0;
        int i4 = i;
        do {
            zzagpVar.zzi(zzeyVar.zzi(), 0, 2);
            zzeyVar.zzh(0);
            if (zzaql.zze(zzeyVar.zzt())) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                zzagpVar.zzi(zzeyVar.zzi(), 0, 4);
                zzet zzetVar = this.zzd;
                zzetVar.zzf(14);
                int zzj = zzetVar.zzj(13);
                if (zzj <= 6) {
                    i4++;
                    zzagpVar.zzl();
                    zzagpVar.zzk(i4);
                } else {
                    zzagpVar.zzk(zzj - 6);
                    i3 += zzj;
                }
            } else {
                i4++;
                zzagpVar.zzl();
                zzagpVar.zzk(i4);
            }
            i2 = 0;
            i3 = 0;
        } while (i4 - i < 8192);
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzc(zzagr zzagrVar) {
        this.zze = zzagrVar;
        this.zza.zzb(zzagrVar, new zzasd(Integer.MIN_VALUE, 0, 1));
        zzagrVar.zzw();
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        this.zze.getClass();
        zzey zzeyVar = this.zzb;
        int zza = zzagpVar.zza(zzeyVar.zzi(), 0, 2048);
        if (!this.zzi) {
            this.zze.zzx(new zzahq(C1848C.TIME_UNSET, 0L));
            this.zzi = true;
        }
        if (zza == -1) {
            return -1;
        }
        zzeyVar.zzh(0);
        zzeyVar.zzf(zza);
        if (!this.zzh) {
            this.zza.zzc(this.zzf, 4);
            this.zzh = true;
        }
        this.zza.zzd(zzeyVar);
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zze(long j, long j2) {
        this.zzh = false;
        this.zza.zza();
        this.zzf = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzago
    public final void zzf() {
    }

    public zzaqk(int i) {
        this.zza = new zzaql(true, null, 0, MimeTypes.AUDIO_AAC);
        this.zzb = new zzey(2048);
        this.zzg = -1L;
        zzey zzeyVar = new zzey(10);
        this.zzc = zzeyVar;
        byte[] zzi = zzeyVar.zzi();
        this.zzd = new zzet(zzi, zzi.length);
    }
}
