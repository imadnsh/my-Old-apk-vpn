package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class zzepr implements zzenj {
    private final Context zza;
    private final zzdpn zzb;
    private final Executor zzc;

    public zzepr(Context context, zzdpn zzdpnVar, Executor executor) {
        this.zza = context;
        this.zzb = zzdpnVar;
        this.zzc = executor;
    }

    private static final boolean zzc(zzfmb zzfmbVar, int i) {
        return zzfmbVar.zza.zza.zzh.contains(Integer.toString(i));
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        String jSONObject = zzflqVar.zzv.toString();
        String zzm = com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs);
        zzfnhVar.zzo(this.zza, zzfmjVar.zzd, jSONObject, zzm, (zzbwm) zzengVar.zzc, zzfmjVar.zzj, zzfmjVar.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        zzdre zzag;
        zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        zzbwr zzD = zzfnhVar.zzD();
        zzbws zzE = zzfnhVar.zzE();
        zzbwv zzu = zzfnhVar.zzu();
        if (zzu != null && zzc(zzfmbVar, 6)) {
            zzag = zzdre.zzaf(zzu);
        } else if (zzD != null && zzc(zzfmbVar, 6)) {
            zzag = zzdre.zzai(zzD);
        } else if (zzD != null && zzc(zzfmbVar, 2)) {
            zzag = zzdre.zzah(zzD);
        } else if (zzE != null && zzc(zzfmbVar, 6)) {
            zzag = zzdre.zzaj(zzE);
        } else {
            if (zzE == null || !zzc(zzfmbVar, 1)) {
                throw new zzeqs(1, "No native ad mappers");
            }
            zzag = zzdre.zzag(zzE);
        }
        if (zzag != null) {
            zzfmj zzfmjVar = zzfmbVar.zza.zza;
            if (zzfmjVar.zzh.contains(Integer.toString(zzag.zzx()))) {
                zzdrg zze = this.zzb.zze(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzdrp(zzag), new zzdti(zzE, zzD, zzu));
                ((zzeos) zzengVar.zzc).zzb(zze.zzf());
                zze.zza().zzq(new zzcue(zzfnhVar), this.zzc);
                return zze.zzh();
            }
        }
        throw new zzeqs(1, "No corresponding native ad listener");
    }
}
