package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0083\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LAe2;", "Ll11;", "LBe2;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final /* data */ class Ae2 extends AbstractC11854l11 {

    /* renamed from: a */
    public final SL0 f406a;

    public Ae2(SL0 sl0) {
        this.f406a = sl0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        Be2 be2 = new Be2();
        be2.f1194a = this.f406a;
        return be2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Ae2) && AbstractC10379bz0.m10859k(this.f406a, ((Ae2) obj).f406a);
    }

    public final int hashCode() {
        return this.f406a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "traversablePrefetchState";
        c10537cx0.f42950b = this.f406a;
    }

    public final String toString() {
        return "TraversablePrefetchStateModifierElement(prefetchState=" + this.f406a + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((Be2) abstractC11039g11).f1194a = this.f406a;
    }
}
