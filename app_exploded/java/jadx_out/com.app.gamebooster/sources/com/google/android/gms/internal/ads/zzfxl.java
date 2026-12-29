package com.google.android.gms.internal.ads;

import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzfxl implements Runnable {
    final /* synthetic */ float zza;
    final /* synthetic */ zzfxm zzb;

    public zzfxl(zzfxm zzfxmVar, float f) {
        this.zza = f;
        Objects.requireNonNull(zzfxmVar);
        this.zzb = zzfxmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzg().zzf(this.zza);
    }
}
