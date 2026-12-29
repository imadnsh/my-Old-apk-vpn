package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfqg {
    public static final zzfqm zza(ListenableFuture listenableFuture, Object obj, zzfqn zzfqnVar) {
        ListenableFuture listenableFuture2;
        listenableFuture2 = zzfqn.zza;
        return new zzfqm(zzfqnVar, obj, null, listenableFuture2, Collections.EMPTY_LIST, listenableFuture, null);
    }

    public static final zzfqm zzb(Callable callable, Object obj, zzfqn zzfqnVar) {
        return zzc(callable, zzfqnVar.zze(), obj, zzfqnVar);
    }

    public static final zzfqm zzc(Callable callable, zzher zzherVar, Object obj, zzfqn zzfqnVar) {
        ListenableFuture listenableFuture;
        listenableFuture = zzfqn.zza;
        return new zzfqm(zzfqnVar, obj, null, listenableFuture, Collections.EMPTY_LIST, zzherVar.submit(callable), null);
    }

    public static final zzfqm zzd(final zzfqb zzfqbVar, zzher zzherVar, Object obj, zzfqn zzfqnVar) {
        return zzc(new Callable() { // from class: com.google.android.gms.internal.ads.zzfqf
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzfqb.this.zza();
                return null;
            }
        }, zzherVar, obj, zzfqnVar);
    }
}
