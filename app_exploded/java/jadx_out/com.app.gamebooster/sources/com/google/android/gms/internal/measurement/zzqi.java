package com.google.android.gms.internal.measurement;

import android.os.Process;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import p000.HP0;
import p000.InterfaceC11861l32;
import p000.T11;
import p000.V11;
import p000.Ye2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzqi implements zzqm {
    private static boolean zza;
    private final InterfaceC11861l32 zzb;
    private final int zzc;
    private final InterfaceC11861l32 zzd;

    public zzqi(InterfaceC11861l32 interfaceC11861l32, int i) {
        zzqh zzqhVar = zzqh.zza;
        this.zzb = interfaceC11861l32;
        this.zzc = Math.max(5, 10);
        this.zzd = zzqhVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzqm
    public final void zza() {
        synchronized (zzqi.class) {
            try {
                if (!zza) {
                    Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.measurement.zzqg
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzqi.this.zzb();
                        }
                    };
                    long j = this.zzc;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    HP0 hp0 = (HP0) this.zzb.get();
                    zzqf zzqfVar = new zzqf(this, runnable, hp0, j, timeUnit);
                    V11 v11 = (V11) hp0;
                    v11.getClass();
                    Ye2 ye2 = new Ye2(Executors.callable(zzqfVar, null));
                    zzpx.zza(new T11(ye2, v11.f15955b.schedule(ye2, j, timeUnit)));
                    zza = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ void zzb() {
        if (((Boolean) this.zzd.get()).booleanValue()) {
            Log.i("PhenotypeProcessReaper", "Killing process to refresh experiment configuration");
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }
}
