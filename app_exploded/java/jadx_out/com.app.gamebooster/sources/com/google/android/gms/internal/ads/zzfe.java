package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfe {
    final /* synthetic */ zzfh zza;
    private final int zzb;
    private Object zzc;
    private int zzd;
    private int zze;
    private long zzf;
    private boolean zzg;
    private long zzh;

    public zzfe(zzfh zzfhVar, int i) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i;
    }

    public final void zza() {
        zzfh zzfhVar = this.zza;
        if (!zzfhVar.zzd().zza()) {
            if (this.zzg) {
                zzfhVar.zzg().zzk(2);
            }
            this.zzg = false;
            return;
        }
        zzbf zzq = zzfhVar.zzd().zzq();
        Object zzf = zzq.zzg() ? null : zzq.zzf(zzfhVar.zzd().zzr());
        zzbb zzd = zzfhVar.zzd();
        zzbb zzd2 = zzfhVar.zzd();
        zzbb zzd3 = zzfhVar.zzd();
        int zzy = zzd.zzy();
        int zzz = zzd2.zzz();
        long zzu = zzd3.zzu();
        if (zzf != null && zzy == -1) {
            zzq.zzo(zzf, zzfhVar.zzf());
            zzu -= zzfq.zzs(0L);
            zzy = -1;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzg && Objects.equals(zzf, this.zzc) && zzy == this.zzd && zzz == this.zze && zzu == this.zzf) {
            long j = elapsedRealtime - this.zzh;
            int i = this.zzb;
            if (j >= i) {
                zzfhVar.zze().zza(new zzfi(2, i));
                return;
            }
            return;
        }
        this.zzg = true;
        this.zzh = elapsedRealtime;
        this.zzc = zzf;
        this.zzd = zzy;
        this.zze = zzz;
        this.zzf = zzu;
        zzfhVar.zzg().zzk(2);
        zzfhVar.zzg().zzi(2, this.zzb);
    }
}
