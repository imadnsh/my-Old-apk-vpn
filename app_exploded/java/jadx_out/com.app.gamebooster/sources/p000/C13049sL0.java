package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LsL0;", "Ll11;", "LvL0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: sL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class C13049sL0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13701wL0 f56922a;

    /* renamed from: b */
    public final C13893xZ1 f56923b;

    /* renamed from: c */
    public final EnumC8937Fg1 f56924c;

    public C13049sL0(InterfaceC13701wL0 interfaceC13701wL0, C13893xZ1 c13893xZ1, EnumC8937Fg1 enumC8937Fg1) {
        this.f56922a = interfaceC13701wL0;
        this.f56923b = c13893xZ1;
        this.f56924c = enumC8937Fg1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C13538vL0 c13538vL0 = new C13538vL0();
        c13538vL0.f58992a = this.f56922a;
        c13538vL0.f58993b = this.f56923b;
        c13538vL0.f58994c = this.f56924c;
        return c13538vL0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13049sL0)) {
            return false;
        }
        C13049sL0 c13049sL0 = (C13049sL0) obj;
        return AbstractC10379bz0.m10859k(this.f56922a, c13049sL0.f56922a) && AbstractC10379bz0.m10859k(this.f56923b, c13049sL0.f56923b) && this.f56924c == c13049sL0.f56924c;
    }

    public final int hashCode() {
        return this.f56924c.hashCode() + AbstractC13186t92.m34587e((this.f56923b.hashCode() + (this.f56922a.hashCode() * 31)) * 31, 31, false);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C13538vL0 c13538vL0 = (C13538vL0) abstractC11039g11;
        c13538vL0.f58992a = this.f56922a;
        c13538vL0.f58993b = this.f56923b;
        c13538vL0.f58994c = this.f56924c;
    }
}
