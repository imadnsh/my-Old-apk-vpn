package p000;

import androidx.media3.common.Timeline;

/* renamed from: rP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8022rP {

    /* renamed from: a */
    public final String f56111a;

    /* renamed from: b */
    public int f56112b;

    /* renamed from: c */
    public long f56113c;

    /* renamed from: d */
    public final C12912rY0 f56114d;

    /* renamed from: e */
    public boolean f56115e;

    /* renamed from: f */
    public boolean f56116f;

    /* renamed from: g */
    public final /* synthetic */ C8099sP f56117g;

    public C8022rP(C8099sP c8099sP, String str, int i, C12912rY0 c12912rY0) {
        this.f56117g = c8099sP;
        this.f56111a = str;
        this.f56112b = i;
        this.f56113c = c12912rY0 == null ? -1L : c12912rY0.f56199d;
        if (c12912rY0 == null || !c12912rY0.m33837b()) {
            return;
        }
        this.f56114d = c12912rY0;
    }

    /* renamed from: a */
    public final boolean m33810a(C0877N7 c0877n7) {
        C12912rY0 c12912rY0 = c0877n7.f9914d;
        Timeline timeline = c0877n7.f9912b;
        C12912rY0 c12912rY02 = c0877n7.f9914d;
        if (c12912rY0 == null) {
            return this.f56112b != c0877n7.f9913c;
        }
        long j = this.f56113c;
        if (j == -1) {
            return false;
        }
        if (c12912rY0.f56199d > j) {
            return true;
        }
        C12912rY0 c12912rY03 = this.f56114d;
        if (c12912rY03 == null) {
            return false;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(c12912rY0.f56196a);
        int indexOfPeriod2 = timeline.getIndexOfPeriod(c12912rY03.f56196a);
        if (c12912rY02.f56199d < c12912rY03.f56199d || indexOfPeriod < indexOfPeriod2) {
            return false;
        }
        if (indexOfPeriod > indexOfPeriod2) {
            return true;
        }
        if (!c12912rY02.m33837b()) {
            int i = c12912rY02.f56200e;
            return i == -1 || i > c12912rY03.f56197b;
        }
        int i2 = c12912rY02.f56197b;
        int i3 = c12912rY02.f56198c;
        int i4 = c12912rY03.f56197b;
        return i2 > i4 || (i2 == i4 && i3 > c12912rY03.f56198c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
    
        if (r0 < r7.getWindowCount()) goto L15;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m33811b(androidx.media3.common.Timeline r6, androidx.media3.common.Timeline r7) {
        /*
            r5 = this;
            int r0 = r5.f56112b
            int r1 = r6.getWindowCount()
            r2 = -1
            if (r0 < r1) goto L12
            int r6 = r7.getWindowCount()
            if (r0 >= r6) goto L10
            goto L37
        L10:
            r0 = r2
            goto L37
        L12:
            sP r1 = r5.f56117g
            androidx.media3.common.Timeline$Window r3 = r1.f56970a
            androidx.media3.common.Timeline$Window r4 = r1.f56970a
            r6.getWindow(r0, r3)
            int r0 = r4.firstPeriodIndex
        L1d:
            int r3 = r4.lastPeriodIndex
            if (r0 > r3) goto L10
            java.lang.Object r3 = r6.getUidOfPeriod(r0)
            int r3 = r7.getIndexOfPeriod(r3)
            if (r3 == r2) goto L34
            androidx.media3.common.Timeline$Period r6 = r1.f56971b
            androidx.media3.common.Timeline$Period r6 = r7.getPeriod(r3, r6)
            int r0 = r6.windowIndex
            goto L37
        L34:
            int r0 = r0 + 1
            goto L1d
        L37:
            r5.f56112b = r0
            r6 = 0
            if (r0 != r2) goto L3d
            return r6
        L3d:
            r0 = 1
            rY0 r1 = r5.f56114d
            if (r1 != 0) goto L43
            return r0
        L43:
            java.lang.Object r1 = r1.f56196a
            int r7 = r7.getIndexOfPeriod(r1)
            if (r7 == r2) goto L4c
            return r0
        L4c:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8022rP.m33811b(androidx.media3.common.Timeline, androidx.media3.common.Timeline):boolean");
    }
}
