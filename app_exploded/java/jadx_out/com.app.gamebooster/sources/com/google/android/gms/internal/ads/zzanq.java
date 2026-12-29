package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzanq {
    public int zza;
    public long zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public final int[] zzf = new int[255];
    private final zzey zzg = new zzey(255);

    public final void zza() {
        this.zza = 0;
        this.zzb = 0L;
        this.zzc = 0;
        this.zzd = 0;
        this.zze = 0;
    }

    public final boolean zzb(zzagp zzagpVar, long j) throws IOException {
        zzgvz.zza(zzagpVar.zzn() == zzagpVar.zzm());
        zzey zzeyVar = this.zzg;
        zzeyVar.zza(4);
        while (true) {
            if ((j == -1 || zzagpVar.zzn() + 4 < j) && zzags.zze(zzagpVar, zzeyVar.zzi(), 0, 4, true)) {
                zzeyVar.zzh(0);
                if (zzeyVar.zzz() == 1332176723) {
                    zzagpVar.zzl();
                    return true;
                }
                zzagpVar.zzf(1);
            }
        }
        do {
            if (j != -1 && zzagpVar.zzn() >= j) {
                break;
            }
        } while (zzagpVar.zzd(1) != -1);
        return false;
    }

    public final boolean zzc(zzagp zzagpVar, boolean z) throws IOException {
        zza();
        zzey zzeyVar = this.zzg;
        zzeyVar.zza(27);
        if (zzags.zze(zzagpVar, zzeyVar.zzi(), 0, 27, z) && zzeyVar.zzz() == 1332176723) {
            if (zzeyVar.zzs() != 0) {
                if (z) {
                    return false;
                }
                throw zzat.zzc("unsupported bit stream revision");
            }
            this.zza = zzeyVar.zzs();
            this.zzb = zzeyVar.zzE();
            zzeyVar.zzA();
            zzeyVar.zzA();
            zzeyVar.zzA();
            int zzs = zzeyVar.zzs();
            this.zzc = zzs;
            this.zzd = zzs + 27;
            zzeyVar.zza(zzs);
            if (zzags.zze(zzagpVar, zzeyVar.zzi(), 0, this.zzc, z)) {
                for (int i = 0; i < this.zzc; i++) {
                    int[] iArr = this.zzf;
                    int zzs2 = zzeyVar.zzs();
                    iArr[i] = zzs2;
                    this.zze += zzs2;
                }
                return true;
            }
        }
        return false;
    }
}
