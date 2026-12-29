package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhee implements Runnable {
    final ListenableFuture zza;
    final zzhed zzb;

    public zzhee(ListenableFuture listenableFuture, zzhed zzhedVar) {
        this.zza = listenableFuture;
        this.zzb = zzhedVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Throwable zza;
        ListenableFuture listenableFuture = this.zza;
        if ((listenableFuture instanceof zzhfm) && (zza = zzhfn.zza((zzhfm) listenableFuture)) != null) {
            this.zzb.zza(zza);
            return;
        }
        try {
            this.zzb.zzb(zzheh.zzt(listenableFuture));
        } catch (ExecutionException e) {
            this.zzb.zza(e.getCause());
        } catch (Throwable th) {
            this.zzb.zza(th);
        }
    }

    public final String toString() {
        zzgvv zzb = zzgvw.zzb(this);
        zzb.zza(this.zzb);
        return zzb.toString();
    }
}
