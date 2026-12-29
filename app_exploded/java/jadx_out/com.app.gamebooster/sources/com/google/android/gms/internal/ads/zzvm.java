package com.google.android.gms.internal.ads;

import android.content.Context;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzvm implements zzvs {
    private final Context zza;
    private boolean zzb;

    @Deprecated
    public zzvm() {
        this.zza = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    @Override // com.google.android.gms.internal.ads.zzvs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.ads.zzvu zzc(com.google.android.gms.internal.ads.zzvr r7) throws java.io.IOException {
        /*
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L7
            goto L1c
        L7:
            android.content.Context r1 = r6.zza
            if (r1 == 0) goto L42
            r2 = 28
            if (r0 < r2) goto L42
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r2 = "com.amazon.hardware.tv_screen"
            boolean r1 = r1.hasSystemFeature(r2)
            if (r1 != 0) goto L1c
            goto L42
        L1c:
            com.google.android.gms.internal.ads.zzv r0 = r7.zzc
            java.lang.String r0 = r0.zzp
            int r0 = com.google.android.gms.internal.ads.zzas.zzf(r0)
            java.lang.String r1 = com.google.android.gms.internal.ads.zzfq.zzT(r0)
            java.lang.String r2 = "DMCodecAdapterFactory"
            java.lang.String r3 = "Creating an asynchronous MediaCodec adapter for track type "
            java.lang.String r1 = r3.concat(r1)
            com.google.android.gms.internal.ads.zzeh.zzb(r2, r1)
            com.google.android.gms.internal.ads.zzve r1 = new com.google.android.gms.internal.ads.zzve
            r1.<init>(r0)
            boolean r0 = r6.zzb
            r1.zza(r0)
            com.google.android.gms.internal.ads.zzvf r7 = r1.zzb(r7)
            return r7
        L42:
            r1 = 0
            java.lang.String r2 = "createCodec:"
            com.google.android.gms.internal.ads.zzvy r3 = r7.zza     // Catch: java.lang.RuntimeException -> L8d java.io.IOException -> L8f
            java.lang.String r4 = r3.zza     // Catch: java.lang.RuntimeException -> L8d java.io.IOException -> L8f
            java.lang.String r2 = r2.concat(r4)     // Catch: java.lang.RuntimeException -> L8d java.io.IOException -> L8f
            android.os.Trace.beginSection(r2)     // Catch: java.lang.RuntimeException -> L8d java.io.IOException -> L8f
            android.media.MediaCodec r2 = android.media.MediaCodec.createByCodecName(r4)     // Catch: java.lang.RuntimeException -> L8d java.io.IOException -> L8f
            android.os.Trace.endSection()     // Catch: java.lang.RuntimeException -> L8d java.io.IOException -> L8f
            java.lang.String r4 = "configureCodec"
            android.os.Trace.beginSection(r4)     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            android.view.Surface r4 = r7.zzd     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            r5 = 0
            if (r4 != 0) goto L70
            boolean r3 = r3.zzh     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            if (r3 == 0) goto L70
            r3 = 35
            if (r0 < r3) goto L70
            r5 = 8
            goto L70
        L6c:
            r7 = move-exception
            goto L8b
        L6e:
            r7 = move-exception
            goto L8b
        L70:
            android.media.MediaFormat r0 = r7.zzb     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            r2.configure(r0, r4, r1, r5)     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            android.os.Trace.endSection()     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            java.lang.String r0 = "startCodec"
            android.os.Trace.beginSection(r0)     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            r2.start()     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            android.os.Trace.endSection()     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            com.google.android.gms.internal.ads.zzwq r0 = new com.google.android.gms.internal.ads.zzwq     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            com.google.android.gms.internal.ads.zzvq r7 = r7.zzf     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            r0.<init>(r2, r7, r1)     // Catch: java.lang.RuntimeException -> L6c java.io.IOException -> L6e
            return r0
        L8b:
            r1 = r2
            goto L90
        L8d:
            r7 = move-exception
            goto L90
        L8f:
            r7 = move-exception
        L90:
            if (r1 == 0) goto L95
            r1.release()
        L95:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzvm.zzc(com.google.android.gms.internal.ads.zzvr):com.google.android.gms.internal.ads.zzvu");
    }

    public zzvm(Context context, zzgwr zzgwrVar, zzgwr zzgwrVar2) {
        this.zza = context;
        this.zzb = true;
    }
}
