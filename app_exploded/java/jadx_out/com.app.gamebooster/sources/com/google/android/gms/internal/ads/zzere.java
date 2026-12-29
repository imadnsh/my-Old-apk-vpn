package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.dynamic.ObjectWrapper;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzere implements zzenj {
    private final Context zza;
    private final zzdxc zzb;

    public zzere(Context context, zzdxc zzdxcVar) {
        this.zza = context;
        this.zzb = zzdxcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            if (zzfmjVar.zzp.zza == 3) {
                zzbyfVar.zzp(zzflqVar.zzU, zzflqVar.zzv.toString(), zzfmjVar.zzd, ObjectWrapper.wrap(this.zza), new zzerd(this, zzengVar, null), (zzbwm) zzengVar.zzc);
            } else {
                zzbyfVar.zzl(zzflqVar.zzU, zzflqVar.zzv.toString(), zzfmjVar.zzd, ObjectWrapper.wrap(this.zza), new zzerd(this, zzengVar, null), (zzbwm) zzengVar.zzc);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a rewarded RTB ad", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzepb zzepbVar = new zzepb(zzflqVar, (zzbyf) zzengVar.zzb, AdFormat.REWARDED);
        zzdwy zzf = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdwz(zzepbVar));
        zzepbVar.zzc(zzf.zzd());
        ((zzeos) zzengVar.zzc).zzb(zzf.zzn());
        return zzf.zzh();
    }
}
