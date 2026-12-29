package p000;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* renamed from: p0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7862p0 extends Timeline {

    /* renamed from: c */
    public static final /* synthetic */ int f54520c = 0;

    /* renamed from: a */
    public final int f54521a;

    /* renamed from: b */
    public final WT1 f54522b;

    public AbstractC7862p0(WT1 wt1) {
        this.f54522b = wt1;
        this.f54521a = ((VT1) wt1).f16271b.length;
    }

    /* renamed from: a */
    public final int m33123a(int i, boolean z) {
        if (!z) {
            if (i < this.f54521a - 1) {
                return i + 1;
            }
            return -1;
        }
        VT1 vt1 = (VT1) this.f54522b;
        int i2 = vt1.f16272c[i] + 1;
        int[] iArr = vt1.f16271b;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    /* renamed from: b */
    public final int m33124b(int i, boolean z) {
        if (!z) {
            if (i > 0) {
                return i - 1;
            }
            return -1;
        }
        VT1 vt1 = (VT1) this.f54522b;
        int i2 = vt1.f16272c[i] - 1;
        if (i2 >= 0) {
            return vt1.f16271b[i2];
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final int getFirstWindowIndex(boolean z) {
        if (this.f54521a != 0) {
            int i = 0;
            if (z) {
                int[] iArr = ((VT1) this.f54522b).f16271b;
                i = iArr.length > 0 ? iArr[0] : -1;
            }
            do {
                C8901Ep1 c8901Ep1 = (C8901Ep1) this;
                Timeline[] timelineArr = c8901Ep1.f3745h;
                if (!timelineArr[i].isEmpty()) {
                    return timelineArr[i].getFirstWindowIndex(z) + c8901Ep1.f3744g[i];
                }
                i = m33123a(i, z);
            } while (i != -1);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final int getIndexOfPeriod(Object obj) {
        int indexOfPeriod;
        if (obj instanceof Pair) {
            Pair pair = (Pair) obj;
            Object obj2 = pair.first;
            Object obj3 = pair.second;
            C8901Ep1 c8901Ep1 = (C8901Ep1) this;
            Integer num = (Integer) c8901Ep1.f3747j.get(obj2);
            int intValue = num == null ? -1 : num.intValue();
            if (intValue != -1 && (indexOfPeriod = c8901Ep1.f3745h[intValue].getIndexOfPeriod(obj3)) != -1) {
                return c8901Ep1.f3743f[intValue] + indexOfPeriod;
            }
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final int getLastWindowIndex(boolean z) {
        int i;
        int i2 = this.f54521a;
        if (i2 != 0) {
            if (z) {
                int[] iArr = ((VT1) this.f54522b).f16271b;
                i = iArr.length > 0 ? iArr[iArr.length - 1] : -1;
            } else {
                i = i2 - 1;
            }
            do {
                C8901Ep1 c8901Ep1 = (C8901Ep1) this;
                Timeline[] timelineArr = c8901Ep1.f3745h;
                if (!timelineArr[i].isEmpty()) {
                    return timelineArr[i].getLastWindowIndex(z) + c8901Ep1.f3744g[i];
                }
                i = m33124b(i, z);
            } while (i != -1);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final int getNextWindowIndex(int i, int i2, boolean z) {
        C8901Ep1 c8901Ep1 = (C8901Ep1) this;
        int[] iArr = c8901Ep1.f3744g;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i3 = iArr[binarySearchFloor];
        Timeline[] timelineArr = c8901Ep1.f3745h;
        int nextWindowIndex = timelineArr[binarySearchFloor].getNextWindowIndex(i - i3, i2 != 2 ? i2 : 0, z);
        if (nextWindowIndex != -1) {
            return i3 + nextWindowIndex;
        }
        int m33123a = m33123a(binarySearchFloor, z);
        while (m33123a != -1 && timelineArr[m33123a].isEmpty()) {
            m33123a = m33123a(m33123a, z);
        }
        if (m33123a != -1) {
            return timelineArr[m33123a].getFirstWindowIndex(z) + iArr[m33123a];
        }
        if (i2 == 2) {
            return getFirstWindowIndex(z);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        C8901Ep1 c8901Ep1 = (C8901Ep1) this;
        int[] iArr = c8901Ep1.f3743f;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i2 = c8901Ep1.f3744g[binarySearchFloor];
        c8901Ep1.f3745h[binarySearchFloor].getPeriod(i - iArr[binarySearchFloor], period, z);
        period.windowIndex += i2;
        if (z) {
            period.uid = Pair.create(c8901Ep1.f3746i[binarySearchFloor], Assertions.checkNotNull(period.uid));
        }
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriodByUid(Object obj, Timeline.Period period) {
        Pair pair = (Pair) obj;
        Object obj2 = pair.first;
        Object obj3 = pair.second;
        C8901Ep1 c8901Ep1 = (C8901Ep1) this;
        Integer num = (Integer) c8901Ep1.f3747j.get(obj2);
        int intValue = num == null ? -1 : num.intValue();
        int i = c8901Ep1.f3744g[intValue];
        c8901Ep1.f3745h[intValue].getPeriodByUid(obj3, period);
        period.windowIndex += i;
        period.uid = obj;
        return period;
    }

    @Override // androidx.media3.common.Timeline
    public final int getPreviousWindowIndex(int i, int i2, boolean z) {
        C8901Ep1 c8901Ep1 = (C8901Ep1) this;
        int[] iArr = c8901Ep1.f3744g;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i3 = iArr[binarySearchFloor];
        Timeline[] timelineArr = c8901Ep1.f3745h;
        int previousWindowIndex = timelineArr[binarySearchFloor].getPreviousWindowIndex(i - i3, i2 != 2 ? i2 : 0, z);
        if (previousWindowIndex != -1) {
            return i3 + previousWindowIndex;
        }
        int m33124b = m33124b(binarySearchFloor, z);
        while (m33124b != -1 && timelineArr[m33124b].isEmpty()) {
            m33124b = m33124b(m33124b, z);
        }
        if (m33124b != -1) {
            return timelineArr[m33124b].getLastWindowIndex(z) + iArr[m33124b];
        }
        if (i2 == 2) {
            return getLastWindowIndex(z);
        }
        return -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Object getUidOfPeriod(int i) {
        C8901Ep1 c8901Ep1 = (C8901Ep1) this;
        int[] iArr = c8901Ep1.f3743f;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        return Pair.create(c8901Ep1.f3746i[binarySearchFloor], c8901Ep1.f3745h[binarySearchFloor].getUidOfPeriod(i - iArr[binarySearchFloor]));
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Window getWindow(int i, Timeline.Window window, long j) {
        C8901Ep1 c8901Ep1 = (C8901Ep1) this;
        int[] iArr = c8901Ep1.f3744g;
        int binarySearchFloor = Util.binarySearchFloor(iArr, i + 1, false, false);
        int i2 = iArr[binarySearchFloor];
        int i3 = c8901Ep1.f3743f[binarySearchFloor];
        c8901Ep1.f3745h[binarySearchFloor].getWindow(i - i2, window, j);
        Object obj = c8901Ep1.f3746i[binarySearchFloor];
        if (!Timeline.Window.SINGLE_WINDOW_UID.equals(window.uid)) {
            obj = Pair.create(obj, window.uid);
        }
        window.uid = obj;
        window.firstPeriodIndex += i3;
        window.lastPeriodIndex += i3;
        return window;
    }
}
