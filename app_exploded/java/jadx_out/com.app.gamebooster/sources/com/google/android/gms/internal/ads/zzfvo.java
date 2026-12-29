package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfvo implements Runnable {
    final /* synthetic */ zzfvw zza;

    public zzfvo(zzfvw zzfvwVar) {
        Objects.requireNonNull(zzfvwVar);
        this.zza = zzfvwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzL();
    }
}
