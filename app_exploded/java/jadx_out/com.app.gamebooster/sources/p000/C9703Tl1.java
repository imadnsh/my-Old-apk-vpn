package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LTl1;", "Ll11;", "LUl1;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Tl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class C9703Tl1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C9271Ll1 f14978a;

    public C9703Tl1(C9271Ll1 c9271Ll1) {
        this.f14978a = c9271Ll1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C9757Ul1 c9757Ul1 = new C9757Ul1();
        c9757Ul1.f15699a = 1.0f;
        c9757Ul1.f15700b = this.f14978a;
        return c9757Ul1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9703Tl1)) {
            return false;
        }
        C9703Tl1 c9703Tl1 = (C9703Tl1) obj;
        c9703Tl1.getClass();
        return AbstractC10379bz0.m10859k(this.f14978a, c9703Tl1.f14978a);
    }

    public final int hashCode() {
        C9271Ll1 c9271Ll1 = this.f14978a;
        return Float.hashCode(1.0f) + ((c9271Ll1 != null ? c9271Ll1.hashCode() : 0) * 961);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "fillParentMaxWidth";
        c10537cx0.f42950b = Float.valueOf(1.0f);
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C9757Ul1 c9757Ul1 = (C9757Ul1) abstractC11039g11;
        c9757Ul1.f15699a = 1.0f;
        c9757Ul1.f15700b = this.f14978a;
    }
}
