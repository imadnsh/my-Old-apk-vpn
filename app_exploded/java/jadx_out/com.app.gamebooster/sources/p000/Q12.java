package p000;

import com.ironsource.C5126m4;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LQ12;", "Ll11;", "LR12;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class Q12 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C0707KV f12159a;

    public Q12(C0707KV c0707kv) {
        this.f12159a = c0707kv;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new R12(AbstractC1676ZI.f19142g, this.f12159a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q12)) {
            return false;
        }
        Q12 q12 = (Q12) obj;
        C7899pa c7899pa = AbstractC1676ZI.f19142g;
        q12.getClass();
        return c7899pa.equals(c7899pa) && AbstractC10379bz0.m10859k(this.f12159a, q12.f12159a);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(IronSourceError.ERROR_RV_SHOW_CALLED_DURING_SHOW * 31, 31, false);
        C0707KV c0707kv = this.f12159a;
        return m34587e + (c0707kv != null ? c0707kv.hashCode() : 0);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "stylusHoverIcon";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(AbstractC1676ZI.f19142g, C5126m4.i.f35933K0);
        c7826oi.m33063c(Boolean.FALSE, "overrideDescendants");
        c7826oi.m33063c(this.f12159a, "touchBoundsExpansion");
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + AbstractC1676ZI.f19142g + ", overrideDescendants=false, touchBoundsExpansion=" + this.f12159a + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        R12 r12 = (R12) abstractC11039g11;
        C7899pa c7899pa = AbstractC1676ZI.f19142g;
        if (!AbstractC10379bz0.m10859k(r12.f46576b, c7899pa)) {
            r12.f46576b = c7899pa;
            if (r12.f46577c) {
                r12.m30123t0();
            }
        }
        r12.f46575a = this.f12159a;
    }
}
