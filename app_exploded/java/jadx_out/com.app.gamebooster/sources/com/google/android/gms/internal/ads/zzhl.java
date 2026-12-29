package com.google.android.gms.internal.ads;

import java.nio.charset.StandardCharsets;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzhl {
    public static int zza(int i) {
        int i2 = 0;
        while (i > 0) {
            i >>>= 1;
            i2++;
        }
        return i2;
    }

    public static zzhi zzb(zzey zzeyVar, boolean z, boolean z2) throws zzat {
        if (z) {
            zzc(3, zzeyVar, false);
        }
        String zzK = zzeyVar.zzK((int) zzeyVar.zzA(), StandardCharsets.UTF_8);
        int length = zzK.length();
        long zzA = zzeyVar.zzA();
        String[] strArr = new String[(int) zzA];
        int i = length + 15;
        for (int i2 = 0; i2 < zzA; i2++) {
            String zzK2 = zzeyVar.zzK((int) zzeyVar.zzA(), StandardCharsets.UTF_8);
            strArr[i2] = zzK2;
            i = i + 4 + zzK2.length();
        }
        if (z2 && (zzeyVar.zzs() & 1) == 0) {
            throw zzat.zzb("framing bit expected to be set", null);
        }
        return new zzhi(zzK, strArr, i + 1);
    }

    public static boolean zzc(int i, zzey zzeyVar, boolean z) throws zzat {
        if (zzeyVar.zzd() < 7) {
            if (z) {
                return false;
            }
            int zzd = zzeyVar.zzd();
            StringBuilder sb = new StringBuilder(String.valueOf(zzd).length() + 18);
            sb.append("too short header: ");
            sb.append(zzd);
            throw zzat.zzb(sb.toString(), null);
        }
        if (zzeyVar.zzs() != i) {
            if (z) {
                return false;
            }
            throw zzat.zzb("expected header type ".concat(String.valueOf(Integer.toHexString(i))), null);
        }
        if (zzeyVar.zzs() == 118 && zzeyVar.zzs() == 111 && zzeyVar.zzs() == 114 && zzeyVar.zzs() == 98 && zzeyVar.zzs() == 105 && zzeyVar.zzs() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw zzat.zzb("expected characters 'vorbis'", null);
    }
}
