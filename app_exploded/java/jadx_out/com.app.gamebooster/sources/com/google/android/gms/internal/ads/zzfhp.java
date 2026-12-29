package com.google.android.gms.internal.ads;

import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfhp implements zzdef, zzdgb, zzfje, com.google.android.gms.ads.internal.overlay.zzr, zzdgt, zzdes, zzdmj {
    private final zzfnu zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private final AtomicReference zzh = new AtomicReference();
    private zzfhp zzi = null;

    public zzfhp(zzfnu zzfnuVar) {
        this.zza = zzfnuVar;
    }

    public static zzfhp zzn(zzfhp zzfhpVar) {
        zzfhp zzfhpVar2 = new zzfhp(zzfhpVar.zza);
        zzfhpVar2.zzi = zzfhpVar;
        return zzfhpVar2;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdA() {
    }

    @Override // com.google.android.gms.internal.ads.zzdef
    public final void zzdK(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzdK(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.zzb;
        zzfiw.zza(atomicReference, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfhe
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) {
                ((zzbhn) obj).zzc(com.google.android.gms.ads.internal.client.zze.this);
            }
        });
        zzfiw.zza(atomicReference, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfhf
            @Override // com.google.android.gms.internal.ads.zzfiv
            public final /* synthetic */ void zza(Object obj) {
                ((zzbhn) obj).zzb(com.google.android.gms.ads.internal.client.zze.this.zza);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdU() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdW() {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzdW();
        } else {
            zzfiw.zza(this.zzf, zzfha.zza);
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdX(final int i) {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzdX(i);
        } else {
            zzfiw.zza(this.zzf, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfhg
                @Override // com.google.android.gms.internal.ads.zzfiv
                public final /* synthetic */ void zza(Object obj) {
                    ((com.google.android.gms.ads.internal.overlay.zzr) obj).zzdX(i);
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdp() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdq() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdr() {
    }

    @Override // com.google.android.gms.internal.ads.zzdmj
    public final void zzdv() {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzdv();
        } else {
            zzfiw.zza(this.zzd, zzfhm.zza);
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdw() {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzdw();
        } else {
            zzfiw.zza(this.zzf, zzfhb.zza);
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdx() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdy() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdz() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzh() {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzh();
            return;
        }
        zzfiw.zza(this.zzf, zzfhc.zza);
        AtomicReference atomicReference = this.zzd;
        zzfiw.zza(atomicReference, zzfhk.zza);
        zzfiw.zza(atomicReference, zzfhl.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzdes
    public final void zzj(final com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzj(zzeVar);
        } else {
            zzfiw.zza(this.zzd, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfhh
                @Override // com.google.android.gms.internal.ads.zzfiv
                public final /* synthetic */ void zza(Object obj) {
                    ((zzbhr) obj).zzd(com.google.android.gms.ads.internal.client.zze.this);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgb
    public final void zzl() {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzl();
        } else {
            zzfiw.zza(this.zze, zzfgz.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdgt
    public final void zzm(final com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzm(zztVar);
        } else {
            zzfiw.zza(this.zzg, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfhi
                @Override // com.google.android.gms.internal.ads.zzfiv
                public final /* synthetic */ void zza(Object obj) {
                    ((com.google.android.gms.ads.internal.client.zzdq) obj).zze(com.google.android.gms.ads.internal.client.zzt.this);
                }
            });
        }
    }

    public final void zzo(zzbhn zzbhnVar) {
        this.zzb.set(zzbhnVar);
    }

    public final void zzp(zzbhr zzbhrVar) {
        this.zzd.set(zzbhrVar);
    }

    public final void zzq(com.google.android.gms.ads.internal.overlay.zzr zzrVar) {
        this.zzf.set(zzrVar);
    }

    public final void zzr(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        this.zzg.set(zzdqVar);
    }

    public final void zzs(zzfut zzfutVar) {
        this.zzh.set(zzfutVar);
    }

    public final void zzt(final zzbhk zzbhkVar) {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzt(zzbhkVar);
        } else {
            zzfiw.zza(this.zzb, new zzfiv() { // from class: com.google.android.gms.internal.ads.zzfhd
                @Override // com.google.android.gms.internal.ads.zzfiv
                public final /* synthetic */ void zza(Object obj) {
                    ((zzbhn) obj).zza(zzbhk.this);
                }
            });
        }
    }

    public final void zzu() {
        zzfhp zzfhpVar = this.zzi;
        if (zzfhpVar != null) {
            zzfhpVar.zzu();
            return;
        }
        this.zza.zzb();
        zzfiw.zza(this.zzc, zzfhj.zza);
        zzfiw.zza(this.zzd, zzfhn.zza);
        zzfiw.zza(this.zzh, zzfho.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfje
    public final void zzv(zzfje zzfjeVar) {
        this.zzi = (zzfhp) zzfjeVar;
    }
}
