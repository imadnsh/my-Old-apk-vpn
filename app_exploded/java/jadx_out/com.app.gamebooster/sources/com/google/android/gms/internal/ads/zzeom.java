package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.view.View;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzeom implements zzenj {
    private final Context zza;
    private final zzcxv zzb;
    private View zzc;
    private zzbwp zzd;

    public zzeom(Context context, zzcxv zzcxvVar) {
        this.zza = context;
        this.zzb = zzcxvVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final void zza(zzfmb zzfmbVar, zzflq zzflqVar, zzeng zzengVar) throws zzfmq {
        try {
            zzbyf zzbyfVar = (zzbyf) zzengVar.zzb;
            zzbyfVar.zzo(zzflqVar.zzZ);
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
                String str = zzflqVar.zzU;
                String jSONObject = zzflqVar.zzv.toString();
                zzfmj zzfmjVar = zzfmbVar.zza.zza;
                zzbyfVar.zzq(str, jSONObject, zzfmjVar.zzd, ObjectWrapper.wrap(this.zza), new zzeol(this, zzengVar, null), (zzbwm) zzengVar.zzc, zzfmjVar.zzf);
                return;
            }
            String str2 = zzflqVar.zzU;
            String jSONObject2 = zzflqVar.zzv.toString();
            zzfmj zzfmjVar2 = zzfmbVar.zza.zza;
            zzbyfVar.zzi(str2, jSONObject2, zzfmjVar2.zzd, ObjectWrapper.wrap(this.zza), new zzeol(this, zzengVar, null), (zzbwm) zzengVar.zzc, zzfmjVar2.zzf);
        } catch (RemoteException e) {
            throw new zzfmq(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzenj
    public final /* bridge */ /* synthetic */ Object zzb(zzfmb zzfmbVar, final zzflq zzflqVar, final zzeng zzengVar) throws zzfmq, zzeqs {
        final View view;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzjm)).booleanValue() && zzflqVar.zzag) {
            try {
                view = (View) ObjectWrapper.unwrap(this.zzd.zze());
                boolean zzf = this.zzd.zzf();
                if (view == null) {
                    throw new zzfmq(new Exception("BannerRtbAdapterWrapper interscrollerView should not be null"));
                }
                if (zzf) {
                    try {
                        view = (View) zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzeoj
                            @Override // com.google.android.gms.internal.ads.zzhdo
                            public final /* synthetic */ ListenableFuture zza(Object obj) {
                                return zzeom.this.zzc(view, zzflqVar, obj);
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
            view = this.zzc;
        }
        zzcwr zzf2 = this.zzb.zzf(new zzczo(zzfmbVar, zzflqVar, zzengVar.zza), new zzcwx(view, null, new zzcyw() { // from class: com.google.android.gms.internal.ads.zzeok
            @Override // com.google.android.gms.internal.ads.zzcyw
            public final /* synthetic */ com.google.android.gms.ads.internal.client.zzea zza() {
                try {
                    return ((zzbyf) zzeng.this.zzb).zzh();
                } catch (RemoteException e3) {
                    throw new zzfmq(e3);
                }
            }
        }, (zzflr) zzflqVar.zzu.get(0)));
        zzf2.zzk().zza(view);
        ((zzeos) zzengVar.zzc).zzb(zzf2.zzg());
        return zzf2.zzi();
    }

    public final /* synthetic */ ListenableFuture zzc(View view, zzflq zzflqVar, Object obj) {
        return zzheh.zza(zzcyk.zza(this.zza, view, zzflqVar));
    }

    public final /* synthetic */ void zzd(View view) {
        this.zzc = view;
    }

    public final /* synthetic */ void zze(zzbwp zzbwpVar) {
        this.zzd = zzbwpVar;
    }
}
