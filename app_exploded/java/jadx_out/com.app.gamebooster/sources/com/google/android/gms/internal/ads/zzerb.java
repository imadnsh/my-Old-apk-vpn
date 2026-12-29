package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzerb implements zzenj {
    private final Context zza;
    private final Executor zzb;
    private final zzdxc zzc;

    public zzerb(Context context, Executor executor, zzdxc zzdxcVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzdxcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            if (zzfmjVar.zzp.zza == 3) {
                ((zzfnh) zzengVar.zzb).zzx(this.zza, zzfmjVar.zzd, zzflqVar.zzv.toString(), (zzbwm) zzengVar.zzc);
            } else {
                ((zzfnh) zzengVar.zzb).zzv(this.zza, zzfmjVar.zzd, zzflqVar.zzv.toString(), (zzbwm) zzengVar.zzc);
            }
        } catch (Exception e) {
            String str = zzengVar.zza;
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Fail to load ad from adapter ".concat(String.valueOf(str)), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdwy zzf = this.zzc.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdwz(new zzera(this, zzengVar, zzflqVar)));
        zzf.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzb);
        ((zzeos) zzengVar.zzc).zzb(zzf.zzm());
        return zzf.zzh();
    }
}
