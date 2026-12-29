package p000;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.Timeline;

/* renamed from: Dp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C8847Dp1 extends AbstractC9252Lc0 {

    /* renamed from: b */
    public final Timeline.Window f2946b;

    public C8847Dp1(Timeline timeline) {
        super(timeline);
        this.f2946b = new Timeline.Window();
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        Timeline.Period period2 = this.f8788a.getPeriod(i, period, z);
        if (getWindow(period2.windowIndex, this.f2946b).isLive()) {
            period2.set(period.f21175id, period.uid, period.windowIndex, period.durationUs, period.positionInWindowUs, AdPlaybackState.NONE, true);
            return period2;
        }
        period2.isPlaceholder = true;
        return period2;
    }
}
