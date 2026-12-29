package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzepd implements zzenj {
    private final Context zza;
    private final zzdor zzb;
    private final VersionInfoParcel zzc;
    private final Executor zzd;

    public zzepd(Context context, VersionInfoParcel versionInfoParcel, zzdor zzdorVar, Executor executor) {
        this.zza = context;
        this.zzc = versionInfoParcel;
        this.zzb = zzdorVar;
        this.zzd = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String jSONObject = zzflqVar.zzv.toString();
        String zzm = com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs);
        zzfnhVar.zzh(this.zza, zzfmjVar.zzd, jSONObject, zzm, (zzbwm) zzengVar.zzc);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdnl zzd = this.zzb.zzd(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdno(new zzepc(this, zzengVar, zzflqVar), null));
        zzd.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzd);
        ((zzeos) zzengVar.zzc).zzb(zzd.zzf());
        return zzd.zzh();
    }

    public final /* synthetic */ VersionInfoParcel zzc() {
        return this.zzc;
    }
}
