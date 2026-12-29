package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagb {
    public static void zza(long j, zzey zzeyVar, zzaia[] zzaiaVarArr) {
        int i;
        while (true) {
            if (zzeyVar.zzd() <= 1) {
                return;
            }
            int zzc = zzc(zzeyVar);
            int zzc2 = zzc(zzeyVar);
            int zzg = zzeyVar.zzg() + zzc2;
            if (zzc2 == -1 || zzc2 > zzeyVar.zzd()) {
                zzeh.zzc("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                zzg = zzeyVar.zze();
            } else if (zzc == 4 && zzc2 >= 8) {
                int zzs = zzeyVar.zzs();
                int zzt = zzeyVar.zzt();
                if (zzt == 49) {
                    i = zzeyVar.zzB();
                    zzt = 49;
                } else {
                    i = 0;
                }
                int zzs2 = zzeyVar.zzs();
                if (zzt == 47) {
                    zzeyVar.zzk(1);
                    zzt = 47;
                }
                boolean z = zzs == 181 && (zzt == 49 || zzt == 47) && zzs2 == 3;
                if (zzt == 49) {
                    z &= i == 1195456820;
                }
                if (z) {
                    zzb(j, zzeyVar, zzaiaVarArr);
                }
            }
            zzeyVar.zzh(zzg);
        }
    }

    public static void zzb(long j, zzey zzeyVar, zzaia[] zzaiaVarArr) {
        int zzs = zzeyVar.zzs();
        if ((zzs & 64) != 0) {
            int i = zzs & 31;
            zzeyVar.zzk(1);
            int zzg = zzeyVar.zzg();
            for (zzaia zzaiaVar : zzaiaVarArr) {
                int i2 = i * 3;
                zzeyVar.zzh(zzg);
                zzaiaVar.zzc(zzeyVar, i2);
                zzgvz.zzh(j != C1848C.TIME_UNSET);
                zzaiaVar.zze(j, 1, i2, 0, null);
            }
        }
    }

    private static int zzc(zzey zzeyVar) {
        int i = 0;
        while (zzeyVar.zzd() != 0) {
            int zzs = zzeyVar.zzs();
            i += zzs;
            if (zzs != 255) {
                return i;
            }
        }
        return -1;
    }
}
