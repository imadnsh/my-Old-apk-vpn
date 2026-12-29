package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcgy {
    public static void zza(ListenableFuture listenableFuture, String str, Executor executor) {
        zzheh.zzs(listenableFuture, new zzcgw(str), executor);
    }

    public static void zzb(ListenableFuture listenableFuture, String str) {
        zzheh.zzs(listenableFuture, new zzcgx(str), zzcgv.zzh);
    }
}
