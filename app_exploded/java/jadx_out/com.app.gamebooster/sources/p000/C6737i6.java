package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Li6;", "Ll11;", "Lj6;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: i6 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final class C6737i6 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C6719hq f46915a;

    public C6737i6(C6719hq c6719hq) {
        this.f46915a = c6719hq;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C7448j6 c7448j6 = new C7448j6();
        c7448j6.f49793c = this.f46915a;
        C7507k0 c7507k0 = new C7507k0(c7448j6, 6);
        C6672h6 c6672h6 = new C6672h6();
        c6672h6.f46039a = c7507k0;
        c7448j6.m4337r0(c6672h6);
        return c7448j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C6737i6) {
            return this.f46915a == ((C6737i6) obj).f46915a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f46915a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "addTextContextMenuDataComponentsWithResources";
        c10537cx0.f42951c.m33063c(this.f46915a, "builder");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C7448j6) abstractC11039g11).f49793c = this.f46915a;
    }
}
