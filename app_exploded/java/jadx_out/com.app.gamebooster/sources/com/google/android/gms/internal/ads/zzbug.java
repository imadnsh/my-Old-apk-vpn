package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.TimeoutException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbug implements Runnable {
    final /* synthetic */ zzbux zza;
    final /* synthetic */ zzbtt zzb;
    final /* synthetic */ ArrayList zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzbuy zze;

    public zzbug(zzbuy zzbuyVar, zzbux zzbuxVar, zzbtt zzbttVar, ArrayList arrayList, long j) {
        this.zza = zzbuxVar;
        this.zzb = zzbttVar;
        this.zzc = arrayList;
        this.zzd = j;
        Objects.requireNonNull(zzbuyVar);
        this.zze = zzbuyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String sb;
        com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Trying to acquire lock");
        zzbuy zzbuyVar = this.zze;
        synchronized (zzbuyVar.zzg()) {
            try {
                com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock acquired");
                zzbux zzbuxVar = this.zza;
                if (zzbuxVar.zzi() != -1 && zzbuxVar.zzi() != 1) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziS)).booleanValue()) {
                        zzbuxVar.zzh(new TimeoutException("Unable to fully load JS engine."), "SdkJavascriptFactory.loadJavascriptEngine.Runnable");
                    } else {
                        zzbuxVar.zzg();
                    }
                    zzher zzherVar = zzcgv.zzf;
                    final zzbtt zzbttVar = this.zzb;
                    Objects.requireNonNull(zzbttVar);
                    zzherVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbuf
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzbtt.this.zzj();
                        }
                    });
                    String valueOf = String.valueOf(com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zze));
                    int zzi = zzbuxVar.zzi();
                    int zzk = zzbuyVar.zzk();
                    ArrayList arrayList = this.zzc;
                    if (arrayList.isEmpty()) {
                        sb = ". Still waiting for the engine to be loaded";
                    } else {
                        String valueOf2 = String.valueOf(arrayList.get(0));
                        StringBuilder sb2 = new StringBuilder(valueOf2.length() + 88);
                        sb2.append(". While waiting for the /jsLoaded gmsg, observed the loadNewJavascriptEngine latency is ");
                        sb2.append(valueOf2);
                        sb = sb2.toString();
                    }
                    long currentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis() - this.zzd;
                    StringBuilder sb3 = new StringBuilder(valueOf.length() + 107 + String.valueOf(zzi).length() + 36 + String.valueOf(zzk).length() + sb.length() + 39 + String.valueOf(currentTimeMillis).length() + 26);
                    sb3.append("Could not finish the full JS engine loading in ");
                    sb3.append(valueOf);
                    sb3.append(" ms. JS engine session reference status(fullLoadTimeout) is ");
                    sb3.append(zzi);
                    sb3.append(". Update status(fullLoadTimeout) is ");
                    sb3.append(zzk);
                    sb3.append(sb);
                    sb3.append(" ms. Total latency(fullLoadTimeout) is ");
                    sb3.append(currentTimeMillis);
                    sb3.append(" ms at timeout. Rejecting.");
                    com.google.android.gms.ads.internal.util.zze.zza(sb3.toString());
                    com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released");
                    return;
                }
                com.google.android.gms.ads.internal.util.zze.zza("loadJavascriptEngine > ADMOB_UI_HANDLER.postDelayed: Lock released, the promise is already settled");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
