package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import com.google.common.util.concurrent.ListenableFuture;
import com.ironsource.C4933c7;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzeyj implements zzfdv {
    private final AtomicReference zza = new AtomicReference();
    private final AtomicReference zzb = new AtomicReference(Boolean.FALSE);
    private final Clock zzc;
    private final Executor zzd;
    private final zzfdv zze;
    private final long zzf;
    private final zzeaw zzg;

    public zzeyj(zzfdv zzfdvVar, long j, Clock clock, Executor executor, zzeaw zzeawVar) {
        this.zzc = clock;
        this.zze = zzfdvVar;
        this.zzf = j;
        this.zzd = executor;
        this.zzg = zzeawVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        zzeyg zzeygVar;
        zzeyg zzeygVar2;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznG)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznF)).booleanValue() && !((Boolean) this.zzb.getAndSet(Boolean.TRUE)).booleanValue()) {
                ScheduledExecutorService scheduledExecutorService = zzcgv.zzd;
                Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzeyi
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        zzeyj.this.zzc();
                    }
                };
                long j = this.zzf;
                scheduledExecutorService.scheduleWithFixedDelay(runnable, j, j, TimeUnit.MILLISECONDS);
            }
            synchronized (this) {
                try {
                    AtomicReference atomicReference = this.zza;
                    zzeygVar = (zzeyg) atomicReference.get();
                    if (zzeygVar == null) {
                        zzeyg zzeygVar3 = new zzeyg(this.zze.zza(), this.zzf, this.zzc);
                        atomicReference.set(zzeygVar3);
                        return zzeygVar3.zza;
                    }
                    if (!((Boolean) this.zzb.get()).booleanValue() && zzeygVar.zza()) {
                        ListenableFuture listenableFuture = zzeygVar.zza;
                        zzfdv zzfdvVar = this.zze;
                        zzeygVar2 = new zzeyg(zzfdvVar.zza(), this.zzf, this.zzc);
                        this.zza.set(zzeygVar2);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznH)).booleanValue()) {
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznI)).booleanValue()) {
                                zzeav zza = this.zzg.zza();
                                zza.zzc("action", "scs");
                                zza.zzc(C4933c7.f34731s1, String.valueOf(zzfdvVar.zzb()));
                                zza.zzd();
                            }
                            return listenableFuture;
                        }
                        zzeygVar = zzeygVar2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else {
            AtomicReference atomicReference2 = this.zza;
            zzeygVar = (zzeyg) atomicReference2.get();
            if (zzeygVar == null || zzeygVar.zza()) {
                zzfdv zzfdvVar2 = this.zze;
                zzeygVar2 = new zzeyg(zzfdvVar2.zza(), this.zzf, this.zzc);
                atomicReference2.set(zzeygVar2);
                zzeygVar = zzeygVar2;
            }
        }
        return zzeygVar.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return this.zze.zzb();
    }

    public final /* synthetic */ void zzc() {
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeyh
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzeyj.this.zzd();
            }
        });
    }

    public final /* synthetic */ void zzd() {
        this.zza.set(new zzeyg(this.zze.zza(), this.zzf, this.zzc));
    }
}
