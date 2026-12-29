package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LyL0;", "Ll11;", "LzL0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: yL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
final /* data */ class C14026yL0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final BL0 f61044a;

    public C14026yL0(BL0 bl0) {
        this.f61044a = bl0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C14188zL0 c14188zL0 = new C14188zL0();
        c14188zL0.f61789a = this.f61044a;
        return c14188zL0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C14026yL0) && AbstractC10379bz0.m10859k(this.f61044a, ((C14026yL0) obj).f61044a);
    }

    public final int hashCode() {
        return this.f61044a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "DisplayingDisappearingItemsElement";
    }

    public final String toString() {
        return "DisplayingDisappearingItemsElement(animator=" + this.f61044a + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C14188zL0 c14188zL0 = (C14188zL0) abstractC11039g11;
        BL0 bl0 = c14188zL0.f61789a;
        BL0 bl02 = this.f61044a;
        if (AbstractC10379bz0.m10859k(bl0, bl02) || !c14188zL0.getNode().isAttached()) {
            return;
        }
        BL0 bl03 = c14188zL0.f61789a;
        bl03.m519f();
        bl03.f988b = null;
        c14188zL0.f61789a = bl02;
    }
}
