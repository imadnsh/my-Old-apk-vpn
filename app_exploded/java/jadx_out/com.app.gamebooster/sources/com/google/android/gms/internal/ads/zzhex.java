package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhex extends zzhet implements zzhes {
    final ScheduledExecutorService zza;

    public zzhex(ScheduledExecutorService scheduledExecutorService) {
        super(scheduledExecutorService);
        scheduledExecutorService.getClass();
        this.zza = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzhes, java.util.concurrent.ScheduledExecutorService
    /* renamed from: zzd */
    public final zzheq schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        ScheduledExecutorService scheduledExecutorService = this.zza;
        zzhfj zze = zzhfj.zze(runnable, null);
        return new zzhev(zze, scheduledExecutorService.schedule(zze, j, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.zzhes, java.util.concurrent.ScheduledExecutorService
    /* renamed from: zze */
    public final zzheq schedule(Callable callable, long j, TimeUnit timeUnit) {
        zzhfj zzhfjVar = new zzhfj(callable);
        return new zzhev(zzhfjVar, this.zza.schedule(zzhfjVar, j, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.zzhes, java.util.concurrent.ScheduledExecutorService
    /* renamed from: zzf */
    public final zzheq scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zzhew zzhewVar = new zzhew(runnable);
        return new zzhev(zzhewVar, this.zza.scheduleAtFixedRate(zzhewVar, j, j2, timeUnit));
    }

    @Override // com.google.android.gms.internal.ads.zzhes, java.util.concurrent.ScheduledExecutorService
    /* renamed from: zzg */
    public final zzheq scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        zzhew zzhewVar = new zzhew(runnable);
        return new zzhev(zzhewVar, this.zza.scheduleWithFixedDelay(zzhewVar, j, j2, timeUnit));
    }
}
