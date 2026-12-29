package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfvm implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ com.google.android.gms.ads.internal.client.zzdx zzb;
    final /* synthetic */ zzfvw zzc;

    public zzfvm(zzfvw zzfvwVar, long j, com.google.android.gms.ads.internal.client.zzdx zzdxVar) {
        this.zza = j;
        this.zzb = zzdxVar;
        Objects.requireNonNull(zzfvwVar);
        this.zzc = zzfvwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String zzV;
        zzfvw zzfvwVar = this.zzc;
        if (zzfvwVar.zzN() != null) {
            long j = this.zza;
            zzV = zzfvw.zzV(this.zzb);
            int zzs = zzfvwVar.zzs();
            int zzt = zzfvwVar.zzt();
            String zzM = zzfvwVar.zzM();
            zzfvwVar.zzN().zzi(j, zzV, zzfvwVar.zzP(), zzs, zzt, zzM);
        }
    }
}
