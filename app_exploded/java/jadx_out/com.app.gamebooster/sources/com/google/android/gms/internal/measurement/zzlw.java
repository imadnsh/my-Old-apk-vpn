package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p000.Cg2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzlw {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static volatile zzlt zzc;
    private static volatile boolean zzd;
    private static final AtomicInteger zze;

    static {
        new AtomicReference();
        Cg2.m1354z(zzlu.zza, "BuildInfo must be non-null");
        zze = new AtomicInteger();
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0044, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0049, code lost:
    
        throw r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void zza(final android.content.Context r3) {
        /*
            com.google.android.gms.internal.measurement.zzlt r0 = com.google.android.gms.internal.measurement.zzlw.zzc
            if (r0 != 0) goto L4a
            if (r3 != 0) goto L7
            goto L4a
        L7:
            java.lang.Object r0 = com.google.android.gms.internal.measurement.zzlw.zzb
            monitor-enter(r0)
            com.google.android.gms.internal.measurement.zzlt r1 = com.google.android.gms.internal.measurement.zzlw.zzc     // Catch: java.lang.Throwable -> L44
            if (r1 != 0) goto L46
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L44
            com.google.android.gms.internal.measurement.zzlt r1 = com.google.android.gms.internal.measurement.zzlw.zzc     // Catch: java.lang.Throwable -> L21
            android.content.Context r2 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L21
            if (r2 == 0) goto L18
            r3 = r2
        L18:
            if (r1 == 0) goto L23
            android.content.Context r2 = r1.zza()     // Catch: java.lang.Throwable -> L21
            if (r2 == r3) goto L40
            goto L23
        L21:
            r3 = move-exception
            goto L42
        L23:
            if (r1 == 0) goto L2b
            com.google.android.gms.internal.measurement.zzld.zza()     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.zzma.zza()     // Catch: java.lang.Throwable -> L21
        L2b:
            com.google.android.gms.internal.measurement.zzlv r1 = new com.google.android.gms.internal.measurement.zzlv     // Catch: java.lang.Throwable -> L21
            r1.<init>()     // Catch: java.lang.Throwable -> L21
            l32 r1 = p000.AbstractC1676ZI.m8910J(r1)     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.zzlc r2 = new com.google.android.gms.internal.measurement.zzlc     // Catch: java.lang.Throwable -> L21
            r2.<init>(r3, r1)     // Catch: java.lang.Throwable -> L21
            com.google.android.gms.internal.measurement.zzlw.zzc = r2     // Catch: java.lang.Throwable -> L21
            java.util.concurrent.atomic.AtomicInteger r3 = com.google.android.gms.internal.measurement.zzlw.zze     // Catch: java.lang.Throwable -> L21
            r3.incrementAndGet()     // Catch: java.lang.Throwable -> L21
        L40:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            goto L46
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L21
            throw r3     // Catch: java.lang.Throwable -> L44
        L44:
            r3 = move-exception
            goto L48
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
            return
        L48:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L44
            throw r3
        L4a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzlw.zza(android.content.Context):void");
    }
}
