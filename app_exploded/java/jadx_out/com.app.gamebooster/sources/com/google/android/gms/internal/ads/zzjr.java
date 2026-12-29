package com.google.android.gms.internal.ads;

import android.os.Bundle;
import java.io.IOException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class zzjr extends zzau {
    public final int zzc;
    public final String zzd;
    public final int zze;
    public final zzv zzf;
    public final int zzg;
    public final zzxt zzh;
    final boolean zzi;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private zzjr(int r14, java.lang.Throwable r15, java.lang.String r16, int r17, java.lang.String r18, int r19, com.google.android.gms.internal.ads.zzv r20, int r21, com.google.android.gms.internal.ads.zzxt r22, boolean r23) {
        /*
            r13 = this;
            r8 = r21
            if (r14 == 0) goto L6c
            r0 = 1
            if (r14 == r0) goto Le
            java.lang.String r0 = "Unexpected runtime error"
            r5 = r18
            r6 = r19
            goto L72
        Le:
            java.lang.String r1 = java.lang.String.valueOf(r20)
            java.lang.String r2 = com.google.android.gms.internal.ads.zzfq.zza
            if (r8 == 0) goto L33
            if (r8 == r0) goto L30
            r0 = 2
            if (r8 == r0) goto L2d
            r0 = 3
            if (r8 == r0) goto L2a
            r0 = 4
            if (r8 != r0) goto L24
            java.lang.String r0 = "YES"
            goto L35
        L24:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            r14.<init>()
            throw r14
        L2a:
            java.lang.String r0 = "NO_EXCEEDS_CAPABILITIES"
            goto L35
        L2d:
            java.lang.String r0 = "NO_UNSUPPORTED_DRM"
            goto L35
        L30:
            java.lang.String r0 = "NO_UNSUPPORTED_SUBTYPE"
            goto L35
        L33:
            java.lang.String r0 = "NO"
        L35:
            java.lang.String r2 = java.lang.String.valueOf(r18)
            int r2 = r2.length()
            java.lang.String r3 = java.lang.String.valueOf(r19)
            int r2 = r2 + 14
            r4 = 9
            int r2 = p000.MA2.m4656e(r2, r4, r3)
            int r3 = r1.length()
            int r3 = r3 + r2
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r3 = r3 + 19
            int r4 = r0.length()
            int r4 = r4 + r3
            r2.<init>(r4)
            java.lang.String r3 = " error, index="
            java.lang.String r4 = ", format="
            r5 = r18
            r6 = r19
            p000.AbstractC8323vk.m35208s(r6, r5, r3, r4, r2)
            java.lang.String r3 = ", format_supported="
            java.lang.String r0 = p000.GD0.m2530l(r1, r3, r2, r0)
            goto L72
        L6c:
            r5 = r18
            r6 = r19
            java.lang.String r0 = "Source error"
        L72:
            r1 = 0
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L7f
            java.lang.String r1 = ": null"
            java.lang.String r0 = r0.concat(r1)
        L7f:
            r1 = r0
            long r10 = android.os.SystemClock.elapsedRealtime()
            r0 = r13
            r4 = r14
            r2 = r15
            r3 = r17
            r7 = r20
            r9 = r22
            r12 = r23
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzjr.<init>(int, java.lang.Throwable, java.lang.String, int, java.lang.String, int, com.google.android.gms.internal.ads.zzv, int, com.google.android.gms.internal.ads.zzxt, boolean):void");
    }

    public static zzjr zza(IOException iOException, int i) {
        return new zzjr(0, iOException, null, i, null, -1, null, 4, null, false);
    }

    public static zzjr zzb(Throwable th, String str, int i, zzv zzvVar, int i2, zzxt zzxtVar, boolean z, int i3) {
        if (zzvVar == null) {
            i2 = 4;
        }
        return new zzjr(1, th, null, i3, str, i, zzvVar, i2, zzxtVar, z);
    }

    public static zzjr zzc(RuntimeException runtimeException, int i) {
        return new zzjr(2, runtimeException, null, i, null, -1, null, 4, null, false);
    }

    public final zzjr zzd(zzxt zzxtVar) {
        String message = getMessage();
        String str = zzfq.zza;
        return new zzjr(message, getCause(), this.zza, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, zzxtVar, this.zzb, this.zzi);
    }

    private zzjr(String str, Throwable th, int i, int i2, String str2, int i3, zzv zzvVar, int i4, zzxt zzxtVar, long j, boolean z) {
        super(str, th, i, Bundle.EMPTY, j);
        boolean z2;
        if (!z) {
            z2 = true;
        } else if (i2 == 1) {
            i2 = 1;
            z2 = true;
        } else {
            z2 = false;
        }
        zzgvz.zza(z2);
        zzgvz.zza(th != null);
        this.zzc = i2;
        this.zzd = str2;
        this.zze = i3;
        this.zzf = zzvVar;
        this.zzg = i4;
        this.zzh = zzxtVar;
        this.zzi = z;
    }
}
