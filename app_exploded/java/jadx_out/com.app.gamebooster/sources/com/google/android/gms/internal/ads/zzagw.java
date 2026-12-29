package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzagw {
    public static boolean zza(zzey zzeyVar, zzahb zzahbVar, int i, zzagv zzagvVar) {
        int zzg = zzeyVar.zzg();
        long zzz = zzeyVar.zzz();
        long j = zzz >>> 16;
        if (j != i) {
            return false;
        }
        boolean z = (j & 1) == 1;
        long j2 = zzz >> 12;
        long j3 = zzz >> 8;
        long j4 = zzz >> 4;
        long j5 = zzz >> 1;
        long j6 = zzz & 1;
        int i2 = (int) (j4 & 15);
        if (i2 <= 7) {
            if (i2 != zzahbVar.zzg - 1) {
                return false;
            }
        } else if (i2 > 10 || zzahbVar.zzg != 2) {
            return false;
        }
        int i3 = (int) (j5 & 7);
        if ((i3 != 0 && i3 != zzahbVar.zzi) || j6 == 1 || !zzd(zzeyVar, zzahbVar, z, zzagvVar)) {
            return false;
        }
        long j7 = zzagvVar.zza;
        int zzc = zzc(zzeyVar, (int) (j2 & 15));
        long j8 = zzahbVar.zzj;
        boolean z2 = j8 == 0 || j7 + ((long) zzc) >= j8;
        if (zzc == -1) {
            return false;
        }
        if ((!z2 && zzc < zzahbVar.zza) || zzc > zzahbVar.zzb) {
            return false;
        }
        int i4 = zzahbVar.zze;
        int i5 = (int) (j3 & 15);
        if (i5 != 0) {
            if (i5 <= 11) {
                if (i5 != zzahbVar.zzf) {
                    return false;
                }
            } else if (i5 == 12) {
                if (zzeyVar.zzs() * 1000 != i4) {
                    return false;
                }
            } else {
                if (i5 > 14) {
                    return false;
                }
                int zzt = zzeyVar.zzt();
                if (i5 == 14) {
                    zzt *= 10;
                }
                if (zzt != i4) {
                    return false;
                }
            }
        }
        if (zzeyVar.zzs() != zzfq.zzN(zzeyVar.zzi(), zzg, zzeyVar.zzg() - 1, 0)) {
            return false;
        }
        if (zzeyVar.zzd() != 0) {
            int zzn = zzeyVar.zzn();
            if ((zzn & 128) != 0) {
                return false;
            }
            int i6 = (zzn & 126) >> 1;
            if ((i6 >= 2 && i6 <= 7) || (i6 >= 13 && i6 <= 31)) {
                StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 57);
                sb.append("Ignoring frame where first subframe has a reserved type: ");
                sb.append(i6);
                zzeh.zzb("FlacFrameReader", sb.toString());
                return false;
            }
        }
        return true;
    }

    public static long zzb(zzagp zzagpVar, zzahb zzahbVar) throws IOException {
        zzagpVar.zzl();
        zzagpVar.zzk(1);
        byte[] bArr = new byte[1];
        zzagpVar.zzi(bArr, 0, 1);
        int i = bArr[0] & 1;
        boolean z = 1 == i;
        zzagpVar.zzk(2);
        int i2 = 1 != i ? 6 : 7;
        zzey zzeyVar = new zzey(i2);
        zzeyVar.zzf(zzags.zzb(zzagpVar, zzeyVar.zzi(), 0, i2));
        zzagpVar.zzl();
        zzagv zzagvVar = new zzagv();
        if (zzd(zzeyVar, zzahbVar, z, zzagvVar)) {
            return zzagvVar.zza;
        }
        throw zzat.zzb(null, null);
    }

    public static int zzc(zzey zzeyVar, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return zzeyVar.zzs() + 1;
            case 7:
                return zzeyVar.zzt() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    private static boolean zzd(zzey zzeyVar, zzahb zzahbVar, boolean z, zzagv zzagvVar) {
        try {
            long zzO = zzeyVar.zzO();
            if (!z) {
                zzO *= zzahbVar.zzb;
            }
            long j = zzahbVar.zzj;
            if (j != 0 && zzO > j) {
                return false;
            }
            zzagvVar.zza = zzO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
