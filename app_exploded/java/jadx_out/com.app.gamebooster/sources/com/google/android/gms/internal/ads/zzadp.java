package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzadp implements zzafi {
    final /* synthetic */ zzvu zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzadu zzd;

    public zzadp(zzadu zzaduVar, zzvu zzvuVar, int i, long j) {
        this.zza = zzvuVar;
        this.zzb = i;
        this.zzc = j;
        Objects.requireNonNull(zzaduVar);
        this.zzd = zzaduVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafi
    public final void zza(long j) {
        this.zzd.zzaD(this.zza, this.zzb, this.zzc, j);
    }

    @Override // com.google.android.gms.internal.ads.zzafi
    public final void zzb() {
        this.zzd.zzaA(this.zza, this.zzb, this.zzc);
    }
}
