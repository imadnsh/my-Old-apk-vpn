package p000;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;

/* renamed from: lW0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C11927lW0 extends AbstractC9252Lc0 {

    /* renamed from: d */
    public static final Object f51619d = new Object();

    /* renamed from: b */
    public final Object f51620b;

    /* renamed from: c */
    public final Object f51621c;

    public C11927lW0(Timeline timeline, Object obj, Object obj2) {
        super(timeline);
        this.f51620b = obj;
        this.f51621c = obj2;
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final int getIndexOfPeriod(Object obj) {
        Object obj2;
        if (f51619d.equals(obj) && (obj2 = this.f51621c) != null) {
            obj = obj2;
        }
        return this.f8788a.getIndexOfPeriod(obj);
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        this.f8788a.getPeriod(i, period, z);
        if (Util.areEqual(period.uid, this.f51621c) && z) {
            period.uid = f51619d;
        }
        return period;
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final Object getUidOfPeriod(int i) {
        Object uidOfPeriod = this.f8788a.getUidOfPeriod(i);
        return Util.areEqual(uidOfPeriod, this.f51621c) ? f51619d : uidOfPeriod;
    }

    @Override // p000.AbstractC9252Lc0, androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        this.f8788a.getWindow(i, window, j);
        if (Util.areEqual(window.uid, this.f51620b)) {
            window.uid = Timeline.Window.SINGLE_WINDOW_UID;
        }
        return window;
    }
}
