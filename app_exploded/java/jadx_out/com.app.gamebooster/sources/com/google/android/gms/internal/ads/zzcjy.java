package com.google.android.gms.internal.ads;

import java.util.HashMap;
import java.util.Objects;
import p000.AbstractC13186t92;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcjy implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ int zzc;
    final /* synthetic */ int zzd;
    final /* synthetic */ zzcke zze;

    public zzcjy(zzcke zzckeVar, String str, String str2, int i, int i2, boolean z) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = i;
        this.zzd = i2;
        Objects.requireNonNull(zzckeVar);
        this.zze = zzckeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HashMap m34594l = AbstractC13186t92.m34594l("event", "precacheProgress");
        m34594l.put("src", this.zza);
        m34594l.put("cachedSrc", this.zzb);
        m34594l.put("bytesLoaded", Integer.toString(this.zzc));
        m34594l.put("totalBytes", Integer.toString(this.zzd));
        m34594l.put("cacheReady", "0");
        this.zze.zzw("onPrecacheEvent", m34594l);
    }
}
