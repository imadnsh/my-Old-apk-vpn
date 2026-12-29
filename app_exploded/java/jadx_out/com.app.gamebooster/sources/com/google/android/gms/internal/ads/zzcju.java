package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcju implements Runnable {
    final /* synthetic */ zzcjw zza;

    public zzcju(zzcjw zzcjwVar) {
        Objects.requireNonNull(zzcjwVar);
        this.zza = zzcjwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.google.android.gms.ads.internal.zzt.zzB().zzd(this.zza);
    }
}
