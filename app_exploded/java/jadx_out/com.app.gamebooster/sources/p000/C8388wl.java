package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lwl;", "Ll11;", "LHl;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: wl */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class C8388wl extends AbstractC11854l11 {

    /* renamed from: a */
    public final long f59932a;

    /* renamed from: b */
    public final AbstractC1191Rq f59933b;

    /* renamed from: c */
    public final float f59934c;

    /* renamed from: d */
    public final AS1 f59935d;

    /* renamed from: e */
    public final C7952qL f59936e;

    public C8388wl(long j, AbstractC1191Rq abstractC1191Rq, AS1 as1, int i) {
        C7952qL c7952qL = C7952qL.f55450A;
        j = (i & 1) != 0 ? C8604zz.f62154g : j;
        abstractC1191Rq = (i & 2) != 0 ? null : abstractC1191Rq;
        this.f59932a = j;
        this.f59933b = abstractC1191Rq;
        this.f59934c = 1.0f;
        this.f59935d = as1;
        this.f59936e = c7952qL;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C0514Hl c0514Hl = new C0514Hl();
        c0514Hl.f5963a = this.f59932a;
        c0514Hl.f5964b = this.f59933b;
        c0514Hl.f5965c = this.f59934c;
        c0514Hl.f5966d = this.f59935d;
        c0514Hl.f5967e = 9205357640488583168L;
        return c0514Hl;
    }

    public final boolean equals(Object obj) {
        C8388wl c8388wl = obj instanceof C8388wl ? (C8388wl) obj : null;
        return c8388wl != null && C8604zz.m36409c(this.f59932a, c8388wl.f59932a) && AbstractC10379bz0.m10859k(this.f59933b, c8388wl.f59933b) && this.f59934c == c8388wl.f59934c && AbstractC10379bz0.m10859k(this.f59935d, c8388wl.f59935d);
    }

    public final int hashCode() {
        int i = C8604zz.f62155h;
        int hashCode = Long.hashCode(this.f59932a) * 31;
        AbstractC1191Rq abstractC1191Rq = this.f59933b;
        return this.f59935d.hashCode() + AbstractC8432xM.m35716b(this.f59934c, (hashCode + (abstractC1191Rq != null ? abstractC1191Rq.hashCode() : 0)) * 31, 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        this.f59936e.getClass();
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C0514Hl c0514Hl = (C0514Hl) abstractC11039g11;
        c0514Hl.f5963a = this.f59932a;
        c0514Hl.f5964b = this.f59933b;
        c0514Hl.f5965c = this.f59934c;
        AS1 as1 = c0514Hl.f5966d;
        AS1 as12 = this.f59935d;
        if (!AbstractC10379bz0.m10859k(as1, as12)) {
            c0514Hl.f5966d = as12;
            IK1.m3494s0(c0514Hl).m9467H();
        }
        AbstractC10216az0.m10525u(c0514Hl);
    }
}
