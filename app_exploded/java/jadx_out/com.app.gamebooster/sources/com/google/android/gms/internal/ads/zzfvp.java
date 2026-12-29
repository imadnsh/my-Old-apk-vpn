package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfvp implements Runnable {
    final /* synthetic */ zzfvw zza;

    public zzfvp(zzfvw zzfvwVar) {
        Objects.requireNonNull(zzfvwVar);
        this.zza = zzfvwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzfvw zzfvwVar = this.zza;
        if (zzfvwVar.zzN() != null) {
            long currentTimeMillis = zzfvwVar.zzO().currentTimeMillis();
            int zzs = zzfvwVar.zzs();
            String zzM = zzfvwVar.zzM();
            zzfvwVar.zzN().zzj(currentTimeMillis, zzfvwVar.zzP(), zzs, zzM);
        }
    }
}
