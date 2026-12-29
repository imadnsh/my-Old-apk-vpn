package com.google.android.gms.internal.ads;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import java.util.concurrent.BlockingQueue;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzatu extends Thread {
    private final BlockingQueue zza;
    private final zzatt zzb;
    private final zzatk zzc;
    private volatile boolean zzd = false;
    private final zzatr zze;

    public zzatu(BlockingQueue blockingQueue, zzatt zzattVar, zzatk zzatkVar, zzatr zzatrVar) {
        this.zza = blockingQueue;
        this.zzb = zzattVar;
        this.zzc = zzatkVar;
        this.zze = zzatrVar;
    }

    private void zzb() throws InterruptedException {
        zzaua zzauaVar = (zzaua) this.zza.take();
        SystemClock.elapsedRealtime();
        zzauaVar.zze(3);
        try {
            try {
                zzauaVar.zzc("network-queue-take");
                zzauaVar.zzl();
                TrafficStats.setThreadStatsTag(zzauaVar.zzb());
                zzatw zza = this.zzb.zza(zzauaVar);
                zzauaVar.zzc("network-http-complete");
                if (zza.zze && zzauaVar.zzq()) {
                    zzauaVar.zzd("not-modified");
                    zzauaVar.zzw();
                } else {
                    zzaug zzr = zzauaVar.zzr(zza);
                    zzauaVar.zzc("network-parse-complete");
                    zzatj zzatjVar = zzr.zzb;
                    if (zzatjVar != null) {
                        this.zzc.zzb(zzauaVar.zzi(), zzatjVar);
                        zzauaVar.zzc("network-cache-written");
                    }
                    zzauaVar.zzp();
                    this.zze.zza(zzauaVar, zzr, null);
                    zzauaVar.zzv(zzr);
                }
            } catch (zzauj e) {
                SystemClock.elapsedRealtime();
                this.zze.zzb(zzauaVar, e);
                zzauaVar.zzw();
            } catch (Exception e2) {
                zzaum.zzd(e2, "Unhandled exception %s", e2.toString());
                zzauj zzaujVar = new zzauj(e2);
                SystemClock.elapsedRealtime();
                this.zze.zzb(zzauaVar, zzaujVar);
                zzauaVar.zzw();
            }
            zzauaVar.zze(4);
        } catch (Throwable th) {
            zzauaVar.zze(4);
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(10);
        while (true) {
            try {
                zzb();
            } catch (InterruptedException unused) {
                if (this.zzd) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzaum.zzc("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void zza() {
        this.zzd = true;
        interrupt();
    }
}
