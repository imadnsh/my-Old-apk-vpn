package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzeqm implements zzhed {
    final /* synthetic */ long zza;
    final /* synthetic */ zzflt zzb;
    final /* synthetic */ zzflq zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ zzftt zze;
    final /* synthetic */ zzfmb zzf;
    final /* synthetic */ zzeqo zzg;

    public zzeqm(zzeqo zzeqoVar, long j, zzflt zzfltVar, zzflq zzflqVar, String str, zzftt zzfttVar, zzfmb zzfmbVar) {
        this.zza = j;
        this.zzb = zzfltVar;
        this.zzc = zzflqVar;
        this.zzd = str;
        this.zze = zzfttVar;
        this.zzf = zzfmbVar;
        Objects.requireNonNull(zzeqoVar);
        this.zzg = zzeqoVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzhed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zza(java.lang.Throwable r23) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzeqm.zza(java.lang.Throwable):void");
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(Object obj) {
        long j;
        zzeqo zzeqoVar = this.zzg;
        long elapsedRealtime = zzeqoVar.zzj().elapsedRealtime() - this.zza;
        synchronized (zzeqoVar) {
            try {
                if (zzeqoVar.zzn()) {
                    j = elapsedRealtime;
                    zzeqoVar.zzk().zza(this.zzb, this.zzc, 0, null, j);
                } else {
                    j = elapsedRealtime;
                }
                if (zzeqoVar.zzp()) {
                    return;
                }
                zzflq zzflqVar = this.zzc;
                if (zzeqoVar.zzi(zzflqVar)) {
                    ((zzeqn) zzeqoVar.zzm().get(zzflqVar)).zzd = j;
                } else {
                    long j2 = j;
                    j = j2;
                    zzeqoVar.zzm().put(zzflqVar, new zzeqn(this.zzd, zzflqVar.zzaf, 0, j2, null));
                }
                zzeqoVar.zzo().zzd(zzflqVar, j, null);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
