package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzepu implements zzenj {
    private final Context zza;
    private final zzdpn zzb;
    private zzbwv zzc;
    private final VersionInfoParcel zzd;

    public zzepu(Context context, zzdpn zzdpnVar, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        this.zzb = zzdpnVar;
        this.zzd = versionInfoParcel;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            if (this.zzd.clientJarVersion < ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcA)).intValue()) {
                zzbyfVar.zzn(zzflqVar.zzU, zzflqVar.zzv.toString(), zzfmbVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzept(this, zzengVar, null), (zzbwm) zzengVar.zzc);
                return;
            }
            String str = zzflqVar.zzU;
            String jSONObject = zzflqVar.zzv.toString();
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            zzbyfVar.zzr(str, jSONObject, zzfmjVar.zzd, ObjectWrapper.wrap(this.zza), new zzept(this, zzengVar, null), (zzbwm) zzengVar.zzc, zzfmjVar.zzj);
        } catch (RemoteException e) {
            throw new zzfmq(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        ArrayList arrayList = zzfmbVar.zza.zza.zzh;
        if (!arrayList.contains(Integer.toString(6))) {
            throw new zzeqs(2, "Unified must be used for RTB.");
        }
        zzdre zzaf = zzdre.zzaf(this.zzc);
        if (!arrayList.contains(Integer.toString(zzaf.zzx()))) {
            throw new zzeqs(1, "No corresponding native ad listener");
        }
        zzdrg zze = this.zzb.zze(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdrp(zzaf), new zzdti(null, null, this.zzc));
        ((zzeos) zzengVar.zzc).zzb(zze.zzg());
        return zze.zzh();
    }

    public final /* synthetic */ void zzc(zzbwv zzbwvVar) {
        this.zzc = zzbwvVar;
    }
}
