package com.google.android.gms.internal.ads;

import android.os.Handler;
import java.util.Objects;
import java.util.concurrent.Executor;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzatp implements Executor {
    final /* synthetic */ Handler zza;

    public zzatp(zzatr zzatrVar, Handler handler) {
        this.zza = handler;
        Objects.requireNonNull(zzatrVar);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.zza.post(runnable);
    }
}
