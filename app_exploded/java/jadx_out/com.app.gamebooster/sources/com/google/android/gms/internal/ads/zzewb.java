package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzewb implements zzfdv {
    private final ListenableFuture zza;
    private final Executor zzb;
    private final ScheduledExecutorService zzc;

    public zzewb(ListenableFuture listenableFuture, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = listenableFuture;
        this.zzb = executor;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        ListenableFuture listenableFuture = this.zza;
        zzewa zzewaVar = zzewa.zza;
        Executor executor = this.zzb;
        ListenableFuture zzj = zzheh.zzj(listenableFuture, zzewaVar, executor);
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzor)).intValue() > 0) {
            zzj = zzheh.zzi(zzj, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(r1)).intValue(), TimeUnit.MILLISECONDS, this.zzc);
        }
        return zzheh.zzh(zzj, Throwable.class, zzevz.zza, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 6;
    }
}
