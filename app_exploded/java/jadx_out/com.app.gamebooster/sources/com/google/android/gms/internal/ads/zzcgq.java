package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzcgq {
    private zzher zza;
    private zzeaw zzb;
    private Context zzc;
    private final AtomicBoolean zzd = new AtomicBoolean(false);
    private final AtomicBoolean zze = new AtomicBoolean(false);
    private long zzf = -1;
    private long zzg = -1;

    public final void zza(zzher zzherVar, zzeaw zzeawVar, Context context) {
        if (this.zzd.getAndSet(true)) {
            return;
        }
        this.zza = zzherVar;
        this.zzb = zzeawVar;
        this.zzf = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpP)).longValue();
        this.zzg = ((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpQ)).longValue();
        this.zzc = context;
    }

    public final void zzb() {
        zzher zzherVar;
        if (!this.zzd.get() || this.zzf < 0 || this.zzg < 0 || !this.zze.compareAndSet(false, true) || (zzherVar = this.zza) == null) {
            return;
        }
        zzherVar.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcgo
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzcgq.this.zzc();
            }
        });
    }

    public final /* synthetic */ void zzc() {
        zzeaw zzeawVar;
        ActivityManager.MemoryInfo zze;
        while (this.zze.get()) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcgn
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    atomicBoolean.getAndSet(true);
                }
            });
            try {
                Thread.sleep(this.zzf);
                if (!atomicBoolean.get()) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpR)).booleanValue() && (zzeawVar = this.zzb) != null) {
                        zzeav zza = zzeawVar.zza();
                        zza.zzc("action", "panr");
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzqt)).booleanValue() && (zze = com.google.android.gms.ads.internal.util.client.zzf.zze(this.zzc)) != null) {
                            zza.zzc("mem_avl", String.valueOf(zze.availMem));
                            zza.zzc("mem_tt", String.valueOf(zze.totalMem));
                            zza.zzc("low_m", true != zze.lowMemory ? "0" : "1");
                        }
                        zza.zzf();
                    }
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpS)).booleanValue()) {
                        StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                        zzcgp zzcgpVar = new zzcgp("Potential ANR detected");
                        zzcgpVar.setStackTrace(stackTrace);
                        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpT)).booleanValue()) {
                            zzcbc.zzc(this.zzc).zzi(zzcgpVar, "AnrWatchdog", ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpU)).intValue() / 100.0f);
                        } else {
                            com.google.android.gms.ads.internal.zzt.zzh().zzh(zzcgpVar, "AnrWatchdog");
                        }
                    }
                }
                do {
                    try {
                        Thread.sleep(this.zzg);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                } while (!atomicBoolean.get());
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
