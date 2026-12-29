package com.google.android.gms.internal.measurement;

import java.util.Objects;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p000.HP0;
import p000.T11;
import p000.V11;
import p000.Ye2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class zzqf implements Runnable {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ HP0 zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ TimeUnit zzd;

    public zzqf(zzqi zzqiVar, Runnable runnable, HP0 hp0, long j, TimeUnit timeUnit) {
        this.zza = runnable;
        this.zzb = hp0;
        this.zzc = j;
        this.zzd = timeUnit;
        Objects.requireNonNull(zzqiVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.run();
        long j = this.zzc;
        TimeUnit timeUnit = this.zzd;
        V11 v11 = (V11) this.zzb;
        v11.getClass();
        Ye2 ye2 = new Ye2(Executors.callable(this, null));
        zzpx.zza(new T11(ye2, v11.f15955b.schedule(ye2, j, timeUnit)));
    }
}
