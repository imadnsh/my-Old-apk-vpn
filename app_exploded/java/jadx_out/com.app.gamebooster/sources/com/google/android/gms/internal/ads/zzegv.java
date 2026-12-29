package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.InputStreamReader;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzegv implements zzeib {
    private static final Pattern zzh = Pattern.compile("Received error HTTP response code: (.*)");
    private final zzefw zza;
    private final zzher zzb;
    private final zzfmj zzc;
    private final ScheduledExecutorService zzd;
    private final zzeko zze;
    private final zzfrt zzf;
    private final Context zzg;

    public zzegv(Context context, zzfmj zzfmjVar, zzefw zzefwVar, zzher zzherVar, ScheduledExecutorService scheduledExecutorService, zzeko zzekoVar, zzfrt zzfrtVar) {
        this.zzg = context;
        this.zzc = zzfmjVar;
        this.zza = zzefwVar;
        this.zzb = zzherVar;
        this.zzd = scheduledExecutorService;
        this.zze = zzekoVar;
        this.zzf = zzfrtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeib
    public final ListenableFuture zza(zzcch zzcchVar) {
        Context context = this.zzg;
        ListenableFuture zza = this.zza.zza(zzcchVar);
        zzfrj zzn = zzfrj.zzn(context, 11);
        zzfrs.zzb(zza, zzn);
        ListenableFuture zzj = zzheh.zzj(zza, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzegu
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ ListenableFuture zza(Object obj) {
                return zzegv.this.zzb((zzeid) obj);
            }
        }, this.zzb);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgP)).booleanValue()) {
            zzj = zzheh.zzh(zzheh.zzi(zzj, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgQ)).intValue(), TimeUnit.SECONDS, this.zzd), TimeoutException.class, zzegt.zza, zzcgv.zzh);
        }
        zzfrs.zzd(zzj, this.zzf, zzn);
        zzheh.zzs(zzj, new zzegs(this), zzcgv.zzh);
        return zzj;
    }

    public final /* synthetic */ ListenableFuture zzb(zzeid zzeidVar) {
        return zzheh.zza(new zzfmb(new zzfly(this.zzc), zzfma.zza(new InputStreamReader(zzeidVar.zza()), zzeidVar.zzb().zzm)));
    }

    public final /* synthetic */ zzeko zzc() {
        return this.zze;
    }
}
