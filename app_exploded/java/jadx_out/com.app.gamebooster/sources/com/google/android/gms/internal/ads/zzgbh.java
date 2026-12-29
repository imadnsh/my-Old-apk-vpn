package com.google.android.gms.internal.ads;

import java.io.File;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class zzgbh {
    private final zzbfc zza;
    private final File zzb;
    private final File zzc;
    private final File zzd;
    private byte[] zze;

    public zzgbh(zzbfc zzbfcVar, File file, File file2, File file3) {
        this.zza = zzbfcVar;
        this.zzb = file;
        this.zzc = file3;
        this.zzd = file2;
    }

    public final zzbfc zza() {
        return this.zza;
    }

    public final File zzb() {
        return this.zzb;
    }

    public final File zzc() {
        return this.zzc;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte[] zzd() {
        /*
            r10 = this;
            byte[] r0 = r10.zze
            r1 = 0
            if (r0 != 0) goto L5e
            java.io.File r0 = r10.zzd
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L57
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L57
            java.io.FileInputStream r0 = io.sentry.config.AbstractC7152a.m31037g(r2, r0)     // Catch: java.lang.Throwable -> L52 java.io.IOException -> L57
            com.google.android.gms.internal.ads.zzifx r2 = com.google.android.gms.internal.ads.zzifx.zza     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            r2.<init>()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            r3 = 256(0x100, float:3.59E-43)
        L19:
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            r5 = 0
            r6 = r5
        L1d:
            if (r6 >= r3) goto L2d
            int r7 = r3 - r6
            int r7 = r0.read(r4, r6, r7)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            r8 = -1
            if (r7 != r8) goto L29
            goto L2d
        L29:
            int r6 = r6 + r7
            goto L1d
        L2b:
            r1 = move-exception
            goto L4e
        L2d:
            if (r6 != 0) goto L31
            r4 = r1
            goto L35
        L31:
            com.google.android.gms.internal.ads.zzifx r4 = com.google.android.gms.internal.ads.zzifx.zzt(r4, r5, r6)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
        L35:
            if (r4 != 0) goto L43
            com.google.android.gms.internal.ads.zzifx r2 = com.google.android.gms.internal.ads.zzifx.zzy(r2)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            byte[] r2 = r2.zzA()     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            com.google.android.gms.common.util.IOUtils.closeQuietly(r0)
            goto L5c
        L43:
            r2.add(r4)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            int r3 = r3 + r3
            r4 = 8192(0x2000, float:1.14794E-41)
            int r3 = java.lang.Math.min(r3, r4)     // Catch: java.lang.Throwable -> L2b java.io.IOException -> L58
            goto L19
        L4e:
            r9 = r1
            r1 = r0
            r0 = r9
            goto L53
        L52:
            r0 = move-exception
        L53:
            com.google.android.gms.common.util.IOUtils.closeQuietly(r1)
            throw r0
        L57:
            r0 = r1
        L58:
            com.google.android.gms.common.util.IOUtils.closeQuietly(r0)
            r2 = r1
        L5c:
            r10.zze = r2
        L5e:
            byte[] r0 = r10.zze
            if (r0 != 0) goto L63
            return r1
        L63:
            int r1 = r0.length
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzgbh.zzd():byte[]");
    }

    public final boolean zze(long j) {
        return this.zza.zzc() - (System.currentTimeMillis() / 1000) < 3600;
    }
}
