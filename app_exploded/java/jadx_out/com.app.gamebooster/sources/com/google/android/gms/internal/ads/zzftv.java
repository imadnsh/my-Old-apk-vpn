package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzftv implements zzhed {
    final /* synthetic */ zzfrj zza;
    final /* synthetic */ zzfrt zzb;
    final /* synthetic */ zzdgr zzc;
    final /* synthetic */ zzftx zzd;

    public zzftv(zzftx zzftxVar, zzfrj zzfrjVar, zzfrt zzfrtVar, zzdgr zzdgrVar) {
        this.zza = zzfrjVar;
        this.zzb = zzfrtVar;
        this.zzc = zzdgrVar;
        Objects.requireNonNull(zzftxVar);
        this.zzd = zzftxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzfrj zzfrjVar = this.zza;
        if (zzfrjVar == null) {
            return;
        }
        zzfrjVar.zzd(false);
        zzfrt zzfrtVar = this.zzb;
        if (zzfrtVar != null) {
            zzfrtVar.zza(zzfrjVar);
            zzfrtVar.zzh();
        } else {
            zzftx zzftxVar = this.zzd;
            zzftxVar.zze().zzb(zzfrjVar.zzm());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    @Override // com.google.android.gms.internal.ads.zzhed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final /* bridge */ /* synthetic */ void zzb(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzftv.zzb(java.lang.Object):void");
    }
}
