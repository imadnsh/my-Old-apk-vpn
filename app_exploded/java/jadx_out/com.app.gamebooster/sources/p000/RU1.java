package p000;

import android.net.Uri;
import androidx.media3.common.C1848C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class RU1 extends Timeline {

    /* renamed from: n */
    public static final Object f13143n = new Object();

    /* renamed from: a */
    public final long f13144a;

    /* renamed from: b */
    public final long f13145b;

    /* renamed from: c */
    public final long f13146c = C1848C.TIME_UNSET;

    /* renamed from: d */
    public final long f13147d;

    /* renamed from: e */
    public final long f13148e;

    /* renamed from: f */
    public final long f13149f;

    /* renamed from: g */
    public final long f13150g;

    /* renamed from: h */
    public final boolean f13151h;

    /* renamed from: i */
    public final boolean f13152i;

    /* renamed from: j */
    public final boolean f13153j;

    /* renamed from: k */
    public final Object f13154k;

    /* renamed from: l */
    public final MediaItem f13155l;

    /* renamed from: m */
    public final MediaItem.LiveConfiguration f13156m;

    static {
        new MediaItem.Builder().setMediaId("SinglePeriodTimeline").setUri(Uri.EMPTY).build();
    }

    public RU1(long j, long j2, long j3, long j4, long j5, long j6, boolean z, boolean z2, boolean z3, W81 w81, MediaItem mediaItem, MediaItem.LiveConfiguration liveConfiguration) {
        this.f13144a = j;
        this.f13145b = j2;
        this.f13147d = j3;
        this.f13148e = j4;
        this.f13149f = j5;
        this.f13150g = j6;
        this.f13151h = z;
        this.f13152i = z2;
        this.f13153j = z3;
        this.f13154k = w81;
        this.f13155l = (MediaItem) Assertions.checkNotNull(mediaItem);
        this.f13156m = liveConfiguration;
    }

    @Override // androidx.media3.common.Timeline
    public final int getIndexOfPeriod(Object obj) {
        return f13143n.equals(obj) ? 0 : -1;
    }

    @Override // androidx.media3.common.Timeline
    public final Timeline.Period getPeriod(int i, Timeline.Period period, boolean z) {
        Assertions.checkIndex(i, 0, 1);
        return period.set(null, z ? f13143n : null, 0, this.f13147d, -this.f13149f);
    }

    @Override // androidx.media3.common.Timeline
    public final int getPeriodCount() {
        return 1;
    }

    @Override // androidx.media3.common.Timeline
    public final Object getUidOfPeriod(int i) {
        Assertions.checkIndex(i, 0, 1);
        return f13143n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if (r1 > r3) goto L10;
     */
    @Override // androidx.media3.common.Timeline
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.media3.common.Timeline.Window getWindow(int r25, androidx.media3.common.Timeline.Window r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 0
            r2 = 1
            r3 = r25
            androidx.media3.common.util.Assertions.checkIndex(r3, r1, r2)
            long r1 = r0.f13150g
            boolean r14 = r0.f13152i
            if (r14 == 0) goto L2e
            boolean r3 = r0.f13153j
            if (r3 != 0) goto L2e
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L2e
            long r3 = r0.f13148e
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L27
        L24:
            r16 = r5
            goto L30
        L27:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L2e
            goto L24
        L2e:
            r16 = r1
        L30:
            java.lang.Object r4 = androidx.media3.common.Timeline.Window.SINGLE_WINDOW_UID
            r21 = 0
            long r1 = r0.f13149f
            androidx.media3.common.MediaItem r5 = r0.f13155l
            java.lang.Object r6 = r0.f13154k
            long r7 = r0.f13144a
            long r9 = r0.f13145b
            long r11 = r0.f13146c
            boolean r13 = r0.f13151h
            androidx.media3.common.MediaItem$LiveConfiguration r15 = r0.f13156m
            r22 = r1
            long r1 = r0.f13148e
            r20 = 0
            r3 = r26
            r18 = r1
            androidx.media3.common.Timeline$Window r1 = r3.set(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.RU1.getWindow(int, androidx.media3.common.Timeline$Window, long):androidx.media3.common.Timeline$Window");
    }

    @Override // androidx.media3.common.Timeline
    public final int getWindowCount() {
        return 1;
    }
}
