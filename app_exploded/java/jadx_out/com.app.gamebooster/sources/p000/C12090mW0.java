package p000;

import androidx.media3.common.AdPlaybackState;
import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;

/* renamed from: mW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C12090mW0 extends Timeline {

    /* renamed from: a */
    public final MediaItem f52502a;

    public C12090mW0(MediaItem mediaItem) {
        this.f52502a = mediaItem;
    }

    @Override // androidx.media3.common.Timeline
    public final int getIndexOfPeriod(Object obj) {
        return obj == C11927lW0.f51619d ? 0 : -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        period.set(z ? 0 : null, z ? C11927lW0.f51619d : null, 0, C1848C.TIME_UNSET, 0L, AdPlaybackState.NONE, true);
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public final int getPeriodCount() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    public final Object getUidOfPeriod(int i) {
        return C11927lW0.f51619d;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        window.set(Timeline.Window.SINGLE_WINDOW_UID, this.f52502a, null, C1848C.TIME_UNSET, C1848C.TIME_UNSET, C1848C.TIME_UNSET, false, true, null, 0L, C1848C.TIME_UNSET, 0, 0, 0L);
        window.isPlaceholder = true;
        return window;
    }

    @Override // androidx.media3.common.Timeline
    public final int getWindowCount() {
        return 1;
    }
}
