package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfzc implements Runnable {
    final /* synthetic */ zzfzh zza;

    public zzfzc(zzfzh zzfzhVar) {
        Objects.requireNonNull(zzfzhVar);
        this.zza = zzfzhVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh().zzc();
    }
}
