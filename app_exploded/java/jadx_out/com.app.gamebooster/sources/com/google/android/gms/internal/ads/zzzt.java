package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzzt implements zzzm {
    private final zzzm zza;
    private final long zzb;

    public zzzt(zzzm zzzmVar, long j) {
        this.zza = zzzmVar;
        this.zzb = j;
    }

    public final zzzm zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final boolean zzc() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final void zzd() throws IOException {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zze(zzme zzmeVar, zzjc zzjcVar, int i) {
        int zze = this.zza.zze(zzmeVar, zzjcVar, i);
        if (zze != -4) {
            return zze;
        }
        zzjcVar.zzd += this.zzb;
        return -4;
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zzf(long j) {
        return this.zza.zzf(j - this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzzm
    public final int zzg() {
        return this.zza.zzg();
    }
}
