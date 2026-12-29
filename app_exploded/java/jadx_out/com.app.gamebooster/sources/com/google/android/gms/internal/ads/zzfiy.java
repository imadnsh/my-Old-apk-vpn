package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfiy implements zzfjh {
    private final zzfjh zza;
    private zzddk zzb;

    public zzfiy(zzfjh zzfjhVar) {
        this.zza = zzfjhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    /* renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final synchronized zzddk zzd() {
        return this.zzb;
    }

    public final synchronized ListenableFuture zzb(zzfji zzfjiVar, zzfjg zzfjgVar, zzddk zzddkVar) {
        zzcch zzcchVar;
        this.zzb = zzddkVar;
        if (zzddkVar == null || (zzcchVar = zzfjiVar.zza) == null) {
            return ((zzfix) this.zza).zzb(zzfjiVar, zzfjgVar, zzddkVar);
        }
        zzdac zza = zzddkVar.zza();
        return zza.zzc(zza.zza(zzheh.zza(zzcchVar)));
    }

    @Override // com.google.android.gms.internal.ads.zzfjh
    public final /* bridge */ /* synthetic */ ListenableFuture zzc(zzfji zzfjiVar, zzfjg zzfjgVar, Object obj) {
        return zzb(zzfjiVar, zzfjgVar, null);
    }
}
