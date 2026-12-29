package com.google.android.gms.internal.ads;

import java.util.Map;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfmu {
    public static zzbqs zza(final zzelr zzelrVar, final zzftx zzftxVar, final zzcuo zzcuoVar, final zzdmj zzdmjVar) {
        return new zzbqs() { // from class: com.google.android.gms.internal.ads.zzfmt
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzcly zzclyVar = (zzcly) obj;
                zzbqr.zzc(map, zzdmj.this);
                String str = (String) map.get("u");
                if (str == null) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("URL missing from click GMSG.");
                } else {
                    zzelr zzelrVar2 = zzelrVar;
                    zzftx zzftxVar2 = zzftxVar;
                    zzheh.zzs(zzbqr.zza(zzclyVar, str), new zzfmr(zzclyVar, zzcuoVar, zzftxVar2, zzelrVar2), zzcgv.zza);
                }
            }
        };
    }

    public static zzbqs zzb(final zzelr zzelrVar, final zzftx zzftxVar) {
        return new zzbqs() { // from class: com.google.android.gms.internal.ads.zzfms
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzclp zzclpVar = (zzclp) obj;
                String str = (String) map.get("u");
                if (str == null) {
                    int i = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("URL missing from httpTrack GMSG.");
                    return;
                }
                zzflq zzC = zzclpVar.zzC();
                if (zzC != null && !zzC.zzai) {
                    zzftx.this.zzb(str, zzC.zzax, null, null);
                    return;
                }
                zzflt zzaC = ((zzcng) zzclpVar).zzaC();
                if (zzaC != null) {
                    zzelrVar.zze(new zzelt(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis(), zzaC.zzb, str, 2));
                } else {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler");
                }
            }
        };
    }
}
