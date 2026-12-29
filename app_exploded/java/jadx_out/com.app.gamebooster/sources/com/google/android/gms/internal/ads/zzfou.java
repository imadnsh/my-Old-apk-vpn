package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayDeque;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzfou {
    private final zzfny zza;
    private final zzfor zzb;
    private final zzfnu zzc;
    private zzfpa zze;
    private int zzf = 1;
    private final ArrayDeque zzd = new ArrayDeque();

    public zzfou(zzfny zzfnyVar, zzfnu zzfnuVar, zzfor zzforVar) {
        this.zza = zzfnyVar;
        this.zzc = zzfnuVar;
        this.zzb = zzforVar;
        zzfnuVar.zza(new zzfnt() { // from class: com.google.android.gms.internal.ads.zzfot
            @Override // com.google.android.gms.internal.ads.zzfnt
            public final /* synthetic */ void zza() {
                zzfou.this.zzc();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0056, code lost:
    
        r3 = new com.google.android.gms.internal.ads.zzfpa(r4.zza, r4.zzb, r0);
        r4.zze = r3;
        r3.zza(new com.google.android.gms.internal.ads.zzfop(r4, r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
    
        return;
     */
    /* renamed from: zzh, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void zzd() {
        /*
            r4 = this;
            monitor-enter(r4)
            com.google.android.gms.internal.ads.zzbji r0 = com.google.android.gms.internal.ads.zzbjr.zzhx     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzbjp r1 = com.google.android.gms.ads.internal.client.zzba.zzc()     // Catch: java.lang.Throwable -> L2c
            java.lang.Object r0 = r1.zzd(r0)     // Catch: java.lang.Throwable -> L2c
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L2e
            com.google.android.gms.internal.ads.zzcgh r0 = com.google.android.gms.ads.internal.zzt.zzh()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.ads.internal.util.zzg r0 = r0.zzp()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzcgc r0 = r0.zzi()     // Catch: java.lang.Throwable -> L2c
            boolean r0 = r0.zzi()     // Catch: java.lang.Throwable -> L2c
            if (r0 != 0) goto L2e
            java.util.ArrayDeque r0 = r4.zzd     // Catch: java.lang.Throwable -> L2c
            r0.clear()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r4)
            return
        L2c:
            r0 = move-exception
            goto L6d
        L2e:
            boolean r0 = r4.zzi()     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L6b
        L34:
            java.util.ArrayDeque r0 = r4.zzd     // Catch: java.lang.Throwable -> L2c
            boolean r1 = r0.isEmpty()     // Catch: java.lang.Throwable -> L2c
            if (r1 != 0) goto L6b
            java.lang.Object r0 = r0.pollFirst()     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfos r0 = (com.google.android.gms.internal.ads.zzfos) r0     // Catch: java.lang.Throwable -> L2c
            if (r0 == 0) goto L56
            com.google.android.gms.internal.ads.zzfoi r1 = r0.zzb()     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L34
            com.google.android.gms.internal.ads.zzfny r1 = r4.zza     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfoi r2 = r0.zzb()     // Catch: java.lang.Throwable -> L2c
            boolean r1 = r1.zzc(r2)     // Catch: java.lang.Throwable -> L2c
            if (r1 == 0) goto L34
        L56:
            com.google.android.gms.internal.ads.zzfny r1 = r4.zza     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfor r2 = r4.zzb     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfpa r3 = new com.google.android.gms.internal.ads.zzfpa     // Catch: java.lang.Throwable -> L2c
            r3.<init>(r1, r2, r0)     // Catch: java.lang.Throwable -> L2c
            r4.zze = r3     // Catch: java.lang.Throwable -> L2c
            com.google.android.gms.internal.ads.zzfop r1 = new com.google.android.gms.internal.ads.zzfop     // Catch: java.lang.Throwable -> L2c
            r1.<init>(r4, r0)     // Catch: java.lang.Throwable -> L2c
            r3.zza(r1)     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r4)
            return
        L6b:
            monitor-exit(r4)
            return
        L6d:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L2c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzfou.zzd():void");
    }

    private final synchronized boolean zzi() {
        return this.zze == null;
    }

    public final synchronized void zza(zzfos zzfosVar) {
        this.zzd.add(zzfosVar);
    }

    public final synchronized ListenableFuture zzb(zzfos zzfosVar) {
        this.zzf = 2;
        if (zzi()) {
            return null;
        }
        return this.zze.zzb(zzfosVar);
    }

    public final /* synthetic */ void zzc() {
        synchronized (this) {
            this.zzf = 1;
            zzd();
        }
    }

    public final /* synthetic */ ArrayDeque zze() {
        return this.zzd;
    }

    public final /* synthetic */ void zzf(zzfpa zzfpaVar) {
        this.zze = null;
    }

    public final /* synthetic */ int zzg() {
        return this.zzf;
    }
}
