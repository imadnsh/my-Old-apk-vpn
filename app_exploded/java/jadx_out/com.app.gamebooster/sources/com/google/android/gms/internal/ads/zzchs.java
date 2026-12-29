package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzchs implements Runnable {
    final /* synthetic */ zzchv zza;

    public zzchs(zzchv zzchvVar) {
        Objects.requireNonNull(zzchvVar);
        this.zza = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zza;
        if (zzchvVar.zzt() != null) {
            if (!zzchvVar.zzu()) {
                zzchvVar.zzt().zzk();
                zzchvVar.zzv(true);
            }
            zzchvVar.zzt().zzc();
        }
    }
}
