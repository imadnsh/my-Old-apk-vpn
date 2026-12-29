package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LXp;", "Ll11;", "LYp;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Xp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class C1577Xp extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC7869p7 f18003a;

    /* renamed from: b */
    public final boolean f18004b;

    public C1577Xp(boolean z, InterfaceC7869p7 interfaceC7869p7) {
        this.f18003a = interfaceC7869p7;
        this.f18004b = z;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C1644Yp c1644Yp = new C1644Yp();
        c1644Yp.f18845a = this.f18003a;
        c1644Yp.f18846b = this.f18004b;
        return c1644Yp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C1577Xp c1577Xp = obj instanceof C1577Xp ? (C1577Xp) obj : null;
        return c1577Xp != null && AbstractC10379bz0.m10859k(this.f18003a, c1577Xp.f18003a) && this.f18004b == c1577Xp.f18004b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f18004b) + (this.f18003a.hashCode() * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C1644Yp c1644Yp = (C1644Yp) abstractC11039g11;
        c1644Yp.f18845a = this.f18003a;
        c1644Yp.f18846b = this.f18004b;
    }
}
