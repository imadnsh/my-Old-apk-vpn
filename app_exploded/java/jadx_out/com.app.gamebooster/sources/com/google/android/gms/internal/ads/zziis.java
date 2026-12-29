package com.google.android.gms.internal.ads;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zziis {
    private static final zziis zza = new zziis();
    private final ConcurrentMap zzb = new ConcurrentHashMap();

    private zziis() {
        zzigv.zza();
    }

    public static zziis zza() {
        return zza;
    }

    private <T extends zzihc> zziiz<T> zzc(Class<T> cls) {
        Class<T> cls2;
        zziiz<T> zzm;
        int i = zzifk.zza;
        if (!zzihc.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            zziig zziigVar = (zziig) zzihc.zzbu(cls.asSubclass(zzihc.class)).zzbs();
            if (zziigVar.zza()) {
                zzm = zziim.zzh(zzija.zzC(), zzigp.zza(), zziigVar.zzb());
                cls2 = cls;
            } else {
                cls2 = cls;
                zzm = zziil.zzm(cls2, zziigVar, zziip.zza(), zzihz.zza(), zzija.zzC(), zziigVar.zzc() + (-1) != 1 ? zzigp.zza() : null, zziif.zza());
            }
            zziiz<T> zziizVar = (zziiz) this.zzb.putIfAbsent(cls2, zzm);
            return zziizVar != null ? zziizVar : zzm;
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    public final zziiz zzb(Class cls) {
        Object obj = this.zzb.get(cls);
        return obj == null ? zzc(cls) : (zziiz) obj;
    }
}
