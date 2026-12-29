package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfix implements zzfjh {
    private zzddk zza;

    @Override // com.google.android.gms.internal.ads.zzfjh
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzddk zzd() {
        return this.zza;
    }

    public final synchronized ListenableFuture zzb(zzfji zzfjiVar, zzfjg zzfjgVar, zzddk zzddkVar) {
        zzdac zza;
        try {
            if (zzddkVar != null) {
                this.zza = zzddkVar;
            } else {
                this.zza = (zzddk) zzfjgVar.zza(zzfjiVar.zzb).zzh();
            }
            zza = this.zza.zza();
        } catch (Throwable th) {
            throw th;
        }
        return zza.zzc(zza.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzfji zzfjiVar, zzfjg zzfjgVar, Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }
}
