package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.Surface;
import androidx.media3.common.C1848C;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzaea implements zzafk {
    final /* synthetic */ zzaeg zza;
    private zzgzb zzb;
    private zzv zzc;
    private long zzd;
    private long zze;
    private int zzf;

    public zzaea(zzaeg zzaegVar, Context context, int i) {
        Objects.requireNonNull(zzaegVar);
        this.zza = zzaegVar;
        zzfq.zzV(context);
        this.zzb = zzgzb.zzi();
        this.zze = C1848C.TIME_UNSET;
        zzafh zzafhVar = zzafh.zzb;
    }

    private static final void zzy(zzv zzvVar) {
        zzi zzC;
        zzt zza = zzvVar.zza();
        zzC = zzaeg.zzC(zzvVar.zzG);
        zza.zzF(zzC);
        zza.zzQ();
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zza() {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzt()) {
            zzaegVar.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzb() {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzt()) {
            zzaegVar.zzf();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzc(zzafh zzafhVar, Executor executor) {
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzd(zzv zzvVar) throws zzafj {
        return this.zza.zzi(zzvVar, 0);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zze() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzf() {
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzg(boolean z) {
        this.zze = C1848C.TIME_UNSET;
        this.zza.zzm(z);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzh(boolean z) {
        return this.zza.zzj(false);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzi() {
        zzaeg zzaegVar = this.zza;
        zzaegVar.zzA(this.zze);
        if (zzaegVar.zzy() >= zzaegVar.zzz()) {
            zzaegVar.zzk();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzj() {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final Surface zzk() {
        zzgvz.zzh(false);
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzl(zzaeh zzaehVar) {
        this.zza.zzp(zzaehVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzm(float f) {
        this.zza.zzq(f);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzn(List list) {
        if (this.zzb.equals(list)) {
            return;
        }
        this.zzb = zzgzb.zzp(list);
        zzv zzvVar = this.zzc;
        if (zzvVar != null) {
            zzy(zzvVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzo(long j) {
        this.zzd = j;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzp(Surface surface, zzez zzezVar) {
        this.zza.zzc(surface, zzezVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzq() {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzr(int i) {
        this.zza.zzr(i);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzs(int i, zzv zzvVar, long j, int i2, List list) {
        zzgvz.zzh(false);
        this.zzb = zzgzb.zzp(list);
        this.zzc = zzvVar;
        zzaeg zzaegVar = this.zza;
        zzaegVar.zzA(C1848C.TIME_UNSET);
        zzy(zzvVar);
        long j2 = this.zze;
        long j3 = -4611686018427387904L;
        if (zzaegVar.zzt()) {
            if (j2 != C1848C.TIME_UNSET) {
                j3 = j2 + 1;
            }
        } else if (j2 != C1848C.TIME_UNSET) {
            return;
        }
        long j4 = j3;
        zzaegVar.zzw().zza(j4, new zzaef(j + this.zzd, i2, j4));
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzt() {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzw().zzc() == 0) {
            zzaegVar.zzo();
            return;
        }
        zzfm zzfmVar = new zzfm(10);
        boolean z = true;
        while (zzaegVar.zzw().zzc() > 0) {
            zzaef zzaefVar = (zzaef) zzaegVar.zzw().zzd();
            zzaefVar.getClass();
            if (z) {
                int i = zzaefVar.zzb;
                if (i == 0 || i == 1) {
                    zzaefVar = new zzaef(zzaefVar.zza, 0, zzaefVar.zzc);
                } else {
                    zzaegVar.zzo();
                }
            }
            zzfmVar.zza(zzaefVar.zzc, zzaefVar);
            z = false;
        }
        zzaegVar.zzx(zzfmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final boolean zzu(long j, zzafi zzafiVar) {
        int i;
        zzgvz.zzh(false);
        long j2 = j + this.zzd;
        zzaeg zzaegVar = this.zza;
        long zzb = zzaegVar.zzv().zzb(j2);
        if (zzb == C1848C.TIME_UNSET || zzb >= zzaegVar.zzu() || (i = this.zzf) >= 2) {
            if (zzaegVar.zzs()) {
                throw null;
            }
            return false;
        }
        this.zzf = i + 1;
        zzafiVar.zzb();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzv(long j, long j2) throws zzafj {
        this.zza.zzl(j + this.zzd, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzw(boolean z) {
        zzaeg zzaegVar = this.zza;
        if (zzaegVar.zzt()) {
            zzaegVar.zzn(z);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafk
    public final void zzx() {
        this.zza.zzg();
    }
}
