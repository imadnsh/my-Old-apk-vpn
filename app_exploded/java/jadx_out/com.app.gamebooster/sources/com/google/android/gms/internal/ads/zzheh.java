package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzheh extends zzhej {
    public static ListenableFuture zza(Object obj) {
        return obj == null ? zzhel.zza : new zzhel(obj);
    }

    public static ListenableFuture zzb() {
        return zzhel.zza;
    }

    public static ListenableFuture zzc(Throwable th) {
        th.getClass();
        return new zzhek(th);
    }

    public static ListenableFuture zzd(Callable callable, Executor executor) {
        zzhfj zzhfjVar = new zzhfj(callable);
        executor.execute(zzhfjVar);
        return zzhfjVar;
    }

    public static ListenableFuture zze(Runnable runnable, Executor executor) {
        zzhfj zze = zzhfj.zze(runnable, null);
        executor.execute(zze);
        return zze;
    }

    public static ListenableFuture zzf(zzhdn zzhdnVar, Executor executor) {
        zzhfj zzhfjVar = new zzhfj(zzhdnVar);
        executor.execute(zzhfjVar);
        return zzhfjVar;
    }

    public static ListenableFuture zzg(ListenableFuture listenableFuture, Class cls, zzgvq zzgvqVar, Executor executor) {
        int i = zzhcy.zzd;
        zzhcx zzhcxVar = new zzhcx(listenableFuture, cls, zzgvqVar);
        listenableFuture.addListener(zzhcxVar, zzhey.zze(executor, zzhcxVar));
        return zzhcxVar;
    }

    public static ListenableFuture zzh(ListenableFuture listenableFuture, Class cls, zzhdo zzhdoVar, Executor executor) {
        int i = zzhcy.zzd;
        zzhcw zzhcwVar = new zzhcw(listenableFuture, cls, zzhdoVar);
        listenableFuture.addListener(zzhcwVar, zzhey.zze(executor, zzhcwVar));
        return zzhcwVar;
    }

    public static ListenableFuture zzi(ListenableFuture listenableFuture, long j, TimeUnit timeUnit, ScheduledExecutorService scheduledExecutorService) {
        return listenableFuture.isDone() ? listenableFuture : zzhfg.zze(listenableFuture, j, timeUnit, scheduledExecutorService);
    }

    public static ListenableFuture zzj(ListenableFuture listenableFuture, zzhdo zzhdoVar, Executor executor) {
        int i = zzhdf.zzc;
        zzhdd zzhddVar = new zzhdd(listenableFuture, zzhdoVar);
        listenableFuture.addListener(zzhddVar, zzhey.zze(executor, zzhddVar));
        return zzhddVar;
    }

    public static ListenableFuture zzk(ListenableFuture listenableFuture, zzgvq zzgvqVar, Executor executor) {
        int i = zzhdf.zzc;
        zzhde zzhdeVar = new zzhde(listenableFuture, zzgvqVar);
        listenableFuture.addListener(zzhdeVar, zzhey.zze(executor, zzhdeVar));
        return zzhdeVar;
    }

    @SafeVarargs
    public static ListenableFuture zzl(ListenableFuture... listenableFutureArr) {
        return new zzhdp(zzgzb.zzq(listenableFutureArr), true);
    }

    public static ListenableFuture zzm(Iterable iterable) {
        int i = zzgzb.zzd;
        return new zzhdp(zzgzb.zzp((Collection) iterable), true);
    }

    public static zzhef zzn(Iterable iterable) {
        int i = zzgzb.zzd;
        return new zzhef(false, zzgzb.zzp((Collection) iterable), null);
    }

    @SafeVarargs
    public static zzhef zzo(ListenableFuture... listenableFutureArr) {
        return new zzhef(true, zzgzb.zzq(listenableFutureArr), null);
    }

    public static zzhef zzp(Iterable iterable) {
        int i = zzgzb.zzd;
        iterable.getClass();
        return new zzhef(true, zzgzb.zzp((Collection) iterable), null);
    }

    public static ListenableFuture zzq(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        zzheg zzhegVar = new zzheg(listenableFuture);
        listenableFuture.addListener(zzhegVar, zzhdv.INSTANCE);
        return zzhegVar;
    }

    @SafeVarargs
    public static ListenableFuture zzr(ListenableFuture... listenableFutureArr) {
        return new zzhdp(zzgzb.zzq(listenableFutureArr), false);
    }

    public static void zzs(ListenableFuture listenableFuture, zzhed zzhedVar, Executor executor) {
        zzhedVar.getClass();
        listenableFuture.addListener(new zzhee(listenableFuture, zzhedVar), executor);
    }

    public static Object zzt(Future future) throws ExecutionException {
        if (future.isDone()) {
            return zzhfl.zza(future);
        }
        throw new IllegalStateException(zzgwq.zzd("Future was expected to be done: %s", future));
    }

    public static Object zzu(Future future) {
        try {
            return zzhfl.zza(future);
        } catch (ExecutionException e) {
            if (e.getCause() instanceof Error) {
                throw new zzhdw((Error) e.getCause());
            }
            throw new zzhfk(e.getCause());
        }
    }
}
