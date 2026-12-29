package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
abstract class zzanv {
    private zzaia zzb;
    private zzagr zzc;
    private zzanr zzd;
    private long zze;
    private long zzf;
    private long zzg;
    private int zzh;
    private int zzi;
    private long zzk;
    private boolean zzl;
    private boolean zzm;
    private final zzanp zza = new zzanp();
    private zzant zzj = new zzant();

    public void zza(boolean z) {
        int i;
        if (z) {
            this.zzj = new zzant();
            this.zzf = 0L;
            i = 0;
        } else {
            i = 1;
        }
        this.zzh = i;
        this.zze = -1L;
        this.zzg = 0L;
    }

    public abstract long zzb(zzey zzeyVar);

    public abstract boolean zzc(zzey zzeyVar, long j, zzant zzantVar) throws IOException;

    public final void zze(zzagr zzagrVar, zzaia zzaiaVar) {
        this.zzc = zzagrVar;
        this.zzb = zzaiaVar;
        zza(true);
    }

    public final void zzf(long j, long j2) {
        this.zza.zza();
        if (j == 0) {
            zza(!this.zzl);
            return;
        }
        if (this.zzh != 0) {
            long zzi = zzi(j2);
            this.zze = zzi;
            zzanr zzanrVar = this.zzd;
            String str = zzfq.zza;
            zzanrVar.zzb(zzi);
            this.zzh = 2;
        }
    }

    public final int zzg(zzagp zzagpVar, zzaho zzahoVar) throws IOException {
        this.zzb.getClass();
        String str = zzfq.zza;
        int i = this.zzh;
        if (i != 0) {
            if (i == 1) {
                zzagpVar.zzf((int) this.zzf);
                this.zzh = 2;
                return 0;
            }
            if (i != 2) {
                return -1;
            }
            long zza = this.zzd.zza(zzagpVar);
            if (zza >= 0) {
                zzahoVar.zza = zza;
                return 1;
            }
            if (zza < -1) {
                zzj(-(zza + 2));
            }
            if (!this.zzl) {
                zzahr zzc = this.zzd.zzc();
                zzc.getClass();
                this.zzc.zzx(zzc);
                this.zzb.zzU(zzc.zza());
                this.zzl = true;
            }
            if (this.zzk <= 0 && !this.zza.zzb(zzagpVar)) {
                this.zzh = 3;
                return -1;
            }
            this.zzk = 0L;
            zzey zzd = this.zza.zzd();
            long zzb = zzb(zzd);
            if (zzb >= 0) {
                long j = this.zzg;
                if (j + zzb >= this.zze) {
                    long zzh = zzh(j);
                    this.zzb.zzc(zzd, zzd.zze());
                    this.zzb.zze(zzh, 1, zzd.zze(), 0, null);
                    this.zze = -1L;
                }
            }
            this.zzg += zzb;
            return 0;
        }
        while (true) {
            zzanp zzanpVar = this.zza;
            if (!zzanpVar.zzb(zzagpVar)) {
                this.zzh = 3;
                return -1;
            }
            long zzn = zzagpVar.zzn();
            long j2 = this.zzf;
            this.zzk = zzn - j2;
            if (!zzc(zzanpVar.zzd(), j2, this.zzj)) {
                zzv zzvVar = this.zzj.zza;
                this.zzi = zzvVar.zzK;
                if (!this.zzm) {
                    this.zzb.zzD(zzvVar);
                    this.zzm = true;
                }
                zzanr zzanrVar = this.zzj.zzb;
                if (zzanrVar != null) {
                    this.zzd = zzanrVar;
                } else if (zzagpVar.zzo() == -1) {
                    this.zzd = new zzanu(null);
                } else {
                    zzanq zzc2 = zzanpVar.zzc();
                    this.zzd = new zzank(this, this.zzf, zzagpVar.zzo(), zzc2.zzd + zzc2.zze, zzc2.zzb, (zzc2.zza & 4) != 0);
                }
                this.zzh = 2;
                zzanpVar.zze();
                return 0;
            }
            this.zzf = zzagpVar.zzn();
        }
    }

    public final long zzh(long j) {
        return (j * C1848C.MICROS_PER_SECOND) / this.zzi;
    }

    public final long zzi(long j) {
        return (this.zzi * j) / C1848C.MICROS_PER_SECOND;
    }

    public void zzj(long j) {
        this.zzg = j;
    }
}
