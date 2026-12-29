package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzepg implements zzenj {
    private final Context zza;
    private final zzdor zzb;

    public zzepg(Context context, zzdor zzdorVar) {
        this.zza = context;
        this.zzb = zzdorVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            zzbyfVar.zzj(zzflqVar.zzU, zzflqVar.zzv.toString(), zzfmbVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzepf(this, zzengVar, null), (zzbwm) zzengVar.zzc);
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a interstitial RTB ad", e);
            throw new zzfmq(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzepb zzepbVar = new zzepb(zzflqVar, (zzbyf) zzengVar.zzb, AdFormat.INTERSTITIAL);
        zzdnl zzd = this.zzb.zzd(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(zzepbVar, null));
        zzepbVar.zzc(zzd.zzd());
        ((zzeos) zzengVar.zzc).zzb(zzd.zzg());
        return zzd.zzh();
    }
}
