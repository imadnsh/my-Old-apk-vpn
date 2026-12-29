package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhql {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public zzhql() {
        this.zza = new HashMap();
        this.zzb = new HashMap();
        this.zzc = new HashMap();
        this.zzd = new HashMap();
    }

    public final zzhql zza(zzhoq zzhoqVar) throws GeneralSecurityException {
        Map map = this.zza;
        if (!map.containsKey(zzhoqVar.zzb())) {
            map.put(zzhoqVar.zzb(), zzhoqVar);
            return this;
        }
        zzhoq zzhoqVar2 = (zzhoq) map.get(zzhoqVar.zzb());
        if (zzhoqVar2.equals(zzhoqVar) && zzhoqVar.equals(zzhoqVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzhoqVar.zzb().toString()));
    }

    public final zzhql zzb(zzhon zzhonVar) throws GeneralSecurityException {
        Map map = this.zzb;
        String zzb = zzhonVar.zzb();
        if (!map.containsKey(zzb)) {
            map.put(zzb, zzhonVar);
            return this;
        }
        zzhon zzhonVar2 = (zzhon) map.get(zzb);
        if (zzhonVar2.equals(zzhonVar) && zzhonVar.equals(zzhonVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(zzb));
    }

    public final zzhql zzc(zzhpu zzhpuVar) throws GeneralSecurityException {
        Map map = this.zzc;
        if (!map.containsKey(zzhpuVar.zzb())) {
            map.put(zzhpuVar.zzb(), zzhpuVar);
            return this;
        }
        zzhpu zzhpuVar2 = (zzhpu) map.get(zzhpuVar.zzb());
        if (zzhpuVar2.equals(zzhpuVar) && zzhpuVar.equals(zzhpuVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(zzhpuVar.zzb().toString()));
    }

    public final zzhql zzd(zzhpr zzhprVar) throws GeneralSecurityException {
        Map map = this.zzd;
        String zzb = zzhprVar.zzb();
        if (!map.containsKey(zzb)) {
            map.put(zzb, zzhprVar);
            return this;
        }
        zzhpr zzhprVar2 = (zzhpr) map.get(zzb);
        if (zzhprVar2.equals(zzhprVar) && zzhprVar.equals(zzhprVar2)) {
            return this;
        }
        throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(zzb));
    }

    public final /* synthetic */ Map zze() {
        return this.zza;
    }

    public final /* synthetic */ Map zzf() {
        return this.zzb;
    }

    public final /* synthetic */ Map zzg() {
        return this.zzc;
    }

    public final /* synthetic */ Map zzh() {
        return this.zzd;
    }

    public zzhql(zzhqm zzhqmVar) {
        this.zza = new HashMap(zzhqmVar.zzg());
        this.zzb = new HashMap(zzhqmVar.zzh());
        this.zzc = new HashMap(zzhqmVar.zzi());
        this.zzd = new HashMap(zzhqmVar.zzj());
    }
}
