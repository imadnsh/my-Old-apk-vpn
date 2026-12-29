package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbea extends zzbee {
    public zzbea(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2) {
        super(zzbcrVar, "O8qfkV4xiwXPHiRd2hJ4MmfnNAmVkjY5RlomMTcyKvcjXsKUKdcw5SdTGzigSGvF", "Ho2oXpvwAH2wkTK/qQg7551UqKcxBHGQPl8v/EyXYgQ=", zzayjVar, i, 48);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        zzayj zzayjVar = this.zzd;
        zzayjVar.zzF(zzazv.ENUM_FAILURE);
        boolean booleanValue = ((Boolean) this.zze.invoke(null, this.zza.zzb())).booleanValue();
        synchronized (zzayjVar) {
            try {
                if (booleanValue) {
                    zzayjVar.zzF(zzazv.ENUM_TRUE);
                } else {
                    zzayjVar.zzF(zzazv.ENUM_FALSE);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
