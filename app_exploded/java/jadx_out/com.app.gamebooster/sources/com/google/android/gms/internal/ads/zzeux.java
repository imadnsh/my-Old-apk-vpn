package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzeux implements zzevc {
    final /* synthetic */ zzeuy zza;

    public zzeux(zzeuy zzeuyVar) {
        Objects.requireNonNull(zzeuyVar);
        this.zza = zzeuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final void zza() {
        synchronized (this.zza) {
        }
    }

    @Override // com.google.android.gms.internal.ads.zzevc
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcyy zzcyyVar = (zzcyy) obj;
        zzeuy zzeuyVar = this.zza;
        synchronized (zzeuyVar) {
            zzeuyVar.zze(zzcyyVar.zzn());
            zzcyyVar.zzj();
        }
    }
}
