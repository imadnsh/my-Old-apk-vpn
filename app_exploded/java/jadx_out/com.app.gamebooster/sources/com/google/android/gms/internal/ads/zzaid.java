package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Locale;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzaid {
    public final List zza;
    public final int zzb;
    public final String zzc;
    public final int zzd;

    private zzaid(List list, int i, String str, int i2) {
        this.zza = list;
        this.zzb = i;
        this.zzc = str;
        this.zzd = i2;
    }

    public static zzaid zza(zzey zzeyVar) throws zzat {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        try {
            if (zzeyVar.zzB() != 0) {
                throw zzat.zzb("Unsupported VVC version", null);
            }
            int zzs = zzeyVar.zzs();
            int i6 = zzs >> 1;
            int i7 = 1;
            str = "L";
            if ((zzs & 1) != 0) {
                zzeyVar.zzk(1);
                int zzs2 = zzeyVar.zzs() >> 4;
                i = zzeyVar.zzs() >> 5;
                int zzs3 = zzeyVar.zzs() & 63;
                int zzs4 = zzeyVar.zzs();
                i3 = zzs4 >> 1;
                str = (zzs4 & 1) != 0 ? "H" : "L";
                i2 = zzeyVar.zzs();
                zzeyVar.zzk(zzs3);
                int i8 = zzs2 & 7;
                if (i8 > 1) {
                    int zzs5 = zzeyVar.zzs();
                    for (int i9 = 0; i9 < i8 - 1; i9++) {
                        if (((zzs5 >> (7 - i9)) & 1) != 0) {
                            zzeyVar.zzk(1);
                        }
                    }
                }
                zzeyVar.zzk(zzeyVar.zzs() * 4);
                zzeyVar.zzk(6);
            } else {
                i = 0;
                i2 = 0;
                i3 = 0;
            }
            int zzs6 = zzeyVar.zzs();
            int zzg = zzeyVar.zzg();
            int i10 = 0;
            int i11 = 0;
            while (true) {
                i4 = 12;
                i5 = 13;
                if (i10 >= zzs6) {
                    break;
                }
                int zzs7 = zzeyVar.zzs() & 31;
                int zzt = (zzs7 == 13 || zzs7 == 12) ? 1 : zzeyVar.zzt();
                for (int i12 = 0; i12 < zzt; i12++) {
                    int zzt2 = zzeyVar.zzt();
                    i11 = zzt2 + 4 + i11;
                    zzeyVar.zzk(zzt2);
                }
                i10++;
            }
            zzeyVar.zzh(zzg);
            byte[] bArr = new byte[i11];
            int i13 = 0;
            int i14 = 0;
            while (i13 < zzs6) {
                int zzs8 = zzeyVar.zzs() & 31;
                int zzt3 = (zzs8 == i5 || zzs8 == i4) ? i7 : zzeyVar.zzt();
                int i15 = i7;
                for (int i16 = 0; i16 < zzt3; i16++) {
                    int zzt4 = zzeyVar.zzt();
                    System.arraycopy(zzgv.zza, 0, bArr, i14, 4);
                    int i17 = i14 + 4;
                    zzeyVar.zzm(bArr, i17, zzt4);
                    i14 = i17 + zzt4;
                }
                i13++;
                i7 = i15;
                i4 = 12;
                i5 = 13;
            }
            Locale locale = Locale.US;
            return new zzaid(zzgzb.zzj(bArr), (i6 & 3) + 1, "vvc1." + i3 + "." + str + i2, i + 8);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw zzat.zzb("Error parsing VVC configuration", e);
        }
    }
}
