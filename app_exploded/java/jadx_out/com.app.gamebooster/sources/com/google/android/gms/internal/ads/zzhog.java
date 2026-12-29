package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.ArrayDeque;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzhog extends zziek {
    public static final zziee zza(zzifa zzifaVar) throws IOException {
        String str;
        int zzm = zzifaVar.zzm();
        zziee zzc = zzc(zzifaVar, zzm);
        if (zzc == null) {
            return zzb(zzifaVar, zzm);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (zzifaVar.zzf()) {
                if (zzc instanceof zzieg) {
                    str = zzifaVar.zzh();
                    if (!zzhoi.zza(str)) {
                        throw new IOException("illegal characters in string");
                    }
                } else {
                    str = null;
                }
                int zzm2 = zzifaVar.zzm();
                zziee zzc2 = zzc(zzifaVar, zzm2);
                zziee zzb = zzc2 == null ? zzb(zzifaVar, zzm2) : zzc2;
                if (zzc instanceof zzied) {
                    ((zzied) zzc).zza(zzb);
                } else {
                    zzieg zziegVar = (zzieg) zzc;
                    if (zziegVar.zzc(str)) {
                        throw new IOException("duplicate key: ".concat(String.valueOf(str)));
                    }
                    zziegVar.zza(str, zzb);
                }
                if (zzc2 != null) {
                    arrayDeque.addLast(zzc);
                    if (arrayDeque.size() > 100) {
                        throw new IOException("too many recursions");
                    }
                    zzc = zzb;
                } else {
                    continue;
                }
            } else {
                if (zzc instanceof zzied) {
                    zzifaVar.zzc();
                } else {
                    zzifaVar.zze();
                }
                if (arrayDeque.isEmpty()) {
                    return zzc;
                }
                zzc = (zziee) arrayDeque.removeLast();
            }
        }
    }

    private static final zziee zzb(zzifa zzifaVar, int i) throws IOException {
        int i2 = i - 1;
        if (i2 == 5) {
            String zzi = zzifaVar.zzi();
            if (zzhoi.zza(zzi)) {
                return new zziei(zzi);
            }
            throw new IOException("illegal characters in string");
        }
        if (i2 == 6) {
            return new zziei(new zzhoh(zzifaVar.zzi()));
        }
        if (i2 == 7) {
            return new zziei(Boolean.valueOf(zzifaVar.zzj()));
        }
        if (i2 != 8) {
            throw new IllegalStateException("Unexpected token: ".concat(zzifb.zza(i)));
        }
        zzifaVar.zzk();
        return zzief.zza;
    }

    private static final zziee zzc(zzifa zzifaVar, int i) throws IOException {
        int i2 = i - 1;
        if (i2 == 0) {
            zzifaVar.zzb();
            return new zzied();
        }
        if (i2 != 2) {
            return null;
        }
        zzifaVar.zzd();
        return new zzieg();
    }
}
