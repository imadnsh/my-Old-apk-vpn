package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzenv implements zzenj {
    private final Context zza;
    private final zzcwe zzb;

    public zzenv(Context context, zzcwe zzcweVar) {
        this.zza = context;
        this.zzb = zzcweVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            zzbyfVar.zzs(zzflqVar.zzU, zzflqVar.zzv.toString(), zzfmbVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzenu(zzengVar, null), (zzbwm) zzengVar.zzc);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading an app open RTB ad", e);
            throw new zzfmq(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzepb zzepbVar = new zzepb(zzflqVar, (zzbyf) zzengVar.zzb, AdFormat.APP_OPEN_AD);
        zzcwb zzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(zzepbVar, null), new zzcwc(zzflqVar.zzaa));
        zzepbVar.zzc(zzf.zzd());
        ((zzeos) zzengVar.zzc).zzb(zzf.zzg());
        return zzf.zzh();
    }
}
