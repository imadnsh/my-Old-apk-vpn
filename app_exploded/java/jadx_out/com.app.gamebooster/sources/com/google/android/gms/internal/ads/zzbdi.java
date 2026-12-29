package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdi extends zzbee {
    private final long zzh;

    public zzbdi(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, long j, int i, int i2) {
        super(zzbcrVar, "GN3pwajeSKC9vStuq8/7toSg5Hl8NuHCGYd/lap9KB2W9wK7JFaYvfpiW9ms3dza", "qP7oA5YZCnlM0GasGhjRykxMC65mV5SDJ64BQ3cUrQM=", zzayjVar, i, 25);
        this.zzh = j;
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        long longValue = ((Long) this.zze.invoke(null, null)).longValue();
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            try {
                zzayjVar.zzaj(longValue);
                long j = this.zzh;
                if (j != 0) {
                    zzayjVar.zzk(longValue - j);
                    zzayjVar.zzn(j);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
