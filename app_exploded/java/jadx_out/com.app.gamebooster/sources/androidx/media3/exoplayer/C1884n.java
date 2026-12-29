package androidx.media3.exoplayer;

import android.util.Pair;
import androidx.media3.common.C1848C;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.exoplayer.ExoPlayer;
import java.util.ArrayList;
import p000.AbstractC12315ns0;
import p000.C11500is0;
import p000.C12257nY0;
import p000.C12422oY0;
import p000.C12912rY0;
import p000.InterfaceC0601J7;
import p000.RunnableC0400G7;

/* renamed from: androidx.media3.exoplayer.n */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C1884n {

    /* renamed from: c */
    public final InterfaceC0601J7 f21246c;

    /* renamed from: d */
    public final HandlerWrapper f21247d;

    /* renamed from: e */
    public final C1872b f21248e;

    /* renamed from: f */
    public long f21249f;

    /* renamed from: g */
    public int f21250g;

    /* renamed from: h */
    public boolean f21251h;

    /* renamed from: i */
    public C12257nY0 f21252i;

    /* renamed from: j */
    public C12257nY0 f21253j;

    /* renamed from: k */
    public C12257nY0 f21254k;

    /* renamed from: l */
    public int f21255l;

    /* renamed from: m */
    public Object f21256m;

    /* renamed from: n */
    public long f21257n;

    /* renamed from: o */
    public ExoPlayer.PreloadConfiguration f21258o;

    /* renamed from: a */
    public final Timeline.Period f21244a = new Timeline.Period();

    /* renamed from: b */
    public final Timeline.Window f21245b = new Timeline.Window();

    /* renamed from: p */
    public ArrayList f21259p = new ArrayList();

    public C1884n(InterfaceC0601J7 interfaceC0601J7, HandlerWrapper handlerWrapper, C1872b c1872b, ExoPlayer.PreloadConfiguration preloadConfiguration) {
        this.f21246c = interfaceC0601J7;
        this.f21247d = handlerWrapper;
        this.f21248e = c1872b;
        this.f21258o = preloadConfiguration;
    }

    /* renamed from: o */
    public static C12912rY0 m10212o(Timeline timeline, Object obj, long j, long j2, Timeline.Window window, Timeline.Period period) {
        timeline.getPeriodByUid(obj, period);
        timeline.getWindow(period.windowIndex, window);
        int indexOfPeriod = timeline.getIndexOfPeriod(obj);
        Object obj2 = obj;
        while (true) {
            int adGroupCount = period.getAdGroupCount();
            if (adGroupCount == 0) {
                break;
            }
            if ((adGroupCount == 1 && period.isLivePostrollPlaceholder(0)) || !period.isServerSideInsertedAdGroup(period.getRemovedAdGroupCount())) {
                break;
            }
            long j3 = 0;
            if (period.getAdGroupIndexForPositionUs(0L) != -1) {
                break;
            }
            if (period.durationUs != 0) {
                int i = adGroupCount - (period.isLivePostrollPlaceholder(adGroupCount + (-1)) ? 2 : 1);
                for (int i2 = 0; i2 <= i; i2++) {
                    j3 += period.getContentResumeOffsetUs(i2);
                }
                if (period.durationUs > j3) {
                    break;
                }
            }
            if (indexOfPeriod > window.lastPeriodIndex) {
                break;
            }
            timeline.getPeriod(indexOfPeriod, period, true);
            obj2 = Assertions.checkNotNull(period.uid);
            indexOfPeriod++;
        }
        timeline.getPeriodByUid(obj2, period);
        int adGroupIndexForPositionUs = period.getAdGroupIndexForPositionUs(j);
        return adGroupIndexForPositionUs == -1 ? new C12912rY0(obj2, j2, period.getAdGroupIndexAfterPositionUs(j)) : new C12912rY0(obj2, adGroupIndexForPositionUs, period.getFirstAdIndexToPlay(adGroupIndexForPositionUs), j2, -1);
    }

    /* renamed from: a */
    public final C12257nY0 m10213a() {
        C12257nY0 c12257nY0 = this.f21252i;
        if (c12257nY0 == null) {
            return null;
        }
        if (c12257nY0 == this.f21253j) {
            this.f21253j = c12257nY0.f53306l;
        }
        c12257nY0.m32759g();
        int i = this.f21255l - 1;
        this.f21255l = i;
        if (i == 0) {
            this.f21254k = null;
            C12257nY0 c12257nY02 = this.f21252i;
            this.f21256m = c12257nY02.f53296b;
            this.f21257n = c12257nY02.f53300f.f54043a.f56199d;
        }
        this.f21252i = this.f21252i.f53306l;
        m10224l();
        return this.f21252i;
    }

    /* renamed from: b */
    public final void m10214b() {
        if (this.f21255l == 0) {
            return;
        }
        C12257nY0 c12257nY0 = (C12257nY0) Assertions.checkStateNotNull(this.f21252i);
        this.f21256m = c12257nY0.f53296b;
        this.f21257n = c12257nY0.f53300f.f54043a.f56199d;
        while (c12257nY0 != null) {
            c12257nY0.m32759g();
            c12257nY0 = c12257nY0.f53306l;
        }
        this.f21252i = null;
        this.f21254k = null;
        this.f21253j = null;
        this.f21255l = 0;
        m10224l();
    }

    /* renamed from: c */
    public final C12422oY0 m10215c(Timeline timeline, C12257nY0 c12257nY0, long j) {
        Object obj;
        long j2;
        long j3;
        long j4;
        C12422oY0 c12422oY0 = c12257nY0.f53300f;
        C12912rY0 c12912rY0 = c12422oY0.f54043a;
        C12912rY0 c12912rY02 = c12422oY0.f54043a;
        long j5 = c12422oY0.f54045c;
        int nextPeriodIndex = timeline.getNextPeriodIndex(timeline.getIndexOfPeriod(c12912rY0.f56196a), this.f21244a, this.f21245b, this.f21250g, this.f21251h);
        if (nextPeriodIndex == -1) {
            return null;
        }
        Timeline.Period period = this.f21244a;
        boolean z = true;
        int i = timeline.getPeriod(nextPeriodIndex, period, true).windowIndex;
        Object checkNotNull = Assertions.checkNotNull(period.uid);
        long j6 = c12912rY02.f56199d;
        long j7 = 0;
        if (timeline.getWindow(i, this.f21245b).firstPeriodIndex == nextPeriodIndex) {
            Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(this.f21245b, this.f21244a, i, C1848C.TIME_UNSET, Math.max(0L, j));
            if (periodPositionUs == null) {
                return null;
            }
            Object obj2 = periodPositionUs.first;
            long longValue = ((Long) periodPositionUs.second).longValue();
            C12257nY0 c12257nY02 = c12257nY0.f53306l;
            if (c12257nY02 == null || !c12257nY02.f53296b.equals(obj2)) {
                long m10228q = m10228q(obj2);
                if (m10228q == -1) {
                    m10228q = this.f21249f;
                    this.f21249f = 1 + m10228q;
                }
                j6 = m10228q;
            } else {
                j6 = c12257nY02.f53300f.f54043a.f56199d;
            }
            obj = obj2;
            j2 = longValue;
            j7 = -9223372036854775807L;
        } else {
            obj = checkNotNull;
            j2 = 0;
        }
        C12912rY0 m10212o = m10212o(timeline, obj, j2, j6, this.f21245b, this.f21244a);
        if (j7 != C1848C.TIME_UNSET && j5 != C1848C.TIME_UNSET) {
            int adGroupCount = timeline.getPeriodByUid(c12912rY02.f56196a, period).getAdGroupCount();
            int removedAdGroupCount = period.getRemovedAdGroupCount();
            if (adGroupCount <= 0 || !period.isServerSideInsertedAdGroup(removedAdGroupCount) || (adGroupCount <= 1 && period.getAdGroupTimeUs(removedAdGroupCount) == Long.MIN_VALUE)) {
                z = false;
            }
            if (m10212o.m33837b() && z) {
                j3 = j2;
                j4 = j5;
                return m10217e(timeline, m10212o, j4, j3);
            }
            if (z) {
                j3 = j5;
                j4 = j7;
                return m10217e(timeline, m10212o, j4, j3);
            }
        }
        j3 = j2;
        j4 = j7;
        return m10217e(timeline, m10212o, j4, j3);
    }

    /* renamed from: d */
    public final C12422oY0 m10216d(Timeline timeline, C12257nY0 c12257nY0, long j) {
        Timeline.Period period;
        Timeline timeline2;
        C12422oY0 c12422oY0 = c12257nY0.f53300f;
        long j2 = (c12257nY0.f53309o + c12422oY0.f54047e) - j;
        if (c12422oY0.f54049g) {
            return m10215c(timeline, c12257nY0, j2);
        }
        C12912rY0 c12912rY0 = c12422oY0.f54043a;
        Object obj = c12912rY0.f56196a;
        int i = c12912rY0.f56200e;
        Timeline.Period period2 = this.f21244a;
        timeline.getPeriodByUid(obj, period2);
        if (!c12912rY0.m33837b()) {
            if (i != -1 && period2.isLivePostrollPlaceholder(i)) {
                return m10215c(timeline, c12257nY0, j2);
            }
            int firstAdIndexToPlay = period2.getFirstAdIndexToPlay(i);
            boolean z = period2.isServerSideInsertedAdGroup(i) && period2.getAdState(i, firstAdIndexToPlay) == 3;
            if (firstAdIndexToPlay != period2.getAdCountInAdGroup(i) && !z) {
                return m10218f(timeline, c12912rY0.f56196a, c12912rY0.f56200e, firstAdIndexToPlay, c12422oY0.f54047e, c12912rY0.f56199d);
            }
            timeline.getPeriodByUid(obj, period2);
            long adGroupTimeUs = period2.getAdGroupTimeUs(i);
            return m10219g(timeline, c12912rY0.f56196a, adGroupTimeUs == Long.MIN_VALUE ? period2.durationUs : period2.getContentResumeOffsetUs(i) + adGroupTimeUs, c12422oY0.f54047e, c12912rY0.f56199d);
        }
        int i2 = c12912rY0.f56197b;
        int adCountInAdGroup = period2.getAdCountInAdGroup(i2);
        if (adCountInAdGroup == -1) {
            return null;
        }
        int nextAdIndexToPlay = period2.getNextAdIndexToPlay(i2, c12912rY0.f56198c);
        if (nextAdIndexToPlay < adCountInAdGroup) {
            return m10218f(timeline, c12912rY0.f56196a, i2, nextAdIndexToPlay, c12422oY0.f54045c, c12912rY0.f56199d);
        }
        long j3 = c12422oY0.f54045c;
        if (j3 == C1848C.TIME_UNSET) {
            Pair<Object, Long> periodPositionUs = timeline.getPeriodPositionUs(this.f21245b, period2, period2.windowIndex, C1848C.TIME_UNSET, Math.max(0L, j2));
            period = period2;
            timeline2 = timeline;
            if (periodPositionUs == null) {
                return null;
            }
            j3 = ((Long) periodPositionUs.second).longValue();
        } else {
            period = period2;
            timeline2 = timeline;
        }
        int i3 = c12912rY0.f56197b;
        timeline2.getPeriodByUid(obj, period);
        long adGroupTimeUs2 = period.getAdGroupTimeUs(i3);
        return m10219g(timeline, c12912rY0.f56196a, Math.max(adGroupTimeUs2 == Long.MIN_VALUE ? period.durationUs : period.getContentResumeOffsetUs(i3) + adGroupTimeUs2, j3), c12422oY0.f54045c, c12912rY0.f56199d);
    }

    /* renamed from: e */
    public final C12422oY0 m10217e(Timeline timeline, C12912rY0 c12912rY0, long j, long j2) {
        timeline.getPeriodByUid(c12912rY0.f56196a, this.f21244a);
        return c12912rY0.m33837b() ? m10218f(timeline, c12912rY0.f56196a, c12912rY0.f56197b, c12912rY0.f56198c, j, c12912rY0.f56199d) : m10219g(timeline, c12912rY0.f56196a, j2, j, c12912rY0.f56199d);
    }

    /* renamed from: f */
    public final C12422oY0 m10218f(Timeline timeline, Object obj, int i, int i2, long j, long j2) {
        C12912rY0 c12912rY0 = new C12912rY0(obj, i, i2, j2, -1);
        Timeline.Period period = this.f21244a;
        long adDurationUs = timeline.getPeriodByUid(obj, period).getAdDurationUs(i, i2);
        long adResumePositionUs = i2 == period.getFirstAdIndexToPlay(i) ? period.getAdResumePositionUs() : 0L;
        boolean isServerSideInsertedAdGroup = period.isServerSideInsertedAdGroup(i);
        if (adDurationUs != C1848C.TIME_UNSET && adResumePositionUs >= adDurationUs) {
            adResumePositionUs = Math.max(0L, adDurationUs - 1);
        }
        return new C12422oY0(c12912rY0, adResumePositionUs, j, C1848C.TIME_UNSET, adDurationUs, isServerSideInsertedAdGroup, false, false, false);
    }

    /* renamed from: g */
    public final C12422oY0 m10219g(Timeline timeline, Object obj, long j, long j2, long j3) {
        boolean z;
        long j4;
        long j5;
        long j6;
        long j7 = j;
        Timeline.Period period = this.f21244a;
        timeline.getPeriodByUid(obj, period);
        int adGroupIndexAfterPositionUs = period.getAdGroupIndexAfterPositionUs(j7);
        boolean z2 = adGroupIndexAfterPositionUs != -1 && period.isLivePostrollPlaceholder(adGroupIndexAfterPositionUs);
        if (adGroupIndexAfterPositionUs == -1) {
            if (period.getAdGroupCount() > 0 && period.isServerSideInsertedAdGroup(period.getRemovedAdGroupCount())) {
                z = true;
            }
            z = false;
        } else {
            if (period.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs) && period.getAdGroupTimeUs(adGroupIndexAfterPositionUs) == period.durationUs && period.hasPlayedAdGroup(adGroupIndexAfterPositionUs)) {
                z = true;
                adGroupIndexAfterPositionUs = -1;
            }
            z = false;
        }
        C12912rY0 c12912rY0 = new C12912rY0(obj, j3, adGroupIndexAfterPositionUs);
        boolean z3 = !c12912rY0.m33837b() && adGroupIndexAfterPositionUs == -1;
        boolean m10223k = m10223k(timeline, c12912rY0);
        boolean m10222j = m10222j(timeline, c12912rY0, z3);
        boolean z4 = (adGroupIndexAfterPositionUs == -1 || !period.isServerSideInsertedAdGroup(adGroupIndexAfterPositionUs) || z2) ? false : true;
        if (adGroupIndexAfterPositionUs != -1 && !z2) {
            j5 = period.getAdGroupTimeUs(adGroupIndexAfterPositionUs);
        } else {
            if (!z) {
                j4 = -9223372036854775807L;
                j6 = (j4 != C1848C.TIME_UNSET || j4 == Long.MIN_VALUE) ? period.durationUs : j4;
                if (j6 != C1848C.TIME_UNSET && j7 >= j6) {
                    j7 = Math.max(0L, j6 - ((m10222j && z) ? 0 : 1));
                }
                return new C12422oY0(c12912rY0, j7, j2, j4, j6, z4, z3, m10223k, m10222j);
            }
            j5 = period.durationUs;
        }
        j4 = j5;
        if (j4 != C1848C.TIME_UNSET) {
        }
        if (j6 != C1848C.TIME_UNSET) {
            j7 = Math.max(0L, j6 - ((m10222j && z) ? 0 : 1));
        }
        return new C12422oY0(c12912rY0, j7, j2, j4, j6, z4, z3, m10223k, m10222j);
    }

    /* renamed from: h */
    public final C12422oY0 m10220h(Timeline timeline, C12422oY0 c12422oY0) {
        boolean z;
        C12912rY0 c12912rY0 = c12422oY0.f54043a;
        boolean m33837b = c12912rY0.m33837b();
        int i = c12912rY0.f56200e;
        boolean z2 = false;
        boolean z3 = !m33837b && i == -1;
        int i2 = c12912rY0.f56197b;
        boolean m10223k = m10223k(timeline, c12912rY0);
        boolean m10222j = m10222j(timeline, c12912rY0, z3);
        Object obj = c12422oY0.f54043a.f56196a;
        Timeline.Period period = this.f21244a;
        timeline.getPeriodByUid(obj, period);
        long adGroupTimeUs = (c12912rY0.m33837b() || i == -1) ? -9223372036854775807L : period.getAdGroupTimeUs(i);
        long adDurationUs = c12912rY0.m33837b() ? period.getAdDurationUs(i2, c12912rY0.f56198c) : (adGroupTimeUs == C1848C.TIME_UNSET || adGroupTimeUs == Long.MIN_VALUE) ? period.getDurationUs() : adGroupTimeUs;
        if (c12912rY0.m33837b()) {
            z2 = period.isServerSideInsertedAdGroup(i2);
        } else if (i != -1 && period.isServerSideInsertedAdGroup(i)) {
            z = true;
            return new C12422oY0(c12912rY0, c12422oY0.f54044b, c12422oY0.f54045c, adGroupTimeUs, adDurationUs, z, z3, m10223k, m10222j);
        }
        z = z2;
        return new C12422oY0(c12912rY0, c12422oY0.f54044b, c12422oY0.f54045c, adGroupTimeUs, adDurationUs, z, z3, m10223k, m10222j);
    }

    /* renamed from: i */
    public final void m10221i(Timeline timeline) {
        C12257nY0 c12257nY0;
        int i = 0;
        if (this.f21258o.targetPreloadDurationUs == C1848C.TIME_UNSET || (c12257nY0 = this.f21254k) == null) {
            if (this.f21259p.isEmpty()) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            while (i < this.f21259p.size()) {
                ((C12257nY0) this.f21259p.get(i)).m32759g();
                i++;
            }
            this.f21259p = arrayList;
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Object obj = c12257nY0.f53300f.f54043a.f56196a;
        Timeline.Period period = this.f21244a;
        int nextWindowIndex = timeline.getNextWindowIndex(timeline.getPeriodByUid(obj, period).windowIndex, this.f21250g, this.f21251h);
        Pair<Object, Long> periodPositionUs = nextWindowIndex != -1 ? timeline.getPeriodPositionUs(this.f21245b, this.f21244a, nextWindowIndex, C1848C.TIME_UNSET, 0L) : null;
        if (periodPositionUs != null && !timeline.getWindow(timeline.getPeriodByUid(periodPositionUs.first, period).windowIndex, this.f21245b).isLive()) {
            long m10228q = m10228q(periodPositionUs.first);
            if (m10228q == -1) {
                m10228q = this.f21249f;
                this.f21249f = 1 + m10228q;
            }
            long j = m10228q;
            Object obj2 = periodPositionUs.first;
            long longValue = ((Long) periodPositionUs.second).longValue();
            C12912rY0 m10212o = m10212o(timeline, obj2, longValue, j, this.f21245b, this.f21244a);
            C12422oY0 m10218f = m10212o.m33837b() ? m10218f(timeline, m10212o.f56196a, m10212o.f56197b, m10212o.f56198c, longValue, m10212o.f56199d) : m10219g(timeline, m10212o.f56196a, longValue, C1848C.TIME_UNSET, m10212o.f56199d);
            C12257nY0 m10226n = m10226n(m10218f);
            if (m10226n == null) {
                m10226n = ((ExoPlayerImplInternal) this.f21248e.f21206b).createMediaPeriodHolder(m10218f, (c12257nY0.f53309o + c12257nY0.f53300f.f54047e) - m10218f.f54044b);
            }
            arrayList2.add(m10226n);
        }
        while (i < this.f21259p.size()) {
            ((C12257nY0) this.f21259p.get(i)).m32759g();
            i++;
        }
        this.f21259p = arrayList2;
    }

    /* renamed from: j */
    public final boolean m10222j(Timeline timeline, C12912rY0 c12912rY0, boolean z) {
        int indexOfPeriod = timeline.getIndexOfPeriod(c12912rY0.f56196a);
        if (timeline.getWindow(timeline.getPeriod(indexOfPeriod, this.f21244a).windowIndex, this.f21245b).isDynamic) {
            return false;
        }
        return timeline.isLastPeriod(indexOfPeriod, this.f21244a, this.f21245b, this.f21250g, this.f21251h) && z;
    }

    /* renamed from: k */
    public final boolean m10223k(Timeline timeline, C12912rY0 c12912rY0) {
        boolean z = !c12912rY0.m33837b() && c12912rY0.f56200e == -1;
        Object obj = c12912rY0.f56196a;
        if (z) {
            if (timeline.getWindow(timeline.getPeriodByUid(obj, this.f21244a).windowIndex, this.f21245b).lastPeriodIndex == timeline.getIndexOfPeriod(obj)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: l */
    public final void m10224l() {
        C11500is0 m32841n = AbstractC12315ns0.m32841n();
        for (C12257nY0 c12257nY0 = this.f21252i; c12257nY0 != null; c12257nY0 = c12257nY0.f53306l) {
            m32841n.m29208a(c12257nY0.f53300f.f54043a);
        }
        C12257nY0 c12257nY02 = this.f21253j;
        this.f21247d.post(new RunnableC0400G7(this, m32841n, c12257nY02 == null ? null : c12257nY02.f53300f.f54043a, 23));
    }

    /* renamed from: m */
    public final boolean m10225m(C12257nY0 c12257nY0) {
        Assertions.checkStateNotNull(c12257nY0);
        boolean z = false;
        if (c12257nY0.equals(this.f21254k)) {
            return false;
        }
        this.f21254k = c12257nY0;
        while (true) {
            C12257nY0 c12257nY02 = c12257nY0.f53306l;
            if (c12257nY02 == null) {
                break;
            }
            c12257nY0 = (C12257nY0) Assertions.checkNotNull(c12257nY02);
            if (c12257nY0 == this.f21253j) {
                this.f21253j = this.f21252i;
                z = true;
            }
            c12257nY0.m32759g();
            this.f21255l--;
        }
        C12257nY0 c12257nY03 = (C12257nY0) Assertions.checkNotNull(this.f21254k);
        if (c12257nY03.f53306l != null) {
            c12257nY03.m32754b();
            c12257nY03.f53306l = null;
            c12257nY03.m32755c();
        }
        m10224l();
        return z;
    }

    /* renamed from: n */
    public final C12257nY0 m10226n(C12422oY0 c12422oY0) {
        for (int i = 0; i < this.f21259p.size(); i++) {
            C12422oY0 c12422oY02 = ((C12257nY0) this.f21259p.get(i)).f53300f;
            long j = c12422oY02.f54047e;
            long j2 = c12422oY0.f54047e;
            if ((j == C1848C.TIME_UNSET || j == j2) && c12422oY02.f54044b == c12422oY0.f54044b && c12422oY02.f54043a.equals(c12422oY0.f54043a)) {
                return (C12257nY0) this.f21259p.remove(i);
            }
        }
        return null;
    }

    /* renamed from: p */
    public final C12912rY0 m10227p(Timeline timeline, Object obj, long j) {
        long m10228q;
        int indexOfPeriod;
        Object obj2 = obj;
        Timeline.Period period = this.f21244a;
        int i = timeline.getPeriodByUid(obj2, period).windowIndex;
        Object obj3 = this.f21256m;
        if (obj3 == null || (indexOfPeriod = timeline.getIndexOfPeriod(obj3)) == -1 || timeline.getPeriod(indexOfPeriod, period).windowIndex != i) {
            C12257nY0 c12257nY0 = this.f21252i;
            while (true) {
                if (c12257nY0 == null) {
                    C12257nY0 c12257nY02 = this.f21252i;
                    while (true) {
                        if (c12257nY02 != null) {
                            int indexOfPeriod2 = timeline.getIndexOfPeriod(c12257nY02.f53296b);
                            if (indexOfPeriod2 != -1 && timeline.getPeriod(indexOfPeriod2, period).windowIndex == i) {
                                m10228q = c12257nY02.f53300f.f54043a.f56199d;
                                break;
                            }
                            c12257nY02 = c12257nY02.f53306l;
                        } else {
                            m10228q = m10228q(obj2);
                            if (m10228q == -1) {
                                m10228q = this.f21249f;
                                this.f21249f = 1 + m10228q;
                                if (this.f21252i == null) {
                                    this.f21256m = obj2;
                                    this.f21257n = m10228q;
                                }
                            }
                        }
                    }
                } else {
                    if (c12257nY0.f53296b.equals(obj2)) {
                        m10228q = c12257nY0.f53300f.f54043a.f56199d;
                        break;
                    }
                    c12257nY0 = c12257nY0.f53306l;
                }
            }
        } else {
            m10228q = this.f21257n;
        }
        long j2 = m10228q;
        timeline.getPeriodByUid(obj2, period);
        int i2 = period.windowIndex;
        Timeline.Window window = this.f21245b;
        timeline.getWindow(i2, window);
        boolean z = false;
        for (int indexOfPeriod3 = timeline.getIndexOfPeriod(obj); indexOfPeriod3 >= window.firstPeriodIndex; indexOfPeriod3--) {
            timeline.getPeriod(indexOfPeriod3, period, true);
            boolean z2 = period.getAdGroupCount() > 0;
            z |= z2;
            if (period.getAdGroupIndexForPositionUs(period.durationUs) != -1) {
                obj2 = Assertions.checkNotNull(period.uid);
            }
            if (z && (!z2 || period.durationUs != 0)) {
                break;
            }
        }
        return m10212o(timeline, obj2, j, j2, this.f21245b, this.f21244a);
    }

    /* renamed from: q */
    public final long m10228q(Object obj) {
        for (int i = 0; i < this.f21259p.size(); i++) {
            C12257nY0 c12257nY0 = (C12257nY0) this.f21259p.get(i);
            if (c12257nY0.f53296b.equals(obj)) {
                return c12257nY0.f53300f.f54043a.f56199d;
            }
        }
        return -1L;
    }

    /* renamed from: r */
    public final boolean m10229r(Timeline timeline) {
        Timeline timeline2;
        C12257nY0 c12257nY0 = this.f21252i;
        if (c12257nY0 == null) {
            return true;
        }
        int indexOfPeriod = timeline.getIndexOfPeriod(c12257nY0.f53296b);
        while (true) {
            timeline2 = timeline;
            indexOfPeriod = timeline2.getNextPeriodIndex(indexOfPeriod, this.f21244a, this.f21245b, this.f21250g, this.f21251h);
            while (((C12257nY0) Assertions.checkNotNull(c12257nY0)).f53306l != null && !c12257nY0.f53300f.f54049g) {
                c12257nY0 = c12257nY0.f53306l;
            }
            C12257nY0 c12257nY02 = c12257nY0.f53306l;
            if (indexOfPeriod == -1 || c12257nY02 == null || timeline2.getIndexOfPeriod(c12257nY02.f53296b) != indexOfPeriod) {
                break;
            }
            c12257nY0 = c12257nY02;
            timeline = timeline2;
        }
        boolean m10225m = m10225m(c12257nY0);
        c12257nY0.f53300f = m10220h(timeline2, c12257nY0.f53300f);
        return !m10225m;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0087, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0082, code lost:
    
        r14 = m10225m(r1);
     */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m10230s(androidx.media3.common.Timeline r14, long r15, long r17) {
        /*
            r13 = this;
            nY0 r0 = r13.f21252i
            r1 = 0
        L3:
            r2 = 1
            if (r0 == 0) goto L87
            oY0 r3 = r0.f53300f
            if (r1 != 0) goto L10
            oY0 r1 = r13.m10220h(r14, r3)
            r4 = r15
            goto L30
        L10:
            r4 = r15
            oY0 r6 = r13.m10216d(r14, r1, r4)
            if (r6 != 0) goto L1d
            boolean r14 = r13.m10225m(r1)
        L1b:
            r14 = r14 ^ r2
            return r14
        L1d:
            long r7 = r3.f54044b
            long r9 = r6.f54044b
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 != 0) goto L82
            rY0 r7 = r3.f54043a
            rY0 r8 = r6.f54043a
            boolean r7 = r7.equals(r8)
            if (r7 == 0) goto L82
            r1 = r6
        L30:
            long r6 = r1.f54047e
            long r8 = r3.f54045c
            oY0 r1 = r1.m33014a(r8)
            r0.f53300f = r1
            long r8 = r3.f54047e
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r1 == 0) goto L7c
            int r1 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r1 != 0) goto L4a
            goto L7c
        L4a:
            r0.m32761i()
            int r14 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r14 != 0) goto L57
            r3 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L5a
        L57:
            long r3 = r0.f53309o
            long r3 = r3 + r6
        L5a:
            nY0 r14 = r13.f21253j
            r1 = 0
            if (r0 != r14) goto L71
            oY0 r14 = r0.f53300f
            boolean r14 = r14.f54048f
            if (r14 != 0) goto L71
            r5 = -9223372036854775808
            int r14 = (r17 > r5 ? 1 : (r17 == r5 ? 0 : -1))
            if (r14 == 0) goto L6f
            int r14 = (r17 > r3 ? 1 : (r17 == r3 ? 0 : -1))
            if (r14 < 0) goto L71
        L6f:
            r14 = r2
            goto L72
        L71:
            r14 = r1
        L72:
            boolean r0 = r13.m10225m(r0)
            if (r0 != 0) goto L7b
            if (r14 != 0) goto L7b
            goto L87
        L7b:
            return r1
        L7c:
            nY0 r1 = r0.f53306l
            r12 = r1
            r1 = r0
            r0 = r12
            goto L3
        L82:
            boolean r14 = r13.m10225m(r1)
            goto L1b
        L87:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.exoplayer.C1884n.m10230s(androidx.media3.common.Timeline, long, long):boolean");
    }
}
