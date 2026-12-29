package androidx.media3.exoplayer.audio;

import androidx.media3.common.Format;
import p000.AbstractC9327Mm1;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AudioSink$WriteException extends Exception {

    /* renamed from: a */
    public final int f21202a;

    /* renamed from: b */
    public final boolean f21203b;

    /* renamed from: c */
    public final Format f21204c;

    public AudioSink$WriteException(int i, Format format, boolean z) {
        super(AbstractC9327Mm1.m4805l(i, "AudioTrack write failed: "));
        this.f21203b = z;
        this.f21202a = i;
        this.f21204c = format;
    }
}
