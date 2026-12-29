package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LL42;", "Ll11;", "LM42;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class L42 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Yt2 f8421a;

    public L42(Yt2 yt2) {
        this.f8421a = yt2;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C13833x80 c13833x80 = QF0.f12353e;
        M42 m42 = new M42();
        m42.f9160a = c13833x80;
        m42.f9161b = c13833x80;
        m42.f9162c = c13833x80;
        m42.f9163d = this.f8421a;
        return m42;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L42) {
            return this.f8421a == ((L42) obj).f8421a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8421a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        M42 m42 = (M42) abstractC11039g11;
        Yt2 yt2 = m42.f9163d;
        Yt2 yt22 = this.f8421a;
        if (yt2 != yt22) {
            m42.f9163d = yt22;
            Xt2 xt2 = m42.f9164e;
            if (xt2 != null) {
                C0504Hb c0504Hb = xt2.f18076c;
                if (AbstractC10379bz0.m10859k(c0504Hb, m42.f9162c)) {
                    return;
                }
                m42.f9162c = c0504Hb;
                m42.m4620r0();
            }
        }
    }
}
