package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzxl implements zzxr, zzxq {
    public final zzxt zza;
    private final long zzb;
    private final zzabv zzc;
    private zzxv zzd;
    private zzxr zze;
    private zzxq zzf;
    private long zzg = C1848C.TIME_UNSET;
    private boolean zzh;

    public zzxl(zzxt zzxtVar, zzabv zzabvVar, long j) {
        this.zza = zzxtVar;
        this.zzc = zzabvVar;
        this.zzb = j;
    }

    private final long zzw(long j) {
        long j2 = this.zzg;
        return j2 != C1848C.TIME_UNSET ? j2 : j;
    }

    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        return zzxrVar.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        return zzxrVar.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        zzxr zzxrVar = this.zze;
        return zzxrVar != null && zzxrVar.zzd(zzmiVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        zzxr zzxrVar = this.zze;
        return zzxrVar != null && zzxrVar.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        zzxrVar.zzf(j);
    }

    public final void zzg(long j) {
        this.zzg = j;
    }

    public final long zzh() {
        return this.zzg;
    }

    public final void zzi(zzxv zzxvVar) {
        zzgvz.zzh(this.zzd == null);
        this.zzd = zzxvVar;
    }

    public final void zzj(zzxt zzxtVar) {
        long zzw = zzw(this.zzb);
        zzxv zzxvVar = this.zzd;
        zzxvVar.getClass();
        zzxr zzH = zzxvVar.zzH(zzxtVar, this.zzc, zzw);
        this.zze = zzH;
        if (this.zzh) {
            zzH.zzr();
        }
        if (this.zzf != null) {
            this.zze.zzl(this, zzw);
        }
    }

    public final void zzk() {
        zzxr zzxrVar = this.zze;
        if (zzxrVar != null) {
            zzxv zzxvVar = this.zzd;
            zzxvVar.getClass();
            zzxvVar.zzE(zzxrVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzl(zzxq zzxqVar, long j) {
        this.zzf = zzxqVar;
        zzxr zzxrVar = this.zze;
        if (zzxrVar != null) {
            zzxrVar.zzl(this, zzw(this.zzb));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzm() throws IOException {
        zzxr zzxrVar = this.zze;
        if (zzxrVar != null) {
            zzxrVar.zzm();
            return;
        }
        zzxv zzxvVar = this.zzd;
        if (zzxvVar != null) {
            zzxvVar.zzu();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final zzzx zzn() {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        return zzxrVar.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzo(zzabk[] zzabkVarArr, boolean[] zArr, zzzm[] zzzmVarArr, boolean[] zArr2, long j) {
        long j2 = this.zzg;
        long j3 = (j2 == C1848C.TIME_UNSET || j != this.zzb) ? j : j2;
        this.zzg = C1848C.TIME_UNSET;
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        return zzxrVar.zzo(zzabkVarArr, zArr, zzzmVarArr, zArr2, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzp(long j, boolean z) {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        zzxrVar.zzp(j, false);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void zzq(zzxr zzxrVar) {
        zzxq zzxqVar = this.zzf;
        String str = zzfq.zza;
        zzxqVar.zzq(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzr() {
        this.zzh = true;
        zzxr zzxrVar = this.zze;
        if (zzxrVar != null) {
            zzxrVar.zzr();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzs() {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        return zzxrVar.zzs();
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final /* bridge */ /* synthetic */ void zzt(zzzo zzzoVar) {
        zzxq zzxqVar = this.zzf;
        String str = zzfq.zza;
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzu(long j) {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        return zzxrVar.zzu(j);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzv(long j, zznq zznqVar) {
        zzxr zzxrVar = this.zze;
        String str = zzfq.zza;
        return zzxrVar.zzv(j, zznqVar);
    }
}
