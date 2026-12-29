package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000.AbstractC0804Lz;
import p000.AbstractC8323vk;
import p000.MA2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhok {
    private static final Logger zza = Logger.getLogger(zzhok.class.getName());
    private static final zzhok zzd = new zzhok();
    private final ConcurrentMap zzb = new ConcurrentHashMap();
    private final ConcurrentMap zzc = new ConcurrentHashMap();

    public static zzhok zza() {
        return zzd;
    }

    private final synchronized zzhgd zzg(String str) throws GeneralSecurityException {
        ConcurrentMap concurrentMap;
        concurrentMap = this.zzb;
        if (!concurrentMap.containsKey(str)) {
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 98);
            sb.append("No key manager found for key type ");
            sb.append(str);
            sb.append(", see https://developers.google.com/tink/faq/registration_errors");
            throw new GeneralSecurityException(sb.toString());
        }
        return (zzhgd) concurrentMap.get(str);
    }

    private final synchronized void zzh(zzhgd zzhgdVar, boolean z, boolean z2) throws GeneralSecurityException {
        try {
            String zzb = zzhgdVar.zzb();
            if (z2) {
                ConcurrentMap concurrentMap = this.zzc;
                if (concurrentMap.containsKey(zzb) && !((Boolean) concurrentMap.get(zzb)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(zzb));
                }
            }
            ConcurrentMap concurrentMap2 = this.zzb;
            zzhgd zzhgdVar2 = (zzhgd) concurrentMap2.get(zzb);
            if (zzhgdVar2 != null && !zzhgdVar2.getClass().equals(zzhgdVar.getClass())) {
                zza.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(zzb));
                throw new GeneralSecurityException("typeUrl (" + zzb + ") is already registered with " + zzhgdVar2.getClass().getName() + ", cannot be re-registered with " + zzhgdVar.getClass().getName());
            }
            concurrentMap2.putIfAbsent(zzb, zzhgdVar);
            this.zzc.put(zzb, Boolean.valueOf(z2));
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzb(zzhgd zzhgdVar, boolean z) throws GeneralSecurityException {
        zzf(zzhgdVar, 1, z);
    }

    public final zzhgd zzc(String str, Class cls) throws GeneralSecurityException {
        zzhgd zzg = zzg(str);
        if (zzg.zzc().equals(cls)) {
            return zzg;
        }
        String name = cls.getName();
        String valueOf = String.valueOf(zzg.getClass());
        String obj = zzg.zzc().toString();
        StringBuilder sb = new StringBuilder(MA2.m4656e(name.length() + 53, 23, valueOf) + obj.length());
        AbstractC8323vk.m35210u(sb, "Primitive type ", name, " not supported by key manager of type ", valueOf);
        throw new GeneralSecurityException(AbstractC0804Lz.m4595l(", which only supports: ", obj, sb));
    }

    public final zzhgd zzd(String str) throws GeneralSecurityException {
        return zzg(str);
    }

    public final boolean zze(String str) {
        return ((Boolean) this.zzc.get(str)).booleanValue();
    }

    public final synchronized void zzf(zzhgd zzhgdVar, int i, boolean z) throws GeneralSecurityException {
        if (!zzhnn.zza(i)) {
            throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
        }
        zzh(zzhgdVar, false, z);
    }
}
