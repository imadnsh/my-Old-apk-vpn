package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class zzatm extends Thread {
    private static final boolean zza = zzaum.zzb;
    private final BlockingQueue zzb;
    private final BlockingQueue zzc;
    private final zzatk zzd;
    private volatile boolean zze = false;
    private final zzaun zzf;
    private final zzatr zzg;

    public zzatm(BlockingQueue blockingQueue, BlockingQueue blockingQueue2, zzatk zzatkVar, zzatr zzatrVar) {
        this.zzb = blockingQueue;
        this.zzc = blockingQueue2;
        this.zzd = zzatkVar;
        this.zzg = zzatrVar;
        this.zzf = new zzaun(this, blockingQueue2, zzatrVar);
    }

    private void zzc() throws InterruptedException {
        zzaua zzauaVar = (zzaua) this.zzb.take();
        zzauaVar.zzc("cache-queue-take");
        zzauaVar.zze(1);
        try {
            zzauaVar.zzl();
            zzatk zzatkVar = this.zzd;
            zzatj zza2 = zzatkVar.zza(zzauaVar.zzi());
            if (zza2 == null) {
                zzauaVar.zzc("cache-miss");
                if (!this.zzf.zzc(zzauaVar)) {
                    this.zzc.put(zzauaVar);
                }
            } else {
                long currentTimeMillis = System.currentTimeMillis();
                if (zza2.zza(currentTimeMillis)) {
                    zzauaVar.zzc("cache-hit-expired");
                    zzauaVar.zzj(zza2);
                    if (!this.zzf.zzc(zzauaVar)) {
                        this.zzc.put(zzauaVar);
                    }
                } else {
                    zzauaVar.zzc("cache-hit");
                    zzaug zzr = zzauaVar.zzr(new zzatw(200, zza2.zza, zza2.zzg, false, 0L));
                    zzauaVar.zzc("cache-hit-parsed");
                    if (!zzr.zzc()) {
                        zzauaVar.zzc("cache-parsing-failed");
                        zzatkVar.zzd(zzauaVar.zzi(), true);
                        zzauaVar.zzj(null);
                        if (!this.zzf.zzc(zzauaVar)) {
                            this.zzc.put(zzauaVar);
                        }
                    } else if (zza2.zzf < currentTimeMillis) {
                        zzauaVar.zzc("cache-hit-refresh-needed");
                        zzauaVar.zzj(zza2);
                        zzr.zzd = true;
                        if (this.zzf.zzc(zzauaVar)) {
                            this.zzg.zza(zzauaVar, zzr, null);
                        } else {
                            this.zzg.zza(zzauaVar, zzr, new zzatl(this, zzauaVar));
                        }
                    } else {
                        this.zzg.zza(zzauaVar, zzr, null);
                    }
                }
            }
            zzauaVar.zze(2);
        } catch (Throwable th) {
            zzauaVar.zze(2);
            throw th;
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (zza) {
            zzaum.zza("start new dispatcher", new Object[0]);
        }
        Process.setThreadPriority(10);
        this.zzd.zzc();
        while (true) {
            try {
                zzc();
            } catch (InterruptedException unused) {
                if (this.zze) {
                    Thread.currentThread().interrupt();
                    return;
                }
                zzaum.zzc("Ignoring spurious interrupt of CacheDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }

    public final void zza() {
        this.zze = true;
        interrupt();
    }

    public final /* synthetic */ BlockingQueue zzb() {
        return this.zzc;
    }
}
