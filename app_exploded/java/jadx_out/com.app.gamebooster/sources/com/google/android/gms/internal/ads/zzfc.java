package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfc {
    final /* synthetic */ zzfh zza;
    private final int zzb;
    private Object zzc;
    private int zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private long zzi;

    public zzfc(zzfh zzfhVar, int i) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i;
    }

    public final void zza() {
        zzfh zzfhVar = this.zza;
        if (zzfhVar.zzd().zzh() != 2 || !zzfhVar.zzd().zzk() || zzfhVar.zzd().zzi() != 0) {
            if (this.zzh) {
                zzfhVar.zzg().zzk(1);
            }
            this.zzh = false;
            return;
        }
        zzbf zzq = zzfhVar.zzd().zzq();
        Object zzf = zzq.zzg() ? null : zzq.zzf(zzfhVar.zzd().zzr());
        zzbb zzd = zzfhVar.zzd();
        zzbb zzd2 = zzfhVar.zzd();
        zzbb zzd3 = zzfhVar.zzd();
        zzbb zzd4 = zzfhVar.zzd();
        int zzy = zzd.zzy();
        int zzz = zzd2.zzz();
        long zzv = zzd3.zzv();
        long max = Math.max(0L, zzfhVar.zzd().zzw() - Math.max(0L, zzv - zzd4.zzu()));
        if (zzf != null && zzy == -1) {
            zzq.zzo(zzf, zzfhVar.zzf());
            zzv -= zzfq.zzs(0L);
            zzy = -1;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzh && Objects.equals(zzf, this.zzc) && zzy == this.zzd && zzz == this.zze && zzv == this.zzf && max == this.zzg) {
            long j = elapsedRealtime - this.zzi;
            int i = this.zzb;
            if (j >= i) {
                zzfhVar.zze().zza(new zzfi(1, i));
                return;
            }
            return;
        }
        this.zzh = true;
        this.zzi = elapsedRealtime;
        this.zzc = zzf;
        this.zzd = zzy;
        this.zze = zzz;
        this.zzf = zzv;
        this.zzg = max;
        zzfhVar.zzg().zzk(1);
        zzfhVar.zzg().zzi(1, this.zzb);
    }
}
