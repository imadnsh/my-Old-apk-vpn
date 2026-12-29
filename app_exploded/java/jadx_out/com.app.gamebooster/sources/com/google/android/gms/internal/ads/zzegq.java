package com.google.android.gms.internal.ads;

import android.os.Binder;
import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzegq {
    private final ScheduledExecutorService zza;
    private final zzher zzb;
    private final zzher zzc;
    private final zzehp zzd;
    private final zzioz zze;

    public zzegq(ScheduledExecutorService scheduledExecutorService, zzher zzherVar, zzher zzherVar2, zzehp zzehpVar, zzioz zziozVar) {
        this.zza = scheduledExecutorService;
        this.zzb = zzherVar;
        this.zzc = zzherVar2;
        this.zzd = zzehpVar;
        this.zze = zziozVar;
    }

    public final ListenableFuture zza(final zzcch zzcchVar) {
        ListenableFuture submit;
        String str = zzcchVar.zzd;
        com.google.android.gms.ads.internal.zzt.zzc();
        if (com.google.android.gms.ads.internal.util.zzs.zzF(str)) {
            submit = zzheh.zzc(new zzeic(1));
        } else {
            submit = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziK)).booleanValue() || ((Boolean) zzbmd.zza.zze()).booleanValue()) ? this.zzc.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzegn
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    return zzegq.this.zzc(zzcchVar);
                }
            }) : this.zzd.zza(zzcchVar);
        }
        final int callingUid = Binder.getCallingUid();
        return (zzhdy) zzheh.zzh((zzhdy) zzheh.zzi(zzhdy.zzw(submit), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS, this.zza), Throwable.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzegp
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzegq.this.zzb(zzcchVar, callingUid, (Throwable) obj);
            }
        }, this.zzb);
    }

    public final /* synthetic */ ListenableFuture zzb(final zzcch zzcchVar, int i, Throwable th) {
        Bundle bundle;
        if (zzcchVar != null && (bundle = zzcchVar.zzm) != null) {
            bundle.putBoolean("ls", true);
        }
        return zzheh.zzj(((zzejt) this.zze.zzb()).zzd(zzcchVar, i), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzego
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzheh.zza(new zzeid((InputStream) obj, zzcch.this));
            }
        }, this.zzb);
    }

    public final /* synthetic */ zzeid zzc(zzcch zzcchVar) {
        return (zzeid) this.zzd.zza(zzcchVar).get(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS);
    }
}
