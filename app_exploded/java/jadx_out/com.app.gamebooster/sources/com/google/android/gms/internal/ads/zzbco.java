package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class zzbco implements Runnable {
    final /* synthetic */ zzbcr zza;

    public zzbco(zzbcr zzbcrVar) {
        Objects.requireNonNull(zzbcrVar);
        this.zza = zzbcrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzr();
    }
}
