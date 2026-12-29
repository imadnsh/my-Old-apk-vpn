package p000;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;

/* renamed from: Ib2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9089Ib2 extends AbstractC9252Lc0 {

    /* renamed from: b */
    public final MediaItem f6483b;

    public C9089Ib2(Timeline timeline, MediaItem mediaItem) {
        super(timeline);
        this.f6483b = mediaItem;
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        super.getWindow(i, window, j);
        MediaItem mediaItem = this.f6483b;
        window.mediaItem = mediaItem;
        MediaItem.LocalConfiguration localConfiguration = mediaItem.localConfiguration;
        window.tag = localConfiguration != null ? localConfiguration.tag : null;
        return window;
    }
}
