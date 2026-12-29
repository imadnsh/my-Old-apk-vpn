package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzadl {
    private boolean zzc;
    private int zze;
    private long zzh;
    private final zzadj zzi;
    private zzadk zza = new zzadk();
    private zzadk zzb = new zzadk();
    private long zzd = C1848C.TIME_UNSET;
    private float zzf = -1.0f;
    private float zzg = -1.0f;

    public zzadl(zzadj zzadjVar) {
        this.zzi = zzadjVar;
    }

    private final void zze() {
        boolean zzb = this.zza.zzb();
        float zze = zzb ? (float) (1.0E9d / this.zza.zze()) : this.zzf;
        float f = this.zzg;
        if (zze == f) {
            return;
        }
        if (zze != -1.0f && f != -1.0f) {
            float f2 = 1.0f;
            if (zzb && this.zza.zzd() >= 5000000000L) {
                f2 = 0.1f;
            }
            if (Math.abs(zze - this.zzg) < f2) {
                return;
            }
        } else if (zze == -1.0f && this.zze < 30) {
            return;
        }
        this.zzg = zze;
        this.zzi.zza(zze);
    }

    public final void zza(float f) {
        this.zzf = f;
        this.zza.zza();
        this.zzb.zza();
        this.zzc = false;
        this.zzd = C1848C.TIME_UNSET;
        this.zze = 0;
        zze();
    }

    public final void zzb(long j) {
        if (j == this.zzd) {
            return;
        }
        this.zzh++;
        this.zza.zzf(j);
        if (this.zza.zzb()) {
            this.zzc = false;
        } else if (this.zzd != C1848C.TIME_UNSET) {
            if (!this.zzc || this.zzb.zzc()) {
                this.zzb.zza();
                this.zzb.zzf(this.zzd);
            }
            this.zzc = true;
            this.zzb.zzf(j);
        }
        if (this.zzc && this.zzb.zzb()) {
            zzadk zzadkVar = this.zza;
            this.zza = this.zzb;
            this.zzb = zzadkVar;
            this.zzc = false;
        }
        this.zzd = j;
        this.zze = this.zza.zzb() ? 0 : this.zze + 1;
        zze();
    }

    public final long zzc() {
        return this.zza.zzb() ? this.zza.zze() : C1848C.TIME_UNSET;
    }

    public final long zzd() {
        return this.zzh;
    }
}
