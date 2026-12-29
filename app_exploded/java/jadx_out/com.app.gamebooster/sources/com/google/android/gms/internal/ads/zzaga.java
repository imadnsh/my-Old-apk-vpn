package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class zzaga {
    protected final zzafu zza;
    protected final zzafz zzb;
    protected zzafw zzc;
    private final int zzd;

    public zzaga(zzafx zzafxVar, zzafz zzafzVar, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this.zzb = zzafzVar;
        this.zzd = i;
        this.zza = new zzafu(zzafxVar, j, 0L, j3, j4, j5, j6);
    }

    public static final int zzf(zzagp zzagpVar, long j, zzaho zzahoVar) {
        if (j == zzagpVar.zzn()) {
            return 0;
        }
        zzahoVar.zza = j;
        return 1;
    }

    public static final boolean zzg(zzagp zzagpVar, long j) throws IOException {
        long zzn = j - zzagpVar.zzn();
        if (zzn < 0 || zzn > 262144) {
            return false;
        }
        zzagpVar.zzf((int) zzn);
        return true;
    }

    public final zzahr zza() {
        return this.zza;
    }

    public final void zzb(long j) {
        zzafw zzafwVar = this.zzc;
        if (zzafwVar == null || zzafwVar.zze() != j) {
            zzafu zzafuVar = this.zza;
            this.zzc = new zzafw(j, zzafuVar.zzd(j), 0L, zzafuVar.zze(), zzafuVar.zzf(), zzafuVar.zzg(), zzafuVar.zzh());
        }
    }

    public final boolean zzc() {
        return this.zzc != null;
    }

    public final int zzd(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        while (true) {
            zzafw zzafwVar = this.zzc;
            zzafwVar.getClass();
            long zzb = zzafwVar.zzb();
            long zzc = zzafwVar.zzc();
            long zzh = zzafwVar.zzh();
            if (zzc - zzb <= this.zzd) {
                zze(false, zzb);
                return zzf(zzagpVar, zzb, zzahoVar);
            }
            if (!zzg(zzagpVar, zzh)) {
                return zzf(zzagpVar, zzh, zzahoVar);
            }
            zzagpVar.zzl();
            zzafy zza = this.zzb.zza(zzagpVar, zzafwVar.zzd());
            int zzd = zza.zzd();
            if (zzd == -3) {
                zze(false, zzh);
                return zzf(zzagpVar, zzh, zzahoVar);
            }
            if (zzd == -2) {
                zzafwVar.zzf(zza.zze(), zza.zzf());
            } else {
                if (zzd != -1) {
                    zzg(zzagpVar, zza.zzf());
                    zze(true, zza.zzf());
                    return zzf(zzagpVar, zza.zzf(), zzahoVar);
                }
                zzafwVar.zzg(zza.zze(), zza.zzf());
            }
        }
    }

    public final void zze(boolean z, long j) {
        this.zzc = null;
        this.zzb.zzb();
    }
}
