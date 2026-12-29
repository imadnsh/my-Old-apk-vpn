package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import androidx.media3.common.C1848C;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzff {
    final /* synthetic */ zzfh zza;
    private final int zzb;
    private Object zzc;
    private int zzd;
    private int zze;
    private boolean zzf;
    private long zzg;

    public zzff(zzfh zzfhVar, int i) {
        Objects.requireNonNull(zzfhVar);
        this.zza = zzfhVar;
        this.zzb = i;
    }

    public final void zza() {
        long zzt;
        zzfh zzfhVar = this.zza;
        zzbf zzq = zzfhVar.zzd().zzq();
        Object zzf = zzq.zzg() ? null : zzq.zzf(zzfhVar.zzd().zzr());
        zzbb zzd = zzfhVar.zzd();
        zzbb zzd2 = zzfhVar.zzd();
        zzbb zzd3 = zzfhVar.zzd();
        int zzy = zzd.zzy();
        int zzz = zzd2.zzz();
        long zzu = zzd3.zzu();
        if (zzf == null || zzy != -1) {
            zzt = zzy != -1 ? zzfhVar.zzd().zzt() : -9223372036854775807L;
        } else {
            zzq.zzo(zzf, zzfhVar.zzf());
            zzu -= zzfq.zzs(0L);
            zzt = zzfq.zzs(zzfhVar.zzf().zzd);
            zzy = -1;
        }
        boolean zza = zzfhVar.zzd().zza();
        if (!zza || zzt == C1848C.TIME_UNSET || zzu < zzt) {
            zzfhVar.zzg().zzk(3);
            if (zza && zzt != C1848C.TIME_UNSET) {
                zzfhVar.zzg().zzi(3, (int) Math.ceil((zzt - zzu) / zzfhVar.zzd().zzn().zzb));
            }
            this.zzf = false;
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzf && Objects.equals(zzf, this.zzc) && zzy == this.zzd && zzz == this.zze) {
            long j = elapsedRealtime - this.zzg;
            int i = this.zzb;
            if (j >= i) {
                zzfhVar.zze().zza(new zzfi(3, i));
                return;
            }
            return;
        }
        this.zzf = true;
        this.zzg = elapsedRealtime;
        this.zzc = zzf;
        this.zzd = zzy;
        this.zze = zzz;
        zzfhVar.zzg().zzk(3);
        zzfhVar.zzg().zzi(3, this.zzb);
    }
}
