package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import java.util.Arrays;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzaou {
    private final zzey zza = new zzey();
    private final int[] zzb = new int[256];
    private boolean zzc;
    private int zzd;
    private int zze;
    private int zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    public final zzcy zza() {
        int i;
        if (this.zzd == 0 || this.zze == 0 || this.zzh == 0 || this.zzi == 0) {
            return null;
        }
        zzey zzeyVar = this.zza;
        if (zzeyVar.zze() == 0 || zzeyVar.zzg() != zzeyVar.zze() || !this.zzc) {
            return null;
        }
        zzeyVar.zzh(0);
        int i2 = this.zzh * this.zzi;
        int[] iArr = new int[i2];
        int i3 = 0;
        while (i3 < i2) {
            int zzs = zzeyVar.zzs();
            if (zzs != 0) {
                i = i3 + 1;
                iArr[i3] = this.zzb[zzs];
            } else {
                int zzs2 = zzeyVar.zzs();
                if (zzs2 != 0) {
                    int i4 = zzs2 & 63;
                    if ((zzs2 & 64) != 0) {
                        i4 = (i4 << 8) | zzeyVar.zzs();
                    }
                    i = i4 + i3;
                    Arrays.fill(iArr, i3, i, (zzs2 & 128) == 0 ? this.zzb[0] : this.zzb[zzeyVar.zzs()]);
                }
            }
            i3 = i;
        }
        Bitmap createBitmap = Bitmap.createBitmap(iArr, this.zzh, this.zzi, Bitmap.Config.ARGB_8888);
        zzcx zzcxVar = new zzcx();
        zzcxVar.zzc(createBitmap);
        zzcxVar.zzi(this.zzf / this.zzd);
        zzcxVar.zzj(0);
        zzcxVar.zzf(this.zzg / this.zze, 0);
        zzcxVar.zzg(0);
        zzcxVar.zzm(this.zzh / this.zzd);
        zzcxVar.zzn(this.zzi / this.zze);
        return zzcxVar.zzr();
    }

    public final void zzb() {
        this.zzd = 0;
        this.zze = 0;
        this.zzf = 0;
        this.zzg = 0;
        this.zzh = 0;
        this.zzi = 0;
        this.zza.zza(0);
        this.zzc = false;
    }

    public final /* synthetic */ void zzc(zzey zzeyVar, int i) {
        if (i % 5 != 2) {
            return;
        }
        zzeyVar.zzk(2);
        int[] iArr = this.zzb;
        Arrays.fill(iArr, 0);
        int i2 = 0;
        for (int i3 = i / 5; i2 < i3; i3 = i3) {
            int zzs = zzeyVar.zzs();
            int zzs2 = zzeyVar.zzs();
            int zzs3 = zzeyVar.zzs();
            int zzs4 = zzeyVar.zzs();
            double d = zzs2;
            int zzs5 = zzeyVar.zzs() << 24;
            String str = zzfq.zza;
            double d2 = zzs3 - 128;
            double d3 = zzs4 - 128;
            iArr[zzs] = (Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)) << 16) | zzs5 | (Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)) << 8) | Math.max(0, Math.min((int) ((d3 * 1.772d) + d), 255));
            i2++;
        }
        this.zzc = true;
    }

    public final /* synthetic */ void zzd(zzey zzeyVar, int i) {
        int zzx;
        if (i < 4) {
            return;
        }
        zzeyVar.zzk(3);
        int i2 = i - 4;
        if ((zzeyVar.zzs() & 128) != 0) {
            if (i2 < 7 || (zzx = zzeyVar.zzx()) < 4) {
                return;
            }
            this.zzh = zzeyVar.zzt();
            this.zzi = zzeyVar.zzt();
            this.zza.zza(zzx - 4);
            i2 = i - 11;
        }
        zzey zzeyVar2 = this.zza;
        int zzg = zzeyVar2.zzg();
        int zze = zzeyVar2.zze();
        if (zzg >= zze || i2 <= 0) {
            return;
        }
        int min = Math.min(i2, zze - zzg);
        zzeyVar.zzm(zzeyVar2.zzi(), zzg, min);
        zzeyVar2.zzh(zzg + min);
    }

    public final /* synthetic */ void zze(zzey zzeyVar, int i) {
        if (i < 19) {
            return;
        }
        this.zzd = zzeyVar.zzt();
        this.zze = zzeyVar.zzt();
        zzeyVar.zzk(11);
        this.zzf = zzeyVar.zzt();
        this.zzg = zzeyVar.zzt();
    }
}
