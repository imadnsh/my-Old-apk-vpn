package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeoh implements zzenj {
    private final Context zza;
    private final zzcxv zzb;
    private final Executor zzc;

    public zzeoh(Context context, zzcxv zzcxvVar, Executor executor) {
        this.zza = context;
        this.zzb = zzcxvVar;
        this.zzc = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        com.google.android.gms.ads.internal.client.zzr zzrVar;
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        com.google.android.gms.ads.internal.client.zzr zzrVar2 = zzfmjVar.zzf;
        if (zzrVar2.zzn) {
            zzrVar = new com.google.android.gms.ads.internal.client.zzr(this.zza, com.google.android.gms.ads.zzc.zzb(zzrVar2.zze, zzrVar2.zzb));
        } else {
            zzrVar = (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) ? new com.google.android.gms.ads.internal.client.zzr(this.zza, com.google.android.gms.ads.zzc.zzc(zzrVar2.zze, zzrVar2.zzb)) : zzfmp.zza(this.zza, zzflqVar.zzu);
        }
        com.google.android.gms.ads.internal.client.zzr zzrVar3 = zzrVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
            ((zzfnh) zzengVar.zzb).zzb(this.zza, zzrVar3, zzfmjVar.zzd, zzflqVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs), (zzbwm) zzengVar.zzc);
        } else {
            ((zzfnh) zzengVar.zzb).zzg(this.zza, zzrVar3, zzfmjVar.zzd, zzflqVar.zzv.toString(), com.google.android.gms.ads.internal.util.zzbp.zzm(zzflqVar.zzs), (zzbwm) zzengVar.zzc);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, final zzflq zzflqVar, zzeng zzengVar) throws zzfmq, zzeqs {
        final View zza;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
            zzbwp zzc = ((zzfnh) zzengVar.zzb).zzc();
            if (zzc == null) {
                int i = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad.");
                throw new zzfmq(new Exception("getInterscrollerAd should not be null after loadInterscrollerAd loaded ad."));
            }
            try {
                zza = (View) ObjectWrapper.unwrap(zzc.zze());
                boolean zzf = zzc.zzf();
                if (zza == null) {
                    throw new zzfmq(new Exception("BannerAdapterWrapper interscrollerView should not be null"));
                }
                if (zzf) {
                    try {
                        zza = (View) zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeof
                            @Override // com.google.android.gms.internal.ads.zzhdo
                            public final /* synthetic */ ListenableFuture zza(Object obj) {
                                return zzeoh.this.zzc(zza, zzflqVar, obj);
                            }
                        }, zzcgv.zzf).get();
                    } catch (InterruptedException | ExecutionException e) {
                        throw new zzfmq(e);
                    }
                }
            } catch (RemoteException e2) {
                throw new zzfmq(e2);
            }
        } else {
            zza = ((zzfnh) zzengVar.zzb).zza();
        }
        zzcxv zzcxvVar = this.zzb;
        zzczo zzczoVar = new zzczo(zzfmbVar, zzflqVar, zzengVar.zza);
        final zzfnh zzfnhVar = (zzfnh) zzengVar.zzb;
        Objects.requireNonNull(zzfnhVar);
        zzcwr zzf2 = zzcxvVar.zzf(zzczoVar, new zzcwx(zza, null, new zzcyw() { // from class: com.google.android.gms.internal.ads.zzeog
            @Override // com.google.android.gms.internal.ads.zzcyw
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza() {
                return zzfnh.this.zzt();
            }
        }, (zzflr) zzflqVar.zzu.get(0)));
        zzf2.zzk().zza(zza);
        zzf2.zza().zzq(new zzcue(zzfnhVar), this.zzc);
        ((zzeos) zzengVar.zzc).zzb(zzf2.zzf());
        return zzf2.zzi();
    }

    public final /* synthetic */ ListenableFuture zzc(View view, zzflq zzflqVar, Object obj) {
        return zzheh.zza(zzcyk.zza(this.zza, view, zzflqVar));
    }
}
