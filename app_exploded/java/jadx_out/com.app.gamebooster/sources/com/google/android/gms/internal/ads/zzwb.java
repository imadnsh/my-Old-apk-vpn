package com.google.android.gms.internal.ads;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class zzwb extends Exception {
    public final String zza;
    public final boolean zzb;
    public final zzvy zzc;
    public final String zzd;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzwb(com.google.android.gms.internal.ads.zzv r12, java.lang.Throwable r13, boolean r14, int r15) {
        /*
            r11 = this;
            java.lang.String r14 = r12.toString()
            java.lang.String r0 = java.lang.String.valueOf(r15)
            int r0 = r0.length()
            int r1 = r14.length()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            int r0 = r0 + 25
            int r0 = r0 + r1
            r2.<init>(r0)
            java.lang.String r0 = "Decoder init failed: ["
            r2.append(r0)
            r2.append(r15)
            java.lang.String r0 = "], "
            r2.append(r0)
            r2.append(r14)
            java.lang.String r4 = r2.toString()
            java.lang.String r6 = r12.zzp
            int r12 = java.lang.Math.abs(r15)
            java.lang.String r14 = java.lang.String.valueOf(r12)
            int r14 = r14.length()
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            int r14 = r14 + 60
            r15.<init>(r14)
            java.lang.String r14 = "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_"
            java.lang.String r9 = p000.AbstractC13186t92.m34591i(r12, r14, r15)
            r10 = 0
            r7 = 0
            r8 = 0
            r3 = r11
            r5 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwb.<init>(com.google.android.gms.internal.ads.zzv, java.lang.Throwable, boolean, int):void");
    }

    public final /* synthetic */ zzwb zza(zzwb zzwbVar) {
        return new zzwb(getMessage(), getCause(), this.zza, false, this.zzc, this.zzd, zzwbVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public zzwb(com.google.android.gms.internal.ads.zzv r9, java.lang.Throwable r10, boolean r11, com.google.android.gms.internal.ads.zzvy r12) {
        /*
            r8 = this;
            java.lang.String r0 = r12.zza
            int r1 = r0.length()
            java.lang.String r3 = r9.toString()
            int r4 = r3.length()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            int r1 = r1 + 23
            int r1 = r1 + r4
            r6.<init>(r1)
            java.lang.String r1 = "Decoder init failed: "
            java.lang.String r4 = ", "
            java.lang.String r1 = p000.AbstractC8432xM.m35722h(r6, r1, r0, r4, r3)
            java.lang.String r3 = r9.zzp
            boolean r0 = r10 instanceof android.media.MediaCodec.CodecException
            if (r0 == 0) goto L2d
            r0 = r10
            android.media.MediaCodec$CodecException r0 = (android.media.MediaCodec.CodecException) r0
            java.lang.String r0 = r0.getDiagnosticInfo()
        L2b:
            r6 = r0
            goto L2f
        L2d:
            r0 = 0
            goto L2b
        L2f:
            r4 = 0
            r7 = 0
            r0 = r8
            r2 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwb.<init>(com.google.android.gms.internal.ads.zzv, java.lang.Throwable, boolean, com.google.android.gms.internal.ads.zzvy):void");
    }

    private zzwb(String str, Throwable th, String str2, boolean z, zzvy zzvyVar, String str3, zzwb zzwbVar) {
        super(str, th);
        this.zza = str2;
        this.zzb = false;
        this.zzc = zzvyVar;
        this.zzd = str3;
    }
}
