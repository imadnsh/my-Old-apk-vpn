package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Tasks;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzffe implements zzfdv {
    private final zzcgh zza;
    private final ScheduledExecutorService zzb;
    private final zzher zzc;

    public zzffe(String str, zzbht zzbhtVar, zzcgh zzcghVar, ScheduledExecutorService scheduledExecutorService, zzher zzherVar) {
        this.zza = zzcghVar;
        this.zzb = scheduledExecutorService;
        this.zzc = zzherVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final ListenableFuture zza() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeb)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeg)).booleanValue()) {
                ListenableFuture zza = zzgfk.zza(Tasks.forResult(null), null);
                zzher zzherVar = this.zzc;
                ListenableFuture zzj = zzheh.zzj(zza, zzffd.zza, zzherVar);
                if (((Boolean) zzblf.zza.zze()).booleanValue()) {
                    zzj = zzheh.zzi(zzj, ((Long) zzblf.zzb.zze()).longValue(), TimeUnit.MILLISECONDS, this.zzb);
                }
                return zzheh.zzg(zzj, Exception.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzffc
                    @Override // com.google.android.gms.internal.ads.zzgvq
                    public final /* synthetic */ Object apply(Object obj) {
                        return zzffe.this.zzc((Exception) obj);
                    }
                }, zzherVar);
            }
        }
        return zzheh.zza(new zzfff(null, -1));
    }

    @Override // com.google.android.gms.internal.ads.zzfdv
    public final int zzb() {
        return 43;
    }

    public final /* synthetic */ zzfff zzc(Exception exc) {
        this.zza.zzh(exc, "AppSetIdInfoGmscoreSignal");
        return new zzfff(null, -1);
    }
}
