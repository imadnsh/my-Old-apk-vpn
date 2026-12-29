package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfch implements zzfdv {
    private final zzfdv zza;
    private final long zzb;
    private final ScheduledExecutorService zzc;

    public zzfch(zzfdv zzfdvVar, long j, ScheduledExecutorService scheduledExecutorService) {
        this.zza = zzfdvVar;
        this.zzb = j;
        this.zzc = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        ListenableFuture zza = this.zza.zza();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdm)).booleanValue()) {
            timeUnit = TimeUnit.MICROSECONDS;
        }
        long j = this.zzb;
        if (j > 0) {
            zza = zzheh.zzi(zza, j, timeUnit, this.zzc);
        }
        return zzheh.zzh(zza, Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzfcg
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzfch.this.zzc((Throwable) obj);
            }
        }, zzcgv.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return this.zza.zzb();
    }

    public final /* synthetic */ ListenableFuture zzc(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdk)).booleanValue()) {
            zzfdv zzfdvVar = this.zza;
            zzcgh zzh = com.google.android.gms.ads.internal.zzt.zzh();
            int zzb = zzfdvVar.zzb();
            StringBuilder sb = new StringBuilder(String.valueOf(zzb).length() + 22);
            sb.append("OptionalSignalTimeout:");
            sb.append(zzb);
            zzh.zzh(th, sb.toString());
        }
        return zzheh.zza(null);
    }
}
