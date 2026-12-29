package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LeO1;", "Ll11;", "LDN1;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: eO1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10771eO1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final HN1 f44074a;

    /* renamed from: b */
    public final boolean f44075b;

    public C10771eO1(HN1 hn1, boolean z) {
        this.f44074a = hn1;
        this.f44075b = z;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        DN1 dn1 = new DN1();
        dn1.f2631a = this.f44074a;
        dn1.f2632b = this.f44075b;
        dn1.f2633c = true;
        return dn1;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10771eO1)) {
            return false;
        }
        C10771eO1 c10771eO1 = (C10771eO1) obj;
        return AbstractC10379bz0.m10859k(this.f44074a, c10771eO1.f44074a) && this.f44075b == c10771eO1.f44075b;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC13186t92.m34587e(this.f44074a.hashCode() * 31, 31, this.f44075b);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "scroll";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f44074a, "state");
        c7826oi.m33063c(Boolean.valueOf(this.f44075b), "reverseScrolling");
        c7826oi.m33063c(Boolean.TRUE, "isVertical");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        DN1 dn1 = (DN1) abstractC11039g11;
        dn1.f2631a = this.f44074a;
        dn1.f2632b = this.f44075b;
        dn1.f2633c = true;
    }
}
