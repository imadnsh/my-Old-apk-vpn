package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzaes {
    private final zzaek zza;
    private final zzael zzf;
    private final zzadl zzg;
    private long zzl;
    private final zzadh zzm;
    private final zzaei zzb = new zzaei();
    private final zzfm zzc = new zzfm(10);
    private final zzfm zzd = new zzfm(10);
    private final zzej zze = new zzej(16);
    private long zzh = C1848C.TIME_UNSET;
    private zzbv zzk = zzbv.zza;
    private long zzi = C1848C.TIME_UNSET;
    private long zzj = C1848C.TIME_UNSET;

    public zzaes(zzadh zzadhVar, zzaek zzaekVar, zzael zzaelVar, zzadl zzadlVar) {
        this.zzm = zzadhVar;
        this.zza = zzaekVar;
        this.zzf = zzaelVar;
        this.zzg = zzadlVar;
    }

    private static Object zzh(zzfm zzfmVar) {
        zzgvz.zza(zzfmVar.zzc() > 0);
        while (zzfmVar.zzc() > 1) {
            zzfmVar.zzd();
        }
        Object zzd = zzfmVar.zzd();
        zzd.getClass();
        return zzd;
    }

    public final void zza() {
        this.zze.zze();
        this.zzh = C1848C.TIME_UNSET;
        this.zzi = C1848C.TIME_UNSET;
        this.zzj = C1848C.TIME_UNSET;
        zzfm zzfmVar = this.zzd;
        if (zzfmVar.zzc() > 0) {
            this.zzl = ((Long) zzh(zzfmVar)).longValue();
        }
        zzfm zzfmVar2 = this.zzc;
        if (zzfmVar2.zzc() > 0) {
            zzfmVar2.zza(0L, (zzbv) zzh(zzfmVar2));
        }
    }

    public final void zzb(long j, long j2) throws zzjr {
        while (true) {
            zzej zzejVar = this.zze;
            if (zzejVar.zzd()) {
                return;
            }
            zzfm zzfmVar = this.zzd;
            long zzc = zzejVar.zzc();
            Long l = (Long) zzfmVar.zze(zzc);
            if (l != null && l.longValue() != this.zzl) {
                this.zzl = l.longValue();
                this.zza.zzb(2);
            }
            zzadl zzadlVar = this.zzg;
            zzadlVar.zzb(1000 * zzc);
            zzaek zzaekVar = this.zza;
            long j3 = this.zzl;
            zzaei zzaeiVar = this.zzb;
            int zzm = zzaekVar.zzm(zzc, j, j2, j3, false, false, zzadlVar.zzc(), zzadlVar.zzd(), zzaeiVar);
            if (zzm != 5 && zzm != 4) {
                this.zzf.zza(zzc, zzaeiVar.zza());
            }
            if (zzm == 0 || zzm == 1) {
                this.zzi = zzc;
                long zzb = zzejVar.zzb();
                zzbv zzbvVar = (zzbv) this.zzc.zze(zzb);
                if (zzbvVar != null && !zzbvVar.equals(zzbv.zza) && !zzbvVar.equals(this.zzk)) {
                    this.zzk = zzbvVar;
                    this.zzm.zza(zzbvVar);
                }
                this.zzm.zzb(zzm == 0 ? System.nanoTime() : zzaeiVar.zzb(), zzb, zzaekVar.zzg());
            } else if (zzm == 2 || zzm == 3) {
                this.zzi = zzc;
                zzejVar.zzb();
                final zzadh zzadhVar = this.zzm;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzadf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzadh.this.zza.zzB().zzc();
                    }
                };
                zzadi zzadiVar = zzadhVar.zza;
                zzadiVar.zzC().execute(runnable);
                ((zzafi) zzadiVar.zzz().remove()).zzb();
            } else if (zzm != 4) {
                return;
            } else {
                this.zzi = zzc;
            }
        }
    }

    public final void zzc(int i, int i2) {
        long j = this.zzh;
        this.zzc.zza(j == C1848C.TIME_UNSET ? 0L : j + 1, new zzbv(i, i2, 1.0f));
    }

    public final void zzd(int i, long j) {
        if (this.zze.zzd()) {
            this.zza.zzb(i);
            this.zzl = j;
        } else {
            zzfm zzfmVar = this.zzd;
            long j2 = this.zzh;
            zzfmVar.zza(j2 == C1848C.TIME_UNSET ? -4611686018427387904L : j2 + 1, Long.valueOf(j));
        }
    }

    public final void zze(long j) {
        this.zze.zza(j);
        this.zzh = j;
        this.zzj = C1848C.TIME_UNSET;
    }

    public final void zzf() {
        long j = this.zzh;
        if (j == C1848C.TIME_UNSET) {
            j = Long.MIN_VALUE;
            this.zzh = Long.MIN_VALUE;
            this.zzi = Long.MIN_VALUE;
        }
        this.zzj = j;
    }

    public final boolean zzg() {
        long j = this.zzj;
        return j != C1848C.TIME_UNSET && this.zzi == j;
    }
}
