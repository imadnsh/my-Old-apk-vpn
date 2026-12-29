package p000;

import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.util.Util;

/* renamed from: VM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1414VM {

    /* renamed from: a */
    public final Timeline.Period f16216a;

    /* renamed from: b */
    public AbstractC12315ns0 f16217b;

    /* renamed from: c */
    public C11896lG1 f16218c;

    /* renamed from: d */
    public C12912rY0 f16219d;

    /* renamed from: e */
    public C12912rY0 f16220e;

    /* renamed from: f */
    public C12912rY0 f16221f;

    public C1414VM(Timeline.Period period) {
        this.f16216a = period;
        C11663js0 c11663js0 = AbstractC12315ns0.f53588b;
        this.f16217b = C11081gG1.f45491e;
        this.f16218c = C11896lG1.f51448g;
    }

    /* renamed from: b */
    public static C12912rY0 m7621b(Player player, AbstractC12315ns0 abstractC12315ns0, C12912rY0 c12912rY0, Timeline.Period period) {
        Timeline currentTimeline = player.getCurrentTimeline();
        int currentPeriodIndex = player.getCurrentPeriodIndex();
        Object uidOfPeriod = currentTimeline.isEmpty() ? null : currentTimeline.getUidOfPeriod(currentPeriodIndex);
        int adGroupIndexAfterPositionUs = (player.isPlayingAd() || currentTimeline.isEmpty()) ? -1 : currentTimeline.getPeriod(currentPeriodIndex, period).getAdGroupIndexAfterPositionUs(Util.msToUs(player.getCurrentPosition()) - period.getPositionInWindowUs());
        for (int i = 0; i < abstractC12315ns0.size(); i++) {
            C12912rY0 c12912rY02 = (C12912rY0) abstractC12315ns0.get(i);
            if (m7622c(c12912rY02, uidOfPeriod, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
                return c12912rY02;
            }
        }
        if (abstractC12315ns0.isEmpty() && c12912rY0 != null && m7622c(c12912rY0, uidOfPeriod, player.isPlayingAd(), player.getCurrentAdGroupIndex(), player.getCurrentAdIndexInAdGroup(), adGroupIndexAfterPositionUs)) {
            return c12912rY0;
        }
        return null;
    }

    /* renamed from: c */
    public static boolean m7622c(C12912rY0 c12912rY0, Object obj, boolean z, int i, int i2, int i3) {
        Object obj2 = c12912rY0.f56196a;
        int i4 = c12912rY0.f56197b;
        if (!obj2.equals(obj)) {
            return false;
        }
        if (z && i4 == i && c12912rY0.f56198c == i2) {
            return true;
        }
        return !z && i4 == -1 && c12912rY0.f56200e == i3;
    }

    /* renamed from: a */
    public final void m7623a(C12807qs0 c12807qs0, C12912rY0 c12912rY0, Timeline timeline) {
        if (c12912rY0 == null) {
            return;
        }
        if (timeline.getIndexOfPeriod(c12912rY0.f56196a) != -1) {
            c12807qs0.m33705b(c12912rY0, timeline);
            return;
        }
        Timeline timeline2 = (Timeline) this.f16218c.get(c12912rY0);
        if (timeline2 != null) {
            c12807qs0.m33705b(c12912rY0, timeline2);
        }
    }

    /* renamed from: d */
    public final void m7624d(Timeline timeline) {
        C12807qs0 m33975a = AbstractC12970rs0.m33975a();
        if (this.f16217b.isEmpty()) {
            m7623a(m33975a, this.f16220e, timeline);
            if (!AbstractC0492HP.m3139w(this.f16221f, this.f16220e)) {
                m7623a(m33975a, this.f16221f, timeline);
            }
            if (!AbstractC0492HP.m3139w(this.f16219d, this.f16220e) && !AbstractC0492HP.m3139w(this.f16219d, this.f16221f)) {
                m7623a(m33975a, this.f16219d, timeline);
            }
        } else {
            for (int i = 0; i < this.f16217b.size(); i++) {
                m7623a(m33975a, (C12912rY0) this.f16217b.get(i), timeline);
            }
            if (!this.f16217b.contains(this.f16219d)) {
                m7623a(m33975a, this.f16219d, timeline);
            }
        }
        this.f16218c = m33975a.m33704a(true);
    }
}
