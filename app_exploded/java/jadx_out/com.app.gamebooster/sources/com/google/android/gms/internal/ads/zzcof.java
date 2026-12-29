package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.Objects;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class zzcof extends Thread {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzcog zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcof(zzcog zzcogVar, Runnable runnable, String str, Runnable runnable2) {
        super(runnable, str);
        this.zza = runnable2;
        Objects.requireNonNull(zzcogVar);
        this.zzb = zzcogVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.zzb.zza());
        this.zza.run();
    }
}
