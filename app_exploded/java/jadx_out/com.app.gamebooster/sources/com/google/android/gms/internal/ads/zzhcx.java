package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhcx extends zzhcy {
    public zzhcx(ListenableFuture listenableFuture, Class cls, zzgvq zzgvqVar) {
        super(listenableFuture, cls, zzgvqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcy
    public final void zze(Object obj) {
        zza(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzhcy
    public final /* synthetic */ Object zzf(Object obj, Throwable th) throws Exception {
        return ((zzgvq) obj).apply(th);
    }
}
