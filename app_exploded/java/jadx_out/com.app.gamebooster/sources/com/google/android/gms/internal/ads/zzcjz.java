package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcjz implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ long zzg;
    final /* synthetic */ boolean zzh;
    final /* synthetic */ int zzi;
    final /* synthetic */ int zzj;
    final /* synthetic */ zzcke zzk;

    public zzcjz(zzcke zzckeVar, String str, String str2, long j, long j2, long j3, long j4, long j5, boolean z, int i, int i2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = j;
        this.zzd = j2;
        this.zze = j3;
        this.zzf = j4;
        this.zzg = j5;
        this.zzh = z;
        this.zzi = i;
        this.zzj = i2;
        Objects.requireNonNull(zzckeVar);
        this.zzk = zzckeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap m34594l = AbstractC13186t92.m34594l("event", "precacheProgress");
        m34594l.put("src", this.zza);
        m34594l.put("cachedSrc", this.zzb);
        m34594l.put("bufferedDuration", Long.toString(this.zzc));
        m34594l.put("totalDuration", Long.toString(this.zzd));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcJ)).booleanValue()) {
            m34594l.put("qoeLoadedBytes", Long.toString(this.zze));
            m34594l.put("qoeCachedBytes", Long.toString(this.zzf));
            m34594l.put("totalBytes", Long.toString(this.zzg));
            m34594l.put("reportTime", Long.toString(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis()));
        }
        m34594l.put("cacheReady", true != this.zzh ? "0" : "1");
        m34594l.put("playerCount", Integer.toString(this.zzi));
        m34594l.put("playerPreparedCount", Integer.toString(this.zzj));
        this.zzk.zzw("onPrecacheEvent", m34594l);
    }
}
