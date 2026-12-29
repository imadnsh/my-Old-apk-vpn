package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbud implements zzbqs {
    final /* synthetic */ long zza;
    final /* synthetic */ zzbux zzb;
    final /* synthetic */ zzbtt zzc;
    final /* synthetic */ zzbuy zzd;

    public zzbud(zzbuy zzbuyVar, long j, zzbux zzbuxVar, zzbtt zzbttVar) {
        this.zza = j;
        this.zzb = zzbuxVar;
        this.zzc = zzbttVar;
        Objects.requireNonNull(zzbuyVar);
        this.zzd = zzbuyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        long currentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zza;
        StringBuilder sb = new StringBuilder(String.valueOf(currentTimeMillis).length() + 42);
        sb.append("onGmsg /jsLoaded. JsLoaded latency is ");
        sb.append(currentTimeMillis);
        sb.append(" ms.");
        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Trying to acquire lock");
        zzbuy zzbuyVar = this.zzd;
        synchronized (zzbuyVar.zzg()) {
            com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock acquired");
            zzbux zzbuxVar = this.zzb;
            if (zzbuxVar.zzi() != -1 && zzbuxVar.zzi() != 1) {
                zzbuyVar.zzl(0);
                zzbtt zzbttVar = this.zzc;
                zzbttVar.zzm("/log", zzbqr.zzg);
                zzbttVar.zzm("/result", zzbqr.zzo);
                zzbuxVar.zzf(zzbttVar);
                zzbuyVar.zzj(zzbuxVar);
                com.google.android.gms.ads.internal.util.zze.zza("Successfully loaded JS Engine.");
                com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock released");
                return;
            }
            com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > /jsLoaded handler: Lock released, the promise is already settled");
        }
    }
}
