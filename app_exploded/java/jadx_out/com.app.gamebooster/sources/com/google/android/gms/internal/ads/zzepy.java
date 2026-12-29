package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzepy {
    private final Context zza;
    private final zzfrt zzb;
    private final Executor zzc;
    private final ScheduledExecutorService zzd;
    private final zzczb zze;
    private final zzeqo zzf;
    private final zzftt zzg;
    private final zzhfd zzh = zzhfd.zze();
    private final AtomicBoolean zzi = new AtomicBoolean();
    private zzepz zzj;
    private zzfmb zzk;

    public zzepy(Context context, zzfrt zzfrtVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzczb zzczbVar, zzeqo zzeqoVar, zzftt zzfttVar) {
        this.zza = context;
        this.zzb = zzfrtVar;
        this.zzc = executor;
        this.zzd = scheduledExecutorService;
        this.zze = zzczbVar;
        this.zzf = zzeqoVar;
        this.zzg = zzfttVar;
    }

    private final synchronized ListenableFuture zzd(zzflq zzflqVar) {
        Iterator it = zzflqVar.zza.iterator();
        while (it.hasNext()) {
            zzend zza = this.zze.zza(zzflqVar.zzb, (String) it.next());
            if (zza != null && zza.zza(this.zzk, zzflqVar)) {
                ListenableFuture zzi = zzheh.zzi(zza.zzb(this.zzk, zzflqVar), zzflqVar.zzR, TimeUnit.MILLISECONDS, this.zzd);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzky)).booleanValue()) {
                    zzfrj zzn = zzfrj.zzn(this.zza, 12);
                    zzn.zzi(zzflqVar.zzE);
                    zzn.zza();
                    zzfrs.zzd(zzi, this.zzb, zzn);
                }
                return zzi;
            }
        }
        return zzheh.zzc(new zzefo(3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzflq zzflqVar) {
        ListenableFuture zzd = zzd(zzflqVar);
        this.zzf.zze(this.zzk, zzflqVar, zzd, this.zzg);
        zzheh.zzs(zzd, new zzepx(this, zzflqVar), this.zzc);
    }

    public final synchronized ListenableFuture zza(zzfmb zzfmbVar) {
        try {
            if (!this.zzi.getAndSet(true)) {
                List list = zzfmbVar.zzb.zza;
                if (list.isEmpty()) {
                    this.zzh.zzb(new zzeqs(3, zzeqv.zzb(zzfmbVar)));
                } else {
                    this.zzk = zzfmbVar;
                    zzeqo zzeqoVar = this.zzf;
                    this.zzj = new zzepz(zzfmbVar, zzeqoVar, this.zzh);
                    zzeqoVar.zzc(list);
                    zzflq zza = this.zzj.zza();
                    while (zza != null) {
                        zzb(zza);
                        zza = this.zzj.zza();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzh;
    }

    public final /* synthetic */ zzepz zzc() {
        return this.zzj;
    }
}
