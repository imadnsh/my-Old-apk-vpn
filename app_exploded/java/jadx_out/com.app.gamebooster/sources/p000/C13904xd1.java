package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lxd1;", "Ll11;", "Lyd1;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: xd1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class C13904xd1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f60492a;

    /* renamed from: b */
    public final C12188n40 f60493b;

    public C13904xd1(Function1 function1, C12188n40 c12188n40) {
        this.f60492a = function1;
        this.f60493b = c12188n40;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C14066yd1 c14066yd1 = new C14066yd1();
        c14066yd1.f61306a = this.f60492a;
        c14066yd1.f61307b = true;
        return c14066yd1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C13904xd1 c13904xd1 = obj instanceof C13904xd1 ? (C13904xd1) obj : null;
        return c13904xd1 != null && this.f60492a == c13904xd1.f60492a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f60492a.hashCode() * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        this.f60493b.invoke(c10537cx0);
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.f60492a + ", rtlAware=true)";
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C14066yd1 c14066yd1 = (C14066yd1) abstractC11039g11;
        Function1 function1 = c14066yd1.f61306a;
        Function1 function12 = this.f60492a;
        if (function1 != function12 || !c14066yd1.f61307b) {
            IK1.m3494s0(c14066yd1).m9481X(false);
        }
        c14066yd1.f61306a = function12;
        c14066yd1.f61307b = true;
    }
}
