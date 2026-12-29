package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzjp implements zzmj {
    private final zznt zza;
    private final zzjo zzb;
    private zzni zzc;
    private zzmj zzd;
    private boolean zze = true;
    private boolean zzf;

    public zzjp(zzjo zzjoVar, zzdp zzdpVar) {
        this.zzb = zzjoVar;
        this.zza = new zznt(zzdpVar);
    }

    public final void zza() {
        this.zzf = true;
        this.zza.zza();
    }

    public final void zzb() {
        this.zzf = false;
        this.zza.zzb();
    }

    public final void zzc(long j) {
        this.zza.zzc(j);
    }

    public final void zzd(zzni zzniVar) throws zzjr {
        zzmj zzmjVar;
        zzmj zzd = zzniVar.zzd();
        if (zzd == null || zzd == (zzmjVar = this.zzd)) {
            return;
        }
        if (zzmjVar != null) {
            throw zzjr.zzc(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.zzd = zzd;
        this.zzc = zzniVar;
        zzd.zzi(this.zza.zzj());
    }

    public final void zze(zzni zzniVar) {
        if (zzniVar == this.zzc) {
            this.zzd = null;
            this.zzc = null;
            this.zze = true;
        }
    }

    public final long zzf(boolean z) {
        zzni zzniVar = this.zzc;
        if (zzniVar == null || zzniVar.zzac() || ((z && this.zzc.zze() != 2) || (!this.zzc.zzab() && (z || this.zzc.zzcX())))) {
            this.zze = true;
            if (this.zzf) {
                this.zza.zza();
            }
        } else {
            zzmj zzmjVar = this.zzd;
            zzmjVar.getClass();
            long zzg = zzmjVar.zzg();
            if (this.zze) {
                zznt zzntVar = this.zza;
                if (zzg < zzntVar.zzg()) {
                    zzntVar.zzb();
                } else {
                    this.zze = false;
                    if (this.zzf) {
                        zzntVar.zza();
                    }
                }
            }
            zznt zzntVar2 = this.zza;
            zzntVar2.zzc(zzg);
            zzav zzj = zzmjVar.zzj();
            if (!zzj.equals(zzntVar2.zzj())) {
                zzntVar2.zzi(zzj);
                this.zzb.zzc(zzj);
            }
        }
        return zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final long zzg() {
        if (this.zze) {
            return this.zza.zzg();
        }
        zzmj zzmjVar = this.zzd;
        zzmjVar.getClass();
        return zzmjVar.zzg();
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final boolean zzh() {
        if (this.zze) {
            return false;
        }
        zzmj zzmjVar = this.zzd;
        zzmjVar.getClass();
        return zzmjVar.zzh();
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final void zzi(zzav zzavVar) {
        zzmj zzmjVar = this.zzd;
        if (zzmjVar != null) {
            zzmjVar.zzi(zzavVar);
            zzavVar = this.zzd.zzj();
        }
        this.zza.zzi(zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmj
    public final zzav zzj() {
        zzmj zzmjVar = this.zzd;
        return zzmjVar != null ? zzmjVar.zzj() : this.zza.zzj();
    }
}
