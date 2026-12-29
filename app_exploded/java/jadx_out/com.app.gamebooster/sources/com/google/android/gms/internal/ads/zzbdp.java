package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdp extends zzbee {
    private final zzbbu zzh;
    private final long zzi;
    private final long zzj;

    public zzbdp(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2, zzbbu zzbbuVar, long j, long j2) {
        super(zzbcrVar, "doPNhtWFgjK86AYDqjLnkjmRU6pVmlnTYvKAFVlvd1J+haSnVQfplqwhHFumdMPj", "JZhG+MCqbcF5vZPXuiPwkxfhXvLZOSaUPhCvw50g47U=", zzayjVar, i, 11);
        this.zzh = zzbbuVar;
        this.zzi = j;
        this.zzj = j2;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzbbu zzbbuVar = this.zzh;
        if (zzbbuVar != null) {
            zzbbs zzbbsVar = new zzbbs((String) this.zze.invoke(null, zzbbuVar.zzb(), Long.valueOf(this.zzi), Long.valueOf(this.zzj)));
            zzayj zzayjVar = this.zzd;
            synchronized (zzayjVar) {
                try {
                    zzayjVar.zzf(zzbbsVar.zza.longValue());
                    if (zzbbsVar.zzb.longValue() >= 0) {
                        zzayjVar.zzab(zzbbsVar.zzb.longValue());
                    }
                    if (zzbbsVar.zzc.longValue() >= 0) {
                        zzayjVar.zzac(zzbbsVar.zzc.longValue());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
