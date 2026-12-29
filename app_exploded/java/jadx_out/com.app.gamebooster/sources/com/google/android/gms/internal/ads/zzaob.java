package com.google.android.gms.internal.ads;

import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzaob {
    public static void zza(zzaoc zzaocVar, zzaog zzaogVar, zzdu zzduVar) {
        for (int i = 0; i < zzaocVar.zza(); i++) {
            long zzb = zzaocVar.zzb(i);
            List zzc = zzaocVar.zzc(zzb);
            if (!zzc.isEmpty()) {
                if (i == zzaocVar.zza() - 1) {
                    throw new IllegalStateException();
                }
                long zzb2 = zzaocVar.zzb(i + 1) - zzaocVar.zzb(i);
                if (zzb2 > 0) {
                    zzduVar.zza(new zzanz(zzc, zzb, zzb2));
                }
            }
        }
    }
}
