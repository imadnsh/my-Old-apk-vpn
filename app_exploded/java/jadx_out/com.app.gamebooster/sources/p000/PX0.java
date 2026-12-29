package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class PX0 {
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0079, code lost:
    
        r6 = ((p000.NX0) r4.get(r5)).f10239d.getVideoCapabilities().getSupportedPerformancePoints();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0091, code lost:
    
        p000.AbstractC14080yi0.m36181h();
        r4 = p000.AbstractC14080yi0.m36177d();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009d, code lost:
    
        if (r5 >= r6.size()) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009f, code lost:
    
        r2 = p000.AbstractC14080yi0.m36178e(r6.get(r5)).covers(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
    
        if (r2 == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ae, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        if (r7 != 1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        r7 = 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int m5646a(android.media.MediaCodecInfo.VideoCapabilities r3, int r4, int r5, double r6) {
        /*
            java.util.List r3 = p000.AbstractC14080yi0.m36180g(r3)
            r0 = 0
            if (r3 == 0) goto Lc2
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto Lf
            goto Lc2
        Lf:
            p000.AbstractC14080yi0.m36181h()
            int r6 = (int) r6
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r4 = p000.OX0.m5242j(r4, r5, r6)
            r5 = r0
        L18:
            int r6 = r3.size()
            r7 = 2
            r1 = 1
            if (r5 >= r6) goto L33
            java.lang.Object r6 = r3.get(r5)
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r6 = p000.AbstractC14080yi0.m36178e(r6)
            boolean r6 = p000.AbstractC14080yi0.m36190q(r6, r4)
            if (r6 == 0) goto L30
            r3 = r7
            goto L34
        L30:
            int r5 = r5 + 1
            goto L18
        L33:
            r3 = r1
        L34:
            if (r3 != r1) goto Lc1
            java.lang.Boolean r4 = p000.AbstractC13426uh0.f58591e
            if (r4 != 0) goto Lc1
            int r4 = androidx.media3.common.util.Util.SDK_INT
            r5 = 35
            if (r4 < r5) goto L43
        L40:
            r1 = r0
            goto Lb8
        L43:
            androidx.media3.common.Format$Builder r4 = new androidx.media3.common.Format$Builder     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            r4.<init>()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            java.lang.String r5 = "video/avc"
            androidx.media3.common.Format$Builder r4 = r4.setSampleMimeType(r5)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            androidx.media3.common.Format r4 = r4.build()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            java.lang.String r5 = r4.sampleMimeType     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r5 == 0) goto Lb8
            VX0 r5 = p000.VX0.f16312a     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            gG1 r4 = p000.AbstractC10137aY0.m9283g(r5, r4, r0, r0)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            r5 = r0
        L5d:
            int r6 = r4.f45493d     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r5 >= r6) goto Lb8
            java.lang.Object r6 = r4.get(r5)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            NX0 r6 = (p000.NX0) r6     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            android.media.MediaCodecInfo$CodecCapabilities r6 = r6.f10239d     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r6 == 0) goto Lb5
            java.lang.Object r6 = r4.get(r5)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            NX0 r6 = (p000.NX0) r6     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            android.media.MediaCodecInfo$CodecCapabilities r6 = r6.f10239d     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            android.media.MediaCodecInfo$VideoCapabilities r6 = r6.getVideoCapabilities()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r6 == 0) goto Lb5
            java.lang.Object r6 = r4.get(r5)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            NX0 r6 = (p000.NX0) r6     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            android.media.MediaCodecInfo$CodecCapabilities r6 = r6.f10239d     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            android.media.MediaCodecInfo$VideoCapabilities r6 = r6.getVideoCapabilities()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            java.util.List r6 = p000.AbstractC14080yi0.m36180g(r6)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r6 == 0) goto Lb5
            boolean r2 = r6.isEmpty()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r2 != 0) goto Lb5
            p000.AbstractC14080yi0.m36181h()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r4 = p000.AbstractC14080yi0.m36177d()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            r5 = r0
        L99:
            int r2 = r6.size()     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r5 >= r2) goto Lb1
            java.lang.Object r2 = r6.get(r5)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r2 = p000.AbstractC14080yi0.m36178e(r2)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            boolean r2 = p000.AbstractC14080yi0.m36190q(r2, r4)     // Catch: androidx.media3.exoplayer.mediacodec.MediaCodecUtil$DecoderQueryException -> Lb8
            if (r2 == 0) goto Lae
            goto Lb2
        Lae:
            int r5 = r5 + 1
            goto L99
        Lb1:
            r7 = r1
        Lb2:
            if (r7 != r1) goto L40
            goto Lb8
        Lb5:
            int r5 = r5 + 1
            goto L5d
        Lb8:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r1)
            p000.AbstractC13426uh0.f58591e = r4
            if (r1 == 0) goto Lc1
            goto Lc2
        Lc1:
            return r3
        Lc2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.PX0.m5646a(android.media.MediaCodecInfo$VideoCapabilities, int, int, double):int");
    }
}
