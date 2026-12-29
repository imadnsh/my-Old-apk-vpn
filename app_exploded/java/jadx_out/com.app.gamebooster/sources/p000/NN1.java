package p000;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LNN1;", "Ll11;", "LcO1;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class NN1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC10608dO1 f10098a;

    /* renamed from: b */
    public final EnumC8937Fg1 f10099b;

    /* renamed from: c */
    public final boolean f10100c;

    /* renamed from: d */
    public final boolean f10101d;

    /* renamed from: e */
    public final InterfaceC13004s31 f10102e;

    public NN1(InterfaceC10608dO1 interfaceC10608dO1, EnumC8937Fg1 enumC8937Fg1, boolean z, boolean z2, InterfaceC13004s31 interfaceC13004s31) {
        this.f10098a = interfaceC10608dO1;
        this.f10099b = enumC8937Fg1;
        this.f10100c = z;
        this.f10101d = z2;
        this.f10102e = interfaceC13004s31;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C10444cO1(null, null, null, this.f10102e, this.f10099b, this.f10098a, this.f10100c, this.f10101d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NN1)) {
            return false;
        }
        NN1 nn1 = (NN1) obj;
        return AbstractC10379bz0.m10859k(this.f10098a, nn1.f10098a) && this.f10099b == nn1.f10099b && this.f10100c == nn1.f10100c && this.f10101d == nn1.f10101d && AbstractC10379bz0.m10859k(this.f10102e, nn1.f10102e);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((this.f10099b.hashCode() + (this.f10098a.hashCode() * 31)) * 961, 31, this.f10100c), 961, this.f10101d);
        InterfaceC13004s31 interfaceC13004s31 = this.f10102e;
        return (m34587e + (interfaceC13004s31 != null ? interfaceC13004s31.hashCode() : 0)) * 31;
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "scrollable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f10099b, C5126m4.i.f35979n);
        c7826oi.m33063c(this.f10098a, "state");
        c7826oi.m33063c(null, "overscrollEffect");
        c7826oi.m33063c(Boolean.valueOf(this.f10100c), "enabled");
        c7826oi.m33063c(Boolean.valueOf(this.f10101d), "reverseDirection");
        c7826oi.m33063c(null, "flingBehavior");
        c7826oi.m33063c(this.f10102e, "interactionSource");
        c7826oi.m33063c(null, "bringIntoViewSpec");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C10444cO1) abstractC11039g11).m11033M0(null, null, null, this.f10102e, this.f10099b, this.f10098a, this.f10100c, this.f10101d);
    }
}
