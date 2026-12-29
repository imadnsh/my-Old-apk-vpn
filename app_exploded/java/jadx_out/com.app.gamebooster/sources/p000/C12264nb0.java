package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lnb0;", "Ll11;", "Lqb0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: nb0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class C12264nb0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13004s31 f53335a;

    public C12264nb0(InterfaceC13004s31 interfaceC13004s31) {
        this.f53335a = interfaceC13004s31;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C12756qb0(this.f53335a, 1, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C12264nb0) {
            return AbstractC10379bz0.m10859k(this.f53335a, ((C12264nb0) obj).f53335a);
        }
        return false;
    }

    public final int hashCode() {
        InterfaceC13004s31 interfaceC13004s31 = this.f53335a;
        if (interfaceC13004s31 != null) {
            return interfaceC13004s31.hashCode();
        }
        return 0;
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "focusable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(Boolean.TRUE, "enabled");
        c7826oi.m33063c(this.f53335a, "interactionSource");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C12756qb0) abstractC11039g11).m33554w0(this.f53335a);
    }
}
