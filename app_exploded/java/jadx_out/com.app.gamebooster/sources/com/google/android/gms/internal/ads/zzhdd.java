package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhdd extends zzhdf {
    public zzhdd(ListenableFuture listenableFuture, zzhdo zzhdoVar) {
        super(listenableFuture, zzhdoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public final /* synthetic */ void zze(Object obj) {
        zzk((ListenableFuture) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhdf
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Object obj2) throws Exception {
        zzhdo zzhdoVar = (zzhdo) obj;
        ListenableFuture zza = zzhdoVar.zza(obj2);
        zzgvz.zzk(zza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzhdoVar);
        return zza;
    }
}
