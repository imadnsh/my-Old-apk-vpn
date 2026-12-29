package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzbdz extends zzbee {
    private static volatile Long zzh;
    private static final Object zzi = new Object();

    public zzbdz(zzbcr zzbcrVar, String str, String str2, zzayj zzayjVar, int i, int i2) {
        super(zzbcrVar, "a1bl2YBsMX8ZEuh7Sv9mAYHDtkJKMbhmkeCE0yHazhDqHtE6BFZ+lcW5byAL/cKe", "lj7uKl20Z39le8FFlGLjX0UxKMr0Ru+oOKgfaN7408I=", zzayjVar, i, 33);
    }

    @Override // com.google.android.gms.internal.ads.zzbee
    public final void zza() throws IllegalAccessException, InvocationTargetException {
        if (zzh == null) {
            synchronized (zzi) {
                try {
                    if (zzh == null) {
                        zzh = (Long) this.zze.invoke(null, null);
                    }
                } finally {
                }
            }
        }
        zzayj zzayjVar = this.zzd;
        synchronized (zzayjVar) {
            zzayjVar.zzs(zzh.longValue());
        }
    }
}
