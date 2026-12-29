package p000;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LQp1;", "Ll11;", "LRp1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Qp1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final /* data */ class C9549Qp1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C7899pa f12700a;

    public C9549Qp1(C7899pa c7899pa) {
        this.f12700a = c7899pa;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C9603Rp1(this.f12700a, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C9549Qp1) && this.f12700a.equals(((C9549Qp1) obj).f12700a);
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (this.f12700a.f54911b * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "pointerHoverIcon";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f12700a, C5126m4.i.f35933K0);
        c7826oi.m33063c(Boolean.FALSE, "overrideDescendants");
    }

    public final String toString() {
        return "PointerHoverIconModifierElement(icon=" + this.f12700a + ", overrideDescendants=false)";
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C9603Rp1 c9603Rp1 = (C9603Rp1) abstractC11039g11;
        C7899pa c7899pa = c9603Rp1.f46576b;
        C7899pa c7899pa2 = this.f12700a;
        if (AbstractC10379bz0.m10859k(c7899pa, c7899pa2)) {
            return;
        }
        c9603Rp1.f46576b = c7899pa2;
        if (c9603Rp1.f46577c) {
            c9603Rp1.m30123t0();
        }
    }
}
