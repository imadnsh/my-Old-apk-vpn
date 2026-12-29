package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfg {
    final /* synthetic */ zzfh zza;
    private final int zzb;
    private int zzc;
    private boolean zzd;
    private long zze;

    public zzfg(zzfh zzfhVar, int i) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i;
    }

    public final void zza() {
        zzfh zzfhVar = this.zza;
        int zzi = zzfhVar.zzd().zzi();
        if (!zzfhVar.zzd().zzk() || zzfhVar.zzd().zzh() == 1 || zzfhVar.zzd().zzh() == 4 || zzi == 0 || zzi == 1) {
            if (this.zzd) {
                zzfhVar.zzg().zzk(4);
            }
            this.zzd = false;
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzd && this.zzc == zzi) {
            long j = elapsedRealtime - this.zze;
            int i = this.zzb;
            if (j >= i) {
                zzfhVar.zze().zza(new zzfi(4, i));
                return;
            }
            return;
        }
        this.zzd = true;
        this.zze = elapsedRealtime;
        this.zzc = zzi;
        zzfhVar.zzg().zzk(4);
        zzfhVar.zzg().zzi(4, this.zzb);
    }
}
