package com.google.android.gms.internal.ads;

import android.os.Looper;
import androidx.media3.common.C1848C;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzze extends zzwt implements zzyr {
    private final zzhv zza;
    private final zzym zzb;
    private final zzux zzc;
    private final int zzd;
    private boolean zze = true;
    private long zzf = C1848C.TIME_UNSET;
    private boolean zzg;
    private boolean zzh;
    private boolean zzi;
    private zziu zzj;
    private zzak zzk;
    private final zzacf zzl;

    public /* synthetic */ zzze(zzak zzakVar, zzhv zzhvVar, zzym zzymVar, zzux zzuxVar, zzacf zzacfVar, int i, boolean z, int i2, zzv zzvVar, zzgwr zzgwrVar, byte[] bArr) {
        this.zzk = zzakVar;
        this.zza = zzhvVar;
        this.zzb = zzymVar;
        this.zzc = zzuxVar;
        this.zzl = zzacfVar;
        this.zzd = i;
    }

    private final void zzv() {
        long j = this.zzf;
        boolean z = this.zzg;
        boolean z2 = this.zzh;
        zzak zzK = zzK();
        zzbf zzzqVar = new zzzq(C1848C.TIME_UNSET, C1848C.TIME_UNSET, C1848C.TIME_UNSET, j, j, 0L, 0L, z, false, false, null, zzK, z2 ? zzK.zzc : null);
        if (this.zze) {
            zzzqVar = new zzzb(this, zzzqVar);
        }
        zze(zzzqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final synchronized void zzB(zzak zzakVar) {
        this.zzk = zzakVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzE(zzxr zzxrVar) {
        ((zzza) zzxrVar).zza();
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final zzxr zzH(zzxt zzxtVar, zzabv zzabvVar, long j) {
        zzhw zza = this.zza.zza();
        zziu zziuVar = this.zzj;
        if (zziuVar != null) {
            zza.zze(zziuVar);
        }
        zzag zzagVar = zzK().zzb;
        zzagVar.getClass();
        return new zzza(zzagVar.zza, zza, this.zzb.zza(zzk()), this.zzc, zzh(zzxtVar), this.zzl, zzf(zzxtVar), this, zzabvVar, null, this.zzd, true, 0, null, zzfq.zzt(C1848C.TIME_UNSET), null);
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final synchronized zzak zzK() {
        return this.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zza(zziu zziuVar) {
        this.zzj = zziuVar;
        Looper.myLooper().getClass();
        zzk();
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzyr
    public final void zzb(long j, zzahr zzahrVar, boolean z) {
        if (this.zzi && zzahrVar.zzm()) {
            return;
        }
        this.zzi = !zzahrVar.zzm();
        if (j == C1848C.TIME_UNSET) {
            j = this.zzf;
        }
        boolean zzb = zzahrVar.zzb();
        if (!this.zze && this.zzf == j && this.zzg == zzb && this.zzh == z) {
            return;
        }
        this.zzf = j;
        this.zzg = zzb;
        this.zzh = z;
        this.zze = false;
        zzv();
    }

    @Override // com.google.android.gms.internal.ads.zzwt
    public final void zzd() {
    }

    @Override // com.google.android.gms.internal.ads.zzxv
    public final void zzu() {
    }
}
