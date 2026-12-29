package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.Callable;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzccm implements Callable {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzcco zzb;

    public zzccm(zzcco zzccoVar, Context context) {
        this.zza = context;
        Objects.requireNonNull(zzccoVar);
        this.zzb = zzccoVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        zzccl zza;
        zzcco zzccoVar = this.zzb;
        WeakHashMap zzb = zzccoVar.zzb();
        Context context = this.zza;
        zzccn zzccnVar = (zzccn) zzb.get(context);
        if (zzccnVar != null) {
            if (zzccnVar.zza + ((Long) zzblh.zzd.zze()).longValue() >= com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis()) {
                zza = new zzcck(context, zzccnVar.zzb).zza();
                zzccoVar.zzb().put(context, new zzccn(zzccoVar, zza));
                return zza;
            }
        }
        zza = new zzcck(context).zza();
        zzccoVar.zzb().put(context, new zzccn(zzccoVar, zza));
        return zza;
    }
}
