package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhcw extends zzhcy {
    public zzhcw(ListenableFuture listenableFuture, Class cls, zzhdo zzhdoVar) {
        super(listenableFuture, cls, zzhdoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcy
    public final /* synthetic */ void zze(Object obj) {
        zzk((ListenableFuture) obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhcy
    public final /* bridge */ /* synthetic */ Object zzf(Object obj, Throwable th) throws Exception {
        zzhdo zzhdoVar = (zzhdo) obj;
        ListenableFuture zza = zzhdoVar.zza(th);
        zzgvz.zzk(zza, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", zzhdoVar);
        return zza;
    }
}
