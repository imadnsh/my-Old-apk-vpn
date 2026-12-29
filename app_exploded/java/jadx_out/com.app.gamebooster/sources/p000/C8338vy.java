package p000;

import androidx.media3.common.C1848C;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import java.io.IOException;

/* renamed from: vy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8338vy extends AbstractC9252Lc0 {

    /* renamed from: b */
    public final long f59420b;

    /* renamed from: c */
    public final long f59421c;

    /* renamed from: d */
    public final long f59422d;

    /* renamed from: e */
    public final boolean f59423e;

    public C8338vy(Timeline timeline, long j, long j2) {
        super(timeline);
        boolean z = false;
        z = false;
        z = false;
        final int i = 1;
        if (timeline.getPeriodCount() != 1) {
            final int i2 = z ? 1 : 0;
            throw new IOException(i2) { // from class: androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException
                {
                    super("Illegal clipping: ".concat(i2 != 0 ? i2 != 1 ? i2 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count"));
                }
            };
        }
        Timeline.Window window = timeline.getWindow(0, new Timeline.Window());
        long max = Math.max(0L, j);
        if (!window.isPlaceholder && max != 0 && !window.isSeekable) {
            throw new IOException(i) { // from class: androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException
                {
                    super("Illegal clipping: ".concat(i != 0 ? i != 1 ? i != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count"));
                }
            };
        }
        long max2 = j2 == Long.MIN_VALUE ? window.durationUs : Math.max(0L, j2);
        long j3 = window.durationUs;
        if (j3 != C1848C.TIME_UNSET) {
            max2 = max2 > j3 ? j3 : max2;
            if (max > max2) {
                final int i3 = 2;
                throw new IOException(i3) { // from class: androidx.media3.exoplayer.source.ClippingMediaSource$IllegalClippingException
                    {
                        super("Illegal clipping: ".concat(i3 != 0 ? i3 != 1 ? i3 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count"));
                    }
                };
            }
        }
        this.f59420b = max;
        this.f59421c = max2;
        this.f59422d = max2 == C1848C.TIME_UNSET ? -9223372036854775807L : max2 - max;
        if (window.isDynamic && (max2 == C1848C.TIME_UNSET || (j3 != C1848C.TIME_UNSET && max2 == j3))) {
            z = true;
        }
        this.f59423e = z;
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        this.f8788a.getPeriod(0, period, z);
        long positionInWindowUs = period.getPositionInWindowUs() - this.f59420b;
        long j = this.f59422d;
        long j2 = C1848C.TIME_UNSET;
        if (j != C1848C.TIME_UNSET) {
            j2 = j - positionInWindowUs;
        }
        return period.set(period.f21175id, period.uid, 0, j2, positionInWindowUs);
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        this.f8788a.getWindow(0, window, 0L);
        long j2 = window.positionInFirstPeriodUs;
        long j3 = this.f59420b;
        window.positionInFirstPeriodUs = j2 + j3;
        window.durationUs = this.f59422d;
        window.isDynamic = this.f59423e;
        long j4 = window.defaultPositionUs;
        if (j4 != C1848C.TIME_UNSET) {
            long max = Math.max(j4, j3);
            window.defaultPositionUs = max;
            long j5 = this.f59421c;
            if (j5 != C1848C.TIME_UNSET) {
                max = Math.min(max, j5);
            }
            window.defaultPositionUs = max - j3;
        }
        long usToMs = Util.usToMs(j3);
        long j6 = window.presentationStartTimeMs;
        if (j6 != C1848C.TIME_UNSET) {
            window.presentationStartTimeMs = j6 + usToMs;
        }
        long j7 = window.windowStartTimeMs;
        if (j7 != C1848C.TIME_UNSET) {
            window.windowStartTimeMs = j7 + usToMs;
        }
        return window;
    }
}
