package p000;

import androidx.media3.common.MediaItem;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.MergingMediaSource$IllegalMergeException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class TZ0 extends AbstractC7790oC {

    /* renamed from: r */
    public static final MediaItem f14798r = new MediaItem.Builder().setMediaId("MergingMediaSource").build();

    /* renamed from: k */
    public final InterfaceC13238tY0[] f14799k;

    /* renamed from: l */
    public final Timeline[] f14800l;

    /* renamed from: m */
    public final ArrayList f14801m;

    /* renamed from: n */
    public final C14046yV0 f14802n;

    /* renamed from: o */
    public int f14803o;

    /* renamed from: p */
    public long[][] f14804p;

    /* renamed from: q */
    public MergingMediaSource$IllegalMergeException f14805q;

    public TZ0(InterfaceC13238tY0... interfaceC13238tY0Arr) {
        C14046yV0 c14046yV0 = new C14046yV0(18);
        this.f14799k = interfaceC13238tY0Arr;
        this.f14802n = c14046yV0;
        this.f14801m = new ArrayList(Arrays.asList(interfaceC13238tY0Arr));
        this.f14803o = -1;
        this.f14800l = new Timeline[interfaceC13238tY0Arr.length];
        this.f14804p = new long[0][];
        new HashMap();
        Cg2.m1353y(8, "expectedKeys");
        Cg2.m1353y(2, "expectedValuesPerKey");
        new C10229b31(C0403GA.m2494a(8)).f21642f = new C10066a31();
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: a */
    public final MediaItem mo4844a() {
        InterfaceC13238tY0[] interfaceC13238tY0Arr = this.f14799k;
        return interfaceC13238tY0Arr.length > 0 ? interfaceC13238tY0Arr[0].mo4844a() : f14798r;
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: b */
    public final void mo4845b(MediaItem mediaItem) {
        this.f14799k[0].mo4845b(mediaItem);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: c */
    public final InterfaceC12094mY0 mo7024c(C12912rY0 c12912rY0, C1091QM c1091qm, long j) {
        InterfaceC13238tY0[] interfaceC13238tY0Arr = this.f14799k;
        int length = interfaceC13238tY0Arr.length;
        InterfaceC12094mY0[] interfaceC12094mY0Arr = new InterfaceC12094mY0[length];
        Timeline[] timelineArr = this.f14800l;
        int indexOfPeriod = timelineArr[0].getIndexOfPeriod(c12912rY0.f56196a);
        for (int i = 0; i < length; i++) {
            interfaceC12094mY0Arr[i] = interfaceC13238tY0Arr[i].mo7024c(c12912rY0.m33836a(timelineArr[i].getUidOfPeriod(indexOfPeriod)), c1091qm, j - this.f14804p[indexOfPeriod][i]);
        }
        return new SZ0(this.f14802n, this.f14804p[indexOfPeriod], interfaceC12094mY0Arr);
    }

    @Override // p000.AbstractC7790oC, p000.InterfaceC13238tY0
    /* renamed from: d */
    public final void mo7025d() {
        MergingMediaSource$IllegalMergeException mergingMediaSource$IllegalMergeException = this.f14805q;
        if (mergingMediaSource$IllegalMergeException != null) {
            throw mergingMediaSource$IllegalMergeException;
        }
        super.mo7025d();
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: g */
    public final boolean mo7026g(MediaItem mediaItem) {
        InterfaceC13238tY0[] interfaceC13238tY0Arr = this.f14799k;
        return interfaceC13238tY0Arr.length > 0 && interfaceC13238tY0Arr[0].mo7026g(mediaItem);
    }

    @Override // p000.InterfaceC13238tY0
    /* renamed from: h */
    public final void mo7027h(InterfaceC12094mY0 interfaceC12094mY0) {
        SZ0 sz0 = (SZ0) interfaceC12094mY0;
        int i = 0;
        while (true) {
            InterfaceC13238tY0[] interfaceC13238tY0Arr = this.f14799k;
            if (i >= interfaceC13238tY0Arr.length) {
                return;
            }
            InterfaceC13238tY0 interfaceC13238tY0 = interfaceC13238tY0Arr[i];
            InterfaceC12094mY0 interfaceC12094mY02 = sz0.f13976a[i];
            if (interfaceC12094mY02 instanceof C9356Na2) {
                interfaceC12094mY02 = ((C9356Na2) interfaceC12094mY02).f10272a;
            }
            interfaceC13238tY0.mo7027h(interfaceC12094mY02);
            i++;
        }
    }

    @Override // p000.AbstractC0052Am
    /* renamed from: p */
    public final void mo306p(InterfaceC13416ud2 interfaceC13416ud2) {
        this.f53831j = interfaceC13416ud2;
        this.f53830i = Util.createHandlerForCurrentLooper();
        int i = 0;
        while (true) {
            InterfaceC13238tY0[] interfaceC13238tY0Arr = this.f14799k;
            if (i >= interfaceC13238tY0Arr.length) {
                return;
            }
            m32954z(Integer.valueOf(i), interfaceC13238tY0Arr[i]);
            i++;
        }
    }

    @Override // p000.AbstractC7790oC, p000.AbstractC0052Am
    /* renamed from: s */
    public final void mo309s() {
        super.mo309s();
        Arrays.fill(this.f14800l, (Object) null);
        this.f14803o = -1;
        this.f14805q = null;
        ArrayList arrayList = this.f14801m;
        arrayList.clear();
        Collections.addAll(arrayList, this.f14799k);
    }

    @Override // p000.AbstractC7790oC
    /* renamed from: v */
    public final C12912rY0 mo4848v(Object obj, C12912rY0 c12912rY0) {
        if (((Integer) obj).intValue() == 0) {
            return c12912rY0;
        }
        return null;
    }

    @Override // p000.AbstractC7790oC
    /* renamed from: y */
    public final void mo4851y(Object obj, AbstractC0052Am abstractC0052Am, Timeline timeline) {
        Integer num = (Integer) obj;
        if (this.f14805q != null) {
            return;
        }
        if (this.f14803o == -1) {
            this.f14803o = timeline.getPeriodCount();
        } else if (timeline.getPeriodCount() != this.f14803o) {
            this.f14805q = new MergingMediaSource$IllegalMergeException();
            return;
        }
        int length = this.f14804p.length;
        Timeline[] timelineArr = this.f14800l;
        if (length == 0) {
            this.f14804p = (long[][]) Array.newInstance((Class<?>) Long.TYPE, this.f14803o, timelineArr.length);
        }
        ArrayList arrayList = this.f14801m;
        arrayList.remove(abstractC0052Am);
        timelineArr[num.intValue()] = timeline;
        if (arrayList.isEmpty()) {
            m307q(timelineArr[0]);
        }
    }
}
