package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcht implements Runnable {
    final /* synthetic */ zzchv zza;

    public zzcht(zzchv zzchvVar) {
        Objects.requireNonNull(zzchvVar);
        this.zza = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zza;
        if (zzchvVar.zzt() != null) {
            zzchvVar.zzt().zzd();
        }
    }
}
