package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LGm2;", "Ll11;", "LHm2;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Gm2 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC7718n7 f5237a;

    public Gm2(InterfaceC7718n7 interfaceC7718n7) {
        this.f5237a = interfaceC7718n7;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        Hm2 hm2 = new Hm2();
        hm2.f5976a = this.f5237a;
        return hm2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Gm2 gm2 = obj instanceof Gm2 ? (Gm2) obj : null;
        if (gm2 == null) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f5237a, gm2.f5237a);
    }

    public final int hashCode() {
        return Float.hashCode(((C0184Cn) this.f5237a).f2216a);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "align";
        c10537cx0.f42950b = this.f5237a;
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((Hm2) abstractC11039g11).f5976a = this.f5237a;
    }
}
