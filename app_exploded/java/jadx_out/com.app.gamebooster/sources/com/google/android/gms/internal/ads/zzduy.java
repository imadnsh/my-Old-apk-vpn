package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import com.ironsource.C5383v8;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzduy {
    private final Executor zza;
    private final zzcvv zzb;
    private final zzdmd zzc;
    private final zzcuo zzd;
    private final zzdcx zze;

    public zzduy(Executor executor, zzcvv zzcvvVar, zzdmd zzdmdVar, zzcuo zzcuoVar, zzdcx zzdcxVar) {
        this.zza = executor;
        this.zzc = zzdmdVar;
        this.zzb = zzcvvVar;
        this.zzd = zzcuoVar;
        this.zze = zzdcxVar;
    }

    public final void zza(final zzcly zzclyVar) {
        if (zzclyVar == null) {
            return;
        }
        zzdmd zzdmdVar = this.zzc;
        zzdmdVar.zza(zzclyVar.zzE());
        zzbfr zzbfrVar = new zzbfr() { // from class: com.google.android.gms.internal.ads.zzdux
            @Override // com.google.android.gms.internal.ads.zzbfr
            public final /* synthetic */ void zzdk(zzbfq zzbfqVar) {
                Rect rect = zzbfqVar.zzd;
                zzcly.this.zzP().zza(rect.left, rect.top, false);
            }
        };
        Executor executor = this.zza;
        zzdmdVar.zzq(zzbfrVar, executor);
        zzdmdVar.zzq(new zzbfr() { // from class: com.google.android.gms.internal.ads.zzduu
            @Override // com.google.android.gms.internal.ads.zzbfr
            public final /* synthetic */ void zzdk(zzbfq zzbfqVar) {
                HashMap hashMap = new HashMap();
                hashMap.put(C5383v8.f38077k, true != zzbfqVar.zzj ? "0" : "1");
                zzcly.this.zze("onAdVisibilityChanged", hashMap);
            }
        }, executor);
        zzcvv zzcvvVar = this.zzb;
        zzdmdVar.zzq(zzcvvVar, executor);
        zzcvvVar.zza(zzclyVar);
        zzcnx zzP = zzclyVar.zzP();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlT)).booleanValue() && zzP != null) {
            zzcuo zzcuoVar = this.zzd;
            zzP.zzc(zzcuoVar);
            zzP.zze(zzcuoVar, null, null);
        }
        zzclyVar.zzab("/trackActiveViewUnit", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzduv
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzduy.this.zzb((zzcly) obj, map);
            }
        });
        zzclyVar.zzab("/untrackActiveViewUnit", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzduw
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzduy.this.zzc((zzcly) obj, map);
            }
        });
        zzclyVar.zzP().zzJ(this.zze);
    }

    public final /* synthetic */ void zzb(zzcly zzclyVar, Map map) {
        this.zzb.zzd();
    }

    public final /* synthetic */ void zzc(zzcly zzclyVar, Map map) {
        this.zzb.zzb();
    }
}
