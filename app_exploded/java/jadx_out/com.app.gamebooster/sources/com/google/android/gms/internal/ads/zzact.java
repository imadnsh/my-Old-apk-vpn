package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class zzact implements zzacu {
    final /* synthetic */ Executor zza;
    final /* synthetic */ zzdu zzb;

    public zzact(Executor executor, zzdu zzduVar) {
        this.zza = executor;
        this.zzb = zzduVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zza.execute(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzacu
    public final void zza() {
        this.zzb.zza(this.zza);
    }
}
