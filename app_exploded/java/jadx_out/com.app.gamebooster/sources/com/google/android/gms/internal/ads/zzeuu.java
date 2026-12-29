package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzeuu implements zzevc {
    final /* synthetic */ zzeuv zza;

    public zzeuu(zzeuv zzeuvVar) {
        Objects.requireNonNull(zzeuvVar);
        this.zza = zzeuvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final void zza() {
        zzeuv zzeuvVar = this.zza;
        synchronized (zzeuvVar) {
            zzeuvVar.zzM(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzeuv zzeuvVar = this.zza;
        zzdnk zzdnkVar = (zzdnk) obj;
        synchronized (zzeuvVar) {
            zzeuvVar.zzM(zzdnkVar);
            zzeuvVar.zzL().zzj();
        }
    }
}
