package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzerw implements zzenj {
    private final Context zza;
    private final Executor zzb;
    private final zzdxc zzc;

    public zzerw(Context context, Executor executor, zzdxc zzdxcVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzdxcVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zze(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) {
        try {
            ((zzfnh) zzengVar.zzb).zzl(zzfmbVar.zza.zza.zzd, zzflqVar.zzv.toString());
        } catch (Exception e) {
            String str = zzengVar.zza;
            int i = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Fail to load ad from adapter ".concat(String.valueOf(str)), e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        if (zzfnhVar.zzn()) {
            zze(zzfmbVar, zzflqVar, zzengVar);
            return;
        }
        zzert zzertVar = new zzert(this, zzfmbVar, zzflqVar, zzengVar);
        zzdfm zzdfmVar = zzengVar.zzc;
        ((zzeot) zzdfmVar).zzc(zzertVar);
        Context context = this.zza;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String jSONObject = zzflqVar.zzv.toString();
        zzfnhVar.zzk(context, zzfmjVar.zzd, null, (zzcde) zzdfmVar, jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdwy zzf = this.zzc.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdwz(new zzeru(this, zzengVar, zzflqVar)));
        zzf.zza().zzq(new zzcue((zzfnh) zzengVar.zzb), this.zzb);
        zzdfj zzb = zzf.zzb();
        zzdea zzc = zzf.zzc();
        ((zzeot) zzengVar.zzc).zzb(new zzerv(this, zzf.zzi(), zzc, zzb, zzf.zzk()));
        return zzf.zzh();
    }

    public final /* synthetic */ Executor zzc() {
        return this.zzb;
    }
}
