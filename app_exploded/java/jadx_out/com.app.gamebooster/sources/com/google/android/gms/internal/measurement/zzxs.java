package com.google.android.gms.internal.measurement;

import java.util.logging.Level;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzxs extends zzxi {
    private static final zzxr zza = new zzxr(null);

    public zzxs(zzzf zzzfVar) {
        super(zzzfVar);
    }

    @Deprecated
    public static zzxs zzd(String str) {
        return new zzxs(zzaad.zzd("Phlogger"));
    }

    public final zzxp zze(Level level) {
        boolean zzb = zzb(level);
        zzaad.zzh(zza(), level, zzb);
        return !zzb ? zza : new zzxq(this, level, false);
    }
}
