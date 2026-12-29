package com.google.android.gms.internal.ads;

import java.util.Objects;
import p000.GD0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class zzhfb implements Runnable {
    Runnable zza;
    final /* synthetic */ zzhfc zzb;

    public /* synthetic */ zzhfb(zzhfc zzhfcVar, byte[] bArr) {
        Objects.requireNonNull(zzhfcVar);
        this.zzb = zzhfcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0054, code lost:
    
        r3 = r3 | java.lang.Thread.interrupted();
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        r12.zza.run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0094, code lost:
    
        r12.zza = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0096, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0063, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        r0 = com.google.android.gms.internal.ads.zzhfc.zza;
        r5 = r0.zza();
        r6 = java.util.logging.Level.SEVERE;
        r0 = java.lang.String.valueOf(r12.zza);
        r11 = new java.lang.StringBuilder(r0.length() + 35);
        r11.append("Exception while executing runnable ");
        r11.append(r0);
        r5.logp(r6, "com.google.common.util.concurrent.SequentialExecutor$QueueWorker", "workOnQueue", r11.toString(), (java.lang.Throwable) r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0091, code lost:
    
        r12.zza = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0047, code lost:
    
        if (r3 == false) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0049, code lost:
    
        r0 = java.lang.Thread.currentThread();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:?, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r12 = this;
            r1 = 1
            java.lang.String r2 = "Exception while executing runnable "
            r0 = 0
            r3 = r0
        L5:
            com.google.android.gms.internal.ads.zzhfc r4 = r12.zzb     // Catch: java.lang.Throwable -> L5f
            java.util.Deque r5 = r4.zzb()     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r5)     // Catch: java.lang.Throwable -> L5f
            if (r0 != 0) goto L33
            int r0 = r4.zze()     // Catch: java.lang.Throwable -> L23
            r6 = 4
            if (r0 != r6) goto L26
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L4e
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L20
        L1c:
            r0.interrupt()     // Catch: java.lang.Error -> L20
            goto L4e
        L20:
            r0 = move-exception
            goto La3
        L23:
            r0 = move-exception
            goto L97
        L26:
            long r7 = r4.zzc()     // Catch: java.lang.Throwable -> L23
            r9 = 1
            long r7 = r7 + r9
            r4.zzd(r7)     // Catch: java.lang.Throwable -> L23
            r4.zzf(r6)     // Catch: java.lang.Throwable -> L23
        L33:
            java.util.Deque r0 = r4.zzb()     // Catch: java.lang.Throwable -> L23
            java.lang.Object r0 = r0.poll()     // Catch: java.lang.Throwable -> L23
            java.lang.Runnable r0 = (java.lang.Runnable) r0     // Catch: java.lang.Throwable -> L23
            r12.zza = r0     // Catch: java.lang.Throwable -> L23
            if (r0 != 0) goto L4f
            com.google.android.gms.internal.ads.zzhfc r0 = r12.zzb     // Catch: java.lang.Throwable -> L23
            r0.zzf(r1)     // Catch: java.lang.Throwable -> L23
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            if (r3 == 0) goto L4e
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L20
            goto L1c
        L4e:
            return
        L4f:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            boolean r0 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L5f
            r3 = r3 | r0
            r4 = 0
            java.lang.Runnable r0 = r12.zza     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            r0.run()     // Catch: java.lang.Throwable -> L61 java.lang.Exception -> L63
            r12.zza = r4     // Catch: java.lang.Throwable -> L5f
        L5d:
            r0 = r1
            goto L5
        L5f:
            r0 = move-exception
            goto L99
        L61:
            r0 = move-exception
            goto L94
        L63:
            r0 = move-exception
            r10 = r0
            com.google.android.gms.internal.ads.zzhep r0 = com.google.android.gms.internal.ads.zzhfc.zza()     // Catch: java.lang.Throwable -> L61
            java.util.logging.Logger r5 = r0.zza()     // Catch: java.lang.Throwable -> L61
            java.util.logging.Level r6 = java.util.logging.Level.SEVERE     // Catch: java.lang.Throwable -> L61
            java.lang.String r7 = "com.google.common.util.concurrent.SequentialExecutor$QueueWorker"
            java.lang.String r8 = "workOnQueue"
            java.lang.Runnable r0 = r12.zza     // Catch: java.lang.Throwable -> L61
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: java.lang.Throwable -> L61
            int r9 = r0.length()     // Catch: java.lang.Throwable -> L61
            int r9 = r9 + 35
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L61
            r11.<init>(r9)     // Catch: java.lang.Throwable -> L61
            r11.append(r2)     // Catch: java.lang.Throwable -> L61
            r11.append(r0)     // Catch: java.lang.Throwable -> L61
            java.lang.String r9 = r11.toString()     // Catch: java.lang.Throwable -> L61
            r5.logp(r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L61
            r12.zza = r4     // Catch: java.lang.Throwable -> L5f
            goto L5d
        L94:
            r12.zza = r4     // Catch: java.lang.Throwable -> L5f
            throw r0     // Catch: java.lang.Throwable -> L5f
        L97:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L23
            throw r0     // Catch: java.lang.Throwable -> L5f
        L99:
            if (r3 == 0) goto La2
            java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch: java.lang.Error -> L20
            r2.interrupt()     // Catch: java.lang.Error -> L20
        La2:
            throw r0     // Catch: java.lang.Error -> L20
        La3:
            com.google.android.gms.internal.ads.zzhfc r2 = r12.zzb
            java.util.Deque r3 = r2.zzb()
            monitor-enter(r3)
            r2.zzf(r1)     // Catch: java.lang.Throwable -> Laf
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Laf
            throw r0
        Laf:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> Laf
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzhfb.run():void");
    }

    public final String toString() {
        Runnable runnable = this.zza;
        if (runnable != null) {
            String obj = runnable.toString();
            return GD0.m2530l("SequentialExecutorWorker{running=", obj, new StringBuilder(obj.length() + 34), "}");
        }
        int zze = this.zzb.zze();
        String str = zze != 1 ? zze != 2 ? zze != 3 ? zze != 4 ? "null" : "RUNNING" : "QUEUED" : "QUEUING" : "IDLE";
        return GD0.m2530l("SequentialExecutorWorker{state=", str, new StringBuilder(str.length() + 32), "}");
    }
}
