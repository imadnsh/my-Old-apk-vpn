package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhpf {
    private static final zzhpf zzb = new zzhpf();
    private final ConcurrentMap zza = new ConcurrentHashMap();

    public static zzhpf zza() {
        return zzb;
    }

    public final void zzb(zzhpe zzhpeVar, Class cls) throws GeneralSecurityException {
        zzhpe zzhpeVar2 = (zzhpe) this.zza.putIfAbsent(cls, zzhpeVar);
        if (zzhpeVar2 != null && !zzhpeVar2.equals(zzhpeVar)) {
            throw new GeneralSecurityException("Different key creator for parameters class already inserted");
        }
    }
}
