package androidx.media3.exoplayer.mediacodec;

import androidx.media3.common.Format;
import p000.NX0;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class MediaCodecRenderer$DecoderInitializationException extends Exception {

    /* renamed from: a */
    public final String f21240a;

    /* renamed from: b */
    public final boolean f21241b;

    /* renamed from: c */
    public final NX0 f21242c;

    /* renamed from: d */
    public final String f21243d;

    public MediaCodecRenderer$DecoderInitializationException(Format format, MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, boolean z, int i) {
        this("Decoder init failed: [" + i + "], " + format, mediaCodecUtil$DecoderQueryException, format.sampleMimeType, z, null, "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i < 0 ? "neg_" : "") + Math.abs(i));
    }

    public MediaCodecRenderer$DecoderInitializationException(String str, Throwable th, String str2, boolean z, NX0 nx0, String str3) {
        super(str, th);
        this.f21240a = str2;
        this.f21241b = z;
        this.f21242c = nx0;
        this.f21243d = str3;
    }
}
