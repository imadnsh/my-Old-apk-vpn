package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LqA;", "Ll11;", "LtA;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: qA */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C7941qA extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13004s31 f55368a;

    /* renamed from: b */
    public final InterfaceC13254te0 f55369b;

    public C7941qA(InterfaceC13254te0 interfaceC13254te0, InterfaceC13004s31 interfaceC13004s31) {
        this.f55368a = interfaceC13004s31;
        this.f55369b = interfaceC13254te0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C8154tA(this.f55369b, this.f55368a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7941qA.class != obj.getClass()) {
            return false;
        }
        C7941qA c7941qA = (C7941qA) obj;
        return AbstractC10379bz0.m10859k(this.f55368a, c7941qA.f55368a) && this.f55369b == c7941qA.f55369b;
    }

    public final int hashCode() {
        InterfaceC13004s31 interfaceC13004s31 = this.f55368a;
        return Boolean.hashCode(true) + ((this.f55369b.hashCode() + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((interfaceC13004s31 != null ? interfaceC13004s31.hashCode() : 0) * 961, 31, false), 29791, true)) * 923521);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "combinedClickable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(null, "indicationNodeFactory");
        c7826oi.m33063c(this.f55368a, "interactionSource");
        Boolean bool = Boolean.TRUE;
        c7826oi.m33063c(bool, "enabled");
        c7826oi.m33063c(null, "onClickLabel");
        c7826oi.m33063c(null, "role");
        c7826oi.m33063c(this.f55369b, "onClick");
        c7826oi.m33063c(null, "onDoubleClick");
        c7826oi.m33063c(null, "onLongClick");
        c7826oi.m33063c(null, "onLongClickLabel");
        c7826oi.m33063c(bool, "hapticFeedbackEnabled");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        Z32 z32;
        C8154tA c8154tA = (C8154tA) abstractC11039g11;
        c8154tA.getClass();
        boolean z = !c8154tA.f49688h;
        c8154tA.m31399F0(this.f55368a, null, false, true, null, null, this.f55369b);
        if (!z || (z32 = c8154tA.f49692l) == null) {
            return;
        }
        z32.m8801t0();
    }
}
