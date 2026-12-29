package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcgv {
    public static final zzher zza;
    public static final zzher zzb;
    public static final zzher zzc;
    public static final ScheduledExecutorService zzd;
    public static final zzhes zze;
    public static final zzher zzf;
    public static final ExecutorService zzg;
    public static final zzher zzh;

    static {
        ExecutorService threadPoolExecutor;
        ExecutorService executorService;
        ExecutorService executorService2;
        if (ClientLibraryUtils.isPackageSide()) {
            zzgde.zza();
            threadPoolExecutor = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new zzcgs("Default")));
        } else {
            zzbji zzbjiVar = zzbjr.zznd;
            if (com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbjiVar) != null && ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbjiVar)).booleanValue()) {
                zzbji zzbjiVar2 = zzbjr.zzne;
                if (com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbjiVar2) != null) {
                    zzbji zzbjiVar3 = zzbjr.zznf;
                    if (com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbjiVar3) != null) {
                        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbjiVar2)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbjiVar2)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcgs("Default"));
                        threadPoolExecutor2.allowCoreThreadTimeOut(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbjiVar3)).booleanValue());
                        threadPoolExecutor = threadPoolExecutor2;
                    }
                }
            }
            threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzcgs("Default"));
        }
        zza = new zzcgu(threadPoolExecutor, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorService = zzgde.zza().zzb(5, new zzcgs("Loader"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(5, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcgs("Loader"));
            threadPoolExecutor3.allowCoreThreadTimeOut(true);
            executorService = threadPoolExecutor3;
        }
        zzb = new zzcgu(executorService, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorService2 = zzgde.zza().zzd(new zzcgs("Activeview"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcgs("Activeview"));
            threadPoolExecutor4.allowCoreThreadTimeOut(true);
            executorService2 = threadPoolExecutor4;
        }
        zzc = new zzcgu(executorService2, null);
        zzcgr zzcgrVar = new zzcgr(3, new zzcgs("Schedule"));
        zzd = zzcgrVar;
        zze = zzhey.zzd(zzcgrVar);
        zzf = new zzcgu(new zzcgt(), null);
        zzg = Executors.newSingleThreadExecutor(new zzcgs("AdQualityMetrics"));
        zzh = new zzcgu(zzhey.zza(), null);
    }
}
