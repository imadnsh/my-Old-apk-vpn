package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzdpg implements zzczb {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final zzipu zzd;
    private final zzdro zze;

    public zzdpg(Map map, Map map2, Map map3, zzipu zzipuVar, zzdro zzdroVar) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = map3;
        this.zzd = zzipuVar;
        this.zze = zzdroVar;
    }

    @Override // com.google.android.gms.internal.ads.zzczb
    public final zzend zza(int i, String str) {
        zzend zza;
        zzend zzendVar = (zzend) this.zza.get(str);
        if (zzendVar != null) {
            return zzendVar;
        }
        if (i != 1) {
            if (i != 4) {
                return null;
            }
            zzepj zzepjVar = (zzepj) this.zzc.get(str);
            if (zzepjVar != null) {
                return zzczg.zza(zzepjVar);
            }
            zza = (zzend) this.zzb.get(str);
            if (zza == null) {
                return null;
            }
        } else if (this.zze.zzd() == null || (zza = ((zzczb) this.zzd.zzb()).zza(i, str)) == null) {
            return null;
        }
        return zzczg.zzb(zza);
    }
}
