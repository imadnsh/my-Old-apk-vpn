package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzhqm implements zzhgy {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public /* synthetic */ zzhqm(zzhql zzhqlVar, byte[] bArr) {
        this.zza = new HashMap(zzhqlVar.zze());
        this.zzb = new HashMap(zzhqlVar.zzf());
        this.zzc = new HashMap(zzhqlVar.zzg());
        this.zzd = new HashMap(zzhqlVar.zzh());
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgc zza(zzhgx zzhgxVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        Map map = this.zzb;
        String zzb = zzhgxVar.zzb();
        if (map.containsKey(zzb)) {
            return ((zzhon) map.get(zzb)).zza(zzhgxVar, zzhhgVar);
        }
        throw new GeneralSecurityException(GD0.m2530l("No Key Parser for requested key type ", zzb, new StringBuilder(String.valueOf(zzb).length() + 47), " available"));
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgx zzb(zzhgc zzhgcVar, zzhhg zzhhgVar) throws GeneralSecurityException {
        Map map = this.zza;
        if (map.containsKey(zzhgcVar.getClass())) {
            return ((zzhoq) map.get(zzhgcVar.getClass())).zza(zzhgcVar, zzhhgVar);
        }
        String valueOf = String.valueOf(zzhgcVar.getClass());
        throw new GeneralSecurityException(GD0.m2530l("No Key serializer for ", valueOf, new StringBuilder(valueOf.length() + 32), " available"));
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgz zzc(zzhgt zzhgtVar) throws GeneralSecurityException {
        Map map = this.zzc;
        if (map.containsKey(zzhgtVar.getClass())) {
            return ((zzhpu) map.get(zzhgtVar.getClass())).zza(zzhgtVar);
        }
        String valueOf = String.valueOf(zzhgtVar.getClass());
        throw new GeneralSecurityException(GD0.m2530l("No Key Format serializer for ", valueOf, new StringBuilder(valueOf.length() + 39), " available"));
    }

    @Override // com.google.android.gms.internal.ads.zzhgy
    public final zzhgt zzd(zzhgz zzhgzVar) throws GeneralSecurityException {
        Map map = this.zzd;
        String zzc = zzhgzVar.zzc();
        if (map.containsKey(zzc)) {
            return ((zzhpr) map.get(zzc)).zza(zzhgzVar);
        }
        throw new GeneralSecurityException(GD0.m2530l("No Parameters Parser for requested key type ", zzc, new StringBuilder(String.valueOf(zzc).length() + 54), " available"));
    }

    public final boolean zze(zzhgx zzhgxVar) {
        return this.zzb.containsKey(zzhgxVar.zzb());
    }

    public final boolean zzf(zzhgz zzhgzVar) {
        return this.zzd.containsKey(zzhgzVar.zzc());
    }

    public final /* synthetic */ Map zzg() {
        return this.zza;
    }

    public final /* synthetic */ Map zzh() {
        return this.zzb;
    }

    public final /* synthetic */ Map zzi() {
        return this.zzc;
    }

    public final /* synthetic */ Map zzj() {
        return this.zzd;
    }
}
