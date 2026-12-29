package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LL12;", "Ll11;", "LO12;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class L12 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13254te0 f8376a;

    public L12(InterfaceC13254te0 interfaceC13254te0) {
        this.f8376a = interfaceC13254te0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new O12(this.f8376a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof L12) {
            return this.f8376a == ((L12) obj).f8376a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f8376a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "stylusHandwriting";
        c10537cx0.f42951c.m33063c(this.f8376a, "onHandwritingSlopExceeded");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((O12) abstractC11039g11).f10600c = this.f8376a;
    }
}
