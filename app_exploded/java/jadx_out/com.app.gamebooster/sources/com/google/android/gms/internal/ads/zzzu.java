package com.google.android.gms.internal.ads;

import androidx.media3.common.C1848C;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzzu implements zzxr, zzxq {
    private final zzxr zza;
    private final long zzb;
    private zzxq zzc;

    public zzzu(zzxr zzxrVar, long j) {
        this.zza = zzxrVar;
        this.zzb = j;
    }

    public final zzxr zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzb() {
        long zzb = this.zza.zzb();
        if (zzb == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return zzb + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final long zzc() {
        long zzc = this.zza.zzc();
        if (zzc == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return zzc + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zzd(zzmi zzmiVar) {
        long j = zzmiVar.zza;
        long j2 = this.zzb;
        zzmh zza = zzmiVar.zza();
        zza.zza(j - j2);
        return this.zza.zzd(zza.zzd());
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final boolean zze() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzxr, com.google.android.gms.internal.ads.zzzo
    public final void zzf(long j) {
        this.zza.zzf(j - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzl(zzxq zzxqVar, long j) {
        this.zzc = zzxqVar;
        this.zza.zzl(this, j - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzm() throws IOException {
        this.zza.zzm();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final zzzx zzn() {
        return this.zza.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzo(zzabk[] zzabkVarArr, boolean[] zArr, zzzm[] zzzmVarArr, boolean[] zArr2, long j) {
        zzzm[] zzzmVarArr2 = new zzzm[zzzmVarArr.length];
        int i = 0;
        while (true) {
            zzzm zzzmVar = null;
            if (i >= zzzmVarArr.length) {
                break;
            }
            zzzt zzztVar = (zzzt) zzzmVarArr[i];
            if (zzztVar != null) {
                zzzmVar = zzztVar.zza();
            }
            zzzmVarArr2[i] = zzzmVar;
            i++;
        }
        zzxr zzxrVar = this.zza;
        long j2 = this.zzb;
        long zzo = zzxrVar.zzo(zzabkVarArr, zArr, zzzmVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < zzzmVarArr.length; i2++) {
            zzzm zzzmVar2 = zzzmVarArr2[i2];
            if (zzzmVar2 == null) {
                zzzmVarArr[i2] = null;
            } else {
                zzzm zzzmVar3 = zzzmVarArr[i2];
                if (zzzmVar3 == null || ((zzzt) zzzmVar3).zza() != zzzmVar2) {
                    zzzmVarArr[i2] = new zzzt(zzzmVar2, j2);
                }
            }
        }
        return zzo + j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzp(long j, boolean z) {
        this.zza.zzp(j - this.zzb, false);
    }

    @Override // com.google.android.gms.internal.ads.zzxq
    public final void zzq(zzxr zzxrVar) {
        zzxq zzxqVar = this.zzc;
        zzxqVar.getClass();
        zzxqVar.zzq(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final void zzr() {
        String str = zzfq.zza;
        this.zza.zzr();
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzs() {
        long zzs = this.zza.zzs();
        return zzs == C1848C.TIME_UNSET ? C1848C.TIME_UNSET : zzs + this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzzn
    public final /* bridge */ /* synthetic */ void zzt(zzzo zzzoVar) {
        zzxq zzxqVar = this.zzc;
        zzxqVar.getClass();
        zzxqVar.zzt(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzu(long j) {
        long j2 = this.zzb;
        return this.zza.zzu(j - j2) + j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxr
    public final long zzv(long j, zznq zznqVar) {
        long j2 = this.zzb;
        return this.zza.zzv(j - j2, zznqVar) + j2;
    }
}
