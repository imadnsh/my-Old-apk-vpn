package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdv extends zzbee {
    private final boolean zzh;

    public zzbdv(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2) {
        super(zzbcrVar, "+itqyWABhjkXWCrP+LwEc7+wh38E9mu5dWERZiHrTPoJ6fPCVtHVwfYISIenqwzi", "LLeJbxD3ywwWaUj9EY4DZz0z20ls4UWdNUANUE/kGMo=", zzayjVar, i, 61);
        this.zzh = zzbcrVar.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long longValue = ((Long) this.zze.invoke(null, this.zza.zzb(), Boolean.valueOf(this.zzh))).longValue();
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            zzayjVar.zzT(longValue);
        }
    }
}
