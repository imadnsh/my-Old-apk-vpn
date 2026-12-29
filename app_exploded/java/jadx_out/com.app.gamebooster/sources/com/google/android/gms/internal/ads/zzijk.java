package com.google.android.gms.internal.ads;

import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
abstract class zzijk {
    private static volatile int zza = 100;

    public abstract void zza(Object obj, int i, long j);

    public abstract void zzb(Object obj, int i, int i2);

    public abstract void zzc(Object obj, int i, long j);

    public abstract void zzd(Object obj, int i, zzifx zzifxVar);

    public abstract void zze(Object obj, int i, Object obj2);

    public abstract Object zzf();

    public abstract Object zzg(Object obj);

    public final boolean zzh(Object obj, zzigc zzigcVar, int i) throws IOException {
        int zzc = zzigcVar.zzc();
        int i2 = zzc >>> 3;
        int i3 = zzc & 7;
        if (i3 == 0) {
            zza(obj, i2, zzigcVar.zzh());
            return true;
        }
        if (i3 == 1) {
            zzc(obj, i2, zzigcVar.zzj());
            return true;
        }
        if (i3 == 2) {
            zzd(obj, i2, zzigcVar.zzq());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new zzihu("Protocol message end-group tag did not match expected tag.");
            }
            if (i3 != 5) {
                throw new zziht("Protocol message tag had invalid wire type.");
            }
            zzb(obj, i2, zzigcVar.zzk());
            return true;
        }
        Object zzf = zzf();
        int i4 = i2 << 3;
        int i5 = i + 1;
        if (i5 >= zza) {
            throw new zzihu("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (zzigcVar.zzb() != Integer.MAX_VALUE && zzh(zzf, zzigcVar, i5)) {
        }
        if ((i4 | 4) != zzigcVar.zzc()) {
            throw new zzihu("Protocol message end-group tag did not match expected tag.");
        }
        zze(obj, i2, zzg(zzf));
        return true;
    }
}
