package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzcia implements Runnable {
    final /* synthetic */ zzcif zza;

    public zzcia(zzcif zzcifVar) {
        Objects.requireNonNull(zzcifVar);
        this.zza = zzcifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzI("surfaceDestroyed", new String[0]);
    }
}
