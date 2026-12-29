package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzczn {
    private final Executor zza;
    private final ScheduledExecutorService zzb;
    private final ListenableFuture zzc;
    private volatile boolean zzd = true;

    public zzczn(Executor executor, ScheduledExecutorService scheduledExecutorService, ListenableFuture listenableFuture) {
        this.zza = executor;
        this.zzb = scheduledExecutorService;
        this.zzc = listenableFuture;
    }

    public final void zza(zzhed zzhedVar) {
        zzheh.zzs(this.zzc, new zzczh(this, zzhedVar), this.zza);
    }

    public final boolean zzb() {
        return this.zzd;
    }

    public final /* synthetic */ ListenableFuture zzc(zzhed zzhedVar, ListenableFuture listenableFuture, zzcyy zzcyyVar) {
        if (zzcyyVar != null) {
            zzhedVar.zzb(zzcyyVar);
        }
        return zzheh.zzi(listenableFuture, ((Long) zzbmg.zza.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
    }

    public final /* synthetic */ void zzd() {
        this.zzd = false;
    }

    public final /* synthetic */ void zze(List list, final zzhed zzhedVar) {
        if (list == null || list.isEmpty()) {
            this.zza.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzczm
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzhed.this.zza(new zzefo(3));
                }
            });
            return;
        }
        ListenableFuture zza = zzheh.zza(null);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            final ListenableFuture listenableFuture = (ListenableFuture) it.next();
            zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzczj
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ ListenableFuture zza(Object obj) {
                    zzhed.this.zza((Throwable) obj);
                    return zzheh.zza(null);
                }
            };
            Executor executor = this.zza;
            zza = zzheh.zzj(zzheh.zzh(zza, Throwable.class, zzhdoVar, executor), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzczk
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ ListenableFuture zza(Object obj) {
                    return zzczn.this.zzc(zzhedVar, listenableFuture, (zzcyy) obj);
                }
            }, executor);
        }
        zzheh.zzs(zza, new zzczi(this, zzhedVar), this.zza);
    }

    public final /* synthetic */ void zzf() {
        zzcgv.zzf.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzczl
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzczn.this.zzd();
            }
        });
    }
}
