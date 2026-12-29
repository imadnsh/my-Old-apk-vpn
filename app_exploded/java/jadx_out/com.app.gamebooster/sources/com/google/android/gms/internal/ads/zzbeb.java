package com.google.android.gms.internal.ads;

import android.view.View;
import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbeb extends zzbee {
    private final View zzh;

    public zzbeb(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2, View view) {
        super(zzbcrVar, "VzDqK2Qhy8m7H6PB3RHMrYQm7t7BOqRME2wj8aNqSR2BjSd40n1j7ifz58mO7qiY", "hfynBEe6dOlNQP0Wi5l4Y33EmMRACcuQi8Wz4tphvls=", zzayjVar, i, 57);
        this.zzh = view;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        View view = this.zzh;
        if (view != null) {
            Boolean bool = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzez);
            Boolean bool2 = (Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmM);
            zzbcv zzbcvVar = new zzbcv((String) this.zze.invoke(null, view, this.zza.zzb().getResources().getDisplayMetrics(), bool, bool2));
            zzazi zza = zzazj.zza();
            zza.zzb(zzbcvVar.zza.longValue());
            zza.zzc(zzbcvVar.zzb.longValue());
            zza.zzd(zzbcvVar.zzc.longValue());
            if (bool2.booleanValue()) {
                zza.zza(zzbcvVar.zze.longValue());
            }
            if (bool.booleanValue()) {
                zza.zze(zzbcvVar.zzd.longValue());
            }
            this.zzd.zzP((zzazj) zza.zzbu());
        }
    }
}
