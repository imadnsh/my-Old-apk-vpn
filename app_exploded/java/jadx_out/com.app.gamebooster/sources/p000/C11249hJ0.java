package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LhJ0;", "Ll11;", "LiJ0;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: hJ0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final /* data */ class C11249hJ0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Object f46214a;

    public C11249hJ0(Object obj) {
        this.f46214a = obj;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C11412iJ0 c11412iJ0 = new C11412iJ0();
        c11412iJ0.f47044a = this.f46214a;
        return c11412iJ0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11249hJ0) && AbstractC10379bz0.m10859k(this.f46214a, ((C11249hJ0) obj).f46214a);
    }

    public final int hashCode() {
        return this.f46214a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "layoutId";
        c10537cx0.f42950b = this.f46214a;
    }

    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.f46214a + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C11412iJ0) abstractC11039g11).f47044a = this.f46214a;
    }
}
