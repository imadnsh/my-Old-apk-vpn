package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzaih implements zzahr {
    final /* synthetic */ zzaij zza;
    private final long zzb;

    public zzaih(zzaij zzaijVar, long j) {
        Objects.requireNonNull(zzaijVar);
        this.zza = zzaijVar;
        this.zzb = j;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final boolean zzb() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzahr
    public final zzahp zzc(long j) {
        zzaij zzaijVar = this.zza;
        zzahp zzg = zzaijVar.zzh()[0].zzg(j);
        for (int i = 1; i < zzaijVar.zzh().length; i++) {
            zzahp zzg2 = zzaijVar.zzh()[i].zzg(j);
            if (zzg2.zza.zzc < zzg.zza.zzc) {
                zzg = zzg2;
            }
        }
        return zzg;
    }
}
