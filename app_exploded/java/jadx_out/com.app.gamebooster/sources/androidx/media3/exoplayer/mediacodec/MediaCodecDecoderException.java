package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.util.UnstableApi;
import androidx.media3.decoder.DecoderException;

@UnstableApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class MediaCodecDecoderException extends DecoderException {

    /* renamed from: a */
    public final int f21239a;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MediaCodecDecoderException(java.lang.IllegalStateException r3, p000.NX0 r4) {
        /*
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Decoder failed: "
            r0.<init>(r1)
            r1 = 0
            if (r4 != 0) goto Lc
            r4 = r1
            goto Le
        Lc:
            java.lang.String r4 = r4.f10236a
        Le:
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r2.<init>(r4, r3)
            int r4 = androidx.media3.common.util.Util.SDK_INT
            r0 = 21
            if (r4 < r0) goto L29
            boolean r0 = r3 instanceof android.media.MediaCodec.CodecException
            if (r0 == 0) goto L29
            r0 = r3
            android.media.MediaCodec$CodecException r0 = (android.media.MediaCodec.CodecException) r0
            java.lang.String r1 = r0.getDiagnosticInfo()
        L29:
            r0 = 23
            if (r4 < r0) goto L3a
            boolean r4 = r3 instanceof android.media.MediaCodec.CodecException
            if (r4 == 0) goto L38
            android.media.MediaCodec$CodecException r3 = (android.media.MediaCodec.CodecException) r3
            int r3 = r3.getErrorCode()
            goto L3e
        L38:
            r3 = 0
            goto L3e
        L3a:
            int r3 = androidx.media3.common.util.Util.getErrorCodeFromPlatformDiagnosticsInfo(r1)
        L3e:
            r2.f21239a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException.<init>(java.lang.IllegalStateException, NX0):void");
    }
}
