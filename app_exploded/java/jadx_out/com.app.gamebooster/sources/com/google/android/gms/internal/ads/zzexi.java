package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzexi implements zzfdv {
    final zzcgh zza;
    AppSetIdClient zzb;
    private final ScheduledExecutorService zzc;
    private final zzher zzd;
    private final Context zze;

    public zzexi(Context context, zzcgh zzcghVar, ScheduledExecutorService scheduledExecutorService, zzher zzherVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzef)).booleanValue()) {
            this.zzb = AppSet.getClient(context);
        }
        this.zze = context;
        this.zza = zzcghVar;
        this.zzc = scheduledExecutorService;
        this.zzd = zzherVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeb)).booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeg)).booleanValue()) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzec)).booleanValue()) {
                    return zzheh.zzk(zzgfk.zza(this.zzb.getAppSetIdInfo(), null), zzexh.zza, zzcgv.zzh);
                }
                Task<AppSetIdInfo> zzb = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzef)).booleanValue() ? zzfno.zzb(this.zze) : this.zzb.getAppSetIdInfo();
                if (zzb == null) {
                    return zzheh.zza(new zzexj(null, -1));
                }
                ListenableFuture zzj = zzheh.zzj(zzgfk.zza(zzb, null), zzexf.zza, zzcgv.zzh);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzed)).booleanValue()) {
                    zzj = zzheh.zzi(zzj, ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzee)).longValue(), TimeUnit.MILLISECONDS, this.zzc);
                }
                return zzheh.zzg(zzj, Exception.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzexg
                    @Override // com.google.android.gms.internal.ads.zzgvq
                    public final /* synthetic */ Object apply(Object obj) {
                        zzexi.this.zza.zzh((Exception) obj, "AppSetIdInfoSignal");
                        return new zzexj(null, -1);
                    }
                }, this.zzd);
            }
        }
        return zzheh.zza(new zzexj(null, -1));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 11;
    }
}
