package p000;

import androidx.media3.common.Timeline;
import java.util.HashMap;

/* renamed from: Ep1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C8901Ep1 extends AbstractC7862p0 {

    /* renamed from: d */
    public final int f3741d;

    /* renamed from: e */
    public final int f3742e;

    /* renamed from: f */
    public final int[] f3743f;

    /* renamed from: g */
    public final int[] f3744g;

    /* renamed from: h */
    public final Timeline[] f3745h;

    /* renamed from: i */
    public final Object[] f3746i;

    /* renamed from: j */
    public final HashMap f3747j;

    public C8901Ep1(Timeline[] timelineArr, Object[] objArr, WT1 wt1) {
        super(wt1);
        int length = timelineArr.length;
        this.f3745h = timelineArr;
        this.f3743f = new int[length];
        this.f3744g = new int[length];
        this.f3746i = objArr;
        this.f3747j = new HashMap();
        int length2 = timelineArr.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i < length2) {
            Timeline timeline = timelineArr[i];
            this.f3745h[i4] = timeline;
            this.f3744g[i4] = i2;
            this.f3743f[i4] = i3;
            i2 += timeline.getWindowCount();
            i3 += this.f3745h[i4].getPeriodCount();
            this.f3747j.put(objArr[i4], Integer.valueOf(i4));
            i++;
            i4++;
        }
        this.f3741d = i2;
        this.f3742e = i3;
    }

    @Override // androidx.media3.common.Timeline
    public final int getPeriodCount() {
        return this.f3742e;
    }

    @Override // androidx.media3.common.Timeline
    public final int getWindowCount() {
        return this.f3741d;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C8901Ep1(java.util.Collection r7, p000.WT1 r8) {
        /*
            r6 = this;
            int r0 = r7.size()
            androidx.media3.common.Timeline[] r0 = new androidx.media3.common.Timeline[r0]
            java.util.Iterator r1 = r7.iterator()
            r2 = 0
            r3 = r2
        Lc:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L22
            java.lang.Object r4 = r1.next()
            yY0 r4 = (p000.InterfaceC14052yY0) r4
            int r5 = r3 + 1
            androidx.media3.common.Timeline r4 = r4.getTimeline()
            r0[r3] = r4
            r3 = r5
            goto Lc
        L22:
            int r1 = r7.size()
            java.lang.Object[] r1 = new java.lang.Object[r1]
            java.util.Iterator r7 = r7.iterator()
        L2c:
            boolean r3 = r7.hasNext()
            if (r3 == 0) goto L42
            java.lang.Object r3 = r7.next()
            yY0 r3 = (p000.InterfaceC14052yY0) r3
            int r4 = r2 + 1
            java.lang.Object r3 = r3.getUid()
            r1[r2] = r3
            r2 = r4
            goto L2c
        L42:
            r6.<init>(r0, r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C8901Ep1.<init>(java.util.Collection, WT1):void");
    }
}
