package com.google.android.gms.internal.ads;

import android.view.View;
import com.safedk.android.analytics.brandsafety.C5626m;
import java.util.HashMap;
import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbcl implements zzgbs {
    private final zzfzz zza;
    private final zzgan zzb;
    private final zzbcy zzc;
    private final zzbck zzd;
    private final zzbbu zze;
    private final zzbda zzf;
    private final zzbcs zzg;
    private final zzbcj zzh;

    public zzbcl(zzfzz zzfzzVar, zzgan zzganVar, zzbcy zzbcyVar, zzbck zzbckVar, zzbbu zzbbuVar, zzbda zzbdaVar, zzbcs zzbcsVar, zzbcj zzbcjVar) {
        this.zza = zzfzzVar;
        this.zzb = zzganVar;
        this.zzc = zzbcyVar;
        this.zzd = zzbckVar;
        this.zze = zzbbuVar;
        this.zzf = zzbdaVar;
        this.zzg = zzbcsVar;
        this.zzh = zzbcjVar;
    }

    private final Map zzf() {
        HashMap hashMap = new HashMap();
        zzfzz zzfzzVar = this.zza;
        zzazk zzb = this.zzb.zzb();
        hashMap.put("v", zzfzzVar.zza());
        hashMap.put("gms", Boolean.valueOf(zzfzzVar.zzc()));
        hashMap.put("gv", Long.valueOf(zzb.zzg()));
        hashMap.put(C5626m.f40487w, zzb.zzd());
        hashMap.put("attts", Long.valueOf(zzb.zzj().zzb()));
        hashMap.put("att", zzb.zzj().zzg());
        hashMap.put("attkid", zzb.zzj().zzd());
        hashMap.put("up", Boolean.valueOf(this.zzd.zza()));
        hashMap.put("t", new Throwable());
        zzbcs zzbcsVar = this.zzg;
        hashMap.put("tcq", Long.valueOf(zzbcsVar.zze()));
        hashMap.put("tpq", Long.valueOf(zzbcsVar.zzd()));
        hashMap.put("tcv", Long.valueOf(zzbcsVar.zzf()));
        hashMap.put("tpv", Long.valueOf(zzbcsVar.zzg()));
        hashMap.put("tchv", Long.valueOf(zzbcsVar.zzi()));
        hashMap.put("tphv", Long.valueOf(zzbcsVar.zzh()));
        hashMap.put("tcc", Long.valueOf(zzbcsVar.zzj()));
        hashMap.put("tpc", Long.valueOf(zzbcsVar.zzk()));
        zzbbu zzbbuVar = this.zze;
        if (zzbbuVar != null) {
            hashMap.put("nt", Long.valueOf(zzbbuVar.zzc()));
        }
        zzbda zzbdaVar = this.zzf;
        hashMap.put("vs", Long.valueOf(zzbdaVar.zzc()));
        hashMap.put("vf", Long.valueOf(zzbdaVar.zzd()));
        return hashMap;
    }

    public final void zza(View view) {
        this.zzc.zza(view);
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzb() {
        return zzf();
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzc() {
        Map zzf = zzf();
        zzf.put(C5626m.f40432B, this.zzh.zzb());
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zzd() {
        zzbcy zzbcyVar = this.zzc;
        Map zzf = zzf();
        zzf.put("lts", Long.valueOf(zzbcyVar.zzc()));
        return zzf;
    }

    @Override // com.google.android.gms.internal.ads.zzgbs
    public final Map zze() {
        HashMap hashMap = new HashMap();
        hashMap.put("t", new Throwable());
        return hashMap;
    }
}
