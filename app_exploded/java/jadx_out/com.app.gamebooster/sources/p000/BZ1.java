package p000;

import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BZ1 implements GX0 {

    /* renamed from: a */
    public final Clock f1144a;

    /* renamed from: b */
    public boolean f1145b;

    /* renamed from: c */
    public long f1146c;

    /* renamed from: d */
    public long f1147d;

    /* renamed from: e */
    public PlaybackParameters f1148e = PlaybackParameters.DEFAULT;

    public BZ1(Clock clock) {
        this.f1144a = clock;
    }

    /* renamed from: a */
    public final void m688a(long j) {
        this.f1146c = j;
        if (this.f1145b) {
            this.f1147d = this.f1144a.elapsedRealtime();
        }
    }

    @Override // p000.GX0
    /* renamed from: g */
    public final long mo689g() {
        long j = this.f1146c;
        if (!this.f1145b) {
            return j;
        }
        long elapsedRealtime = this.f1144a.elapsedRealtime() - this.f1147d;
        PlaybackParameters playbackParameters = this.f1148e;
        return (playbackParameters.speed == 1.0f ? Util.msToUs(elapsedRealtime) : playbackParameters.getMediaTimeUsForPlayoutTimeMs(elapsedRealtime)) + j;
    }

    @Override // p000.GX0
    public final PlaybackParameters getPlaybackParameters() {
        return this.f1148e;
    }

    @Override // p000.GX0
    public final void setPlaybackParameters(PlaybackParameters playbackParameters) {
        if (this.f1145b) {
            m688a(mo689g());
        }
        this.f1148e = playbackParameters;
    }
}
