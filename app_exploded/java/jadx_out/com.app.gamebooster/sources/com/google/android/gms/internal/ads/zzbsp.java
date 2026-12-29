package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzbsp implements Runnable {
    final /* synthetic */ zzbss zza;

    public zzbsp(zzbss zzbssVar) {
        Objects.requireNonNull(zzbssVar);
        this.zza = zzbssVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzb();
    }
}
