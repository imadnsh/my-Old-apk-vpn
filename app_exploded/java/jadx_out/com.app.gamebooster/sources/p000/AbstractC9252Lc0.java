package p000;

import androidx.media3.common.Timeline;

/* renamed from: Lc0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC9252Lc0 extends Timeline {

    /* renamed from: a */
    public final Timeline f8788a;

    public AbstractC9252Lc0(Timeline timeline) {
        this.f8788a = timeline;
    }

    @Override // androidx.media3.common.Timeline
    public final int getFirstWindowIndex(boolean z) {
        return this.f8788a.getFirstWindowIndex(z);
    }

    @Override // androidx.media3.common.Timeline
    public int getIndexOfPeriod(Object obj) {
        return this.f8788a.getIndexOfPeriod(obj);
    }

    @Override // androidx.media3.common.Timeline
    public final int getLastWindowIndex(boolean z) {
        return this.f8788a.getLastWindowIndex(z);
    }

    @Override // androidx.media3.common.Timeline
    public final int getNextWindowIndex(int i, int i2, boolean z) {
        return this.f8788a.getNextWindowIndex(i, i2, z);
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        return this.f8788a.getPeriod(i, period, z);
    }

    @Override // androidx.media3.common.Timeline
    public final int getPeriodCount() {
        return this.f8788a.getPeriodCount();
    }

    @Override // androidx.media3.common.Timeline
    public final int getPreviousWindowIndex(int i, int i2, boolean z) {
        return this.f8788a.getPreviousWindowIndex(i, i2, z);
    }

    @Override // androidx.media3.common.Timeline
    public Object getUidOfPeriod(int i) {
        return this.f8788a.getUidOfPeriod(i);
    }

    @Override // androidx.media3.common.Timeline
    public Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        return this.f8788a.getWindow(i, window, j);
    }

    @Override // androidx.media3.common.Timeline
    public final int getWindowCount() {
        return this.f8788a.getWindowCount();
    }
}
