package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzens implements zzenj {
    private final Context zza;
    private final zzcwe zzb;
    private final Executor zzc;

    public zzens(Context context, zzcwe zzcweVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcweVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String jSONObject = zzflqVar.zzv.toString();
        zzfnhVar.zzy(this.zza, zzfmjVar.zzd, jSONObject, (zzbwm) zzengVar.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzcwb zzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(new zzenr(this, zzengVar, zzflqVar), null), new zzcwc(zzflqVar.zzaa));
        zzf.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzc);
        ((zzeos) zzengVar.zzc).zzb(zzf.zzf());
        return zzf.zzh();
    }
}
