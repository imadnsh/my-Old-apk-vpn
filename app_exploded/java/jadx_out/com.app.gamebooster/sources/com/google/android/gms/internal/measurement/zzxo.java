package com.google.android.gms.internal.measurement;

import java.util.logging.Level;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class zzxo extends zzxz implements zzyi {
    public zzxo(Level level, boolean z) {
        super(level, false);
    }

    @Override // com.google.android.gms.internal.measurement.zzxz
    public final zzabn zza() {
        return zzabl.zza();
    }

    @Override // com.google.android.gms.internal.measurement.zzxz
    public final boolean zzb(zzyd zzydVar) {
        zzzj zzl = zzl();
        int zza = zzl.zza();
        int i = 0;
        while (true) {
            if (i >= zza) {
                break;
            }
            if (zzl.zzb(i).zzd() != "eye3tag") {
                i++;
            } else if (zzl.zzd(zzxx.zza) == null) {
                zzyl zzylVar = zzxx.zzi;
                if (zzl.zzd(zzylVar) == null) {
                    zzm(zzylVar, zzyv.SMALL);
                }
            }
        }
        return super.zzb(zzydVar);
    }
}
