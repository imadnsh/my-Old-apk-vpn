package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lkl0;", "Ll11;", "Lpl0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: kl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C11805kl0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13004s31 f51107a;

    public C11805kl0(InterfaceC13004s31 interfaceC13004s31) {
        this.f51107a = interfaceC13004s31;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C12623pl0 c12623pl0 = new C12623pl0();
        c12623pl0.f55051a = this.f51107a;
        return c12623pl0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C11805kl0) && AbstractC10379bz0.m10859k(((C11805kl0) obj).f51107a, this.f51107a);
    }

    public final int hashCode() {
        return this.f51107a.hashCode() * 31;
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "hoverable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f51107a, "interactionSource");
        c7826oi.m33063c(Boolean.TRUE, "enabled");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C12623pl0 c12623pl0 = (C12623pl0) abstractC11039g11;
        InterfaceC13004s31 interfaceC13004s31 = c12623pl0.f55051a;
        InterfaceC13004s31 interfaceC13004s312 = this.f51107a;
        if (AbstractC10379bz0.m10859k(interfaceC13004s31, interfaceC13004s312)) {
            return;
        }
        c12623pl0.m33403t0();
        c12623pl0.f55051a = interfaceC13004s312;
    }
}
