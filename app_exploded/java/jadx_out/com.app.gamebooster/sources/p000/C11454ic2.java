package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lic2;", "Ll11;", "Ljc2;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ic2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C11454ic2 extends AbstractC11854l11 {

    /* renamed from: a */
    public final boolean f47210a;

    /* renamed from: b */
    public final InterfaceC13004s31 f47211b;

    /* renamed from: c */
    public final boolean f47212c;

    /* renamed from: d */
    public final C12720qJ1 f47213d;

    /* renamed from: e */
    public final Function1 f47214e;

    public C11454ic2(boolean z, InterfaceC13004s31 interfaceC13004s31, boolean z2, C12720qJ1 c12720qJ1, Function1 function1) {
        this.f47210a = z;
        this.f47211b = interfaceC13004s31;
        this.f47212c = z2;
        this.f47213d = c12720qJ1;
        this.f47214e = function1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C11617jc2(this.f47210a, this.f47211b, this.f47212c, this.f47213d, this.f47214e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11454ic2.class != obj.getClass()) {
            return false;
        }
        C11454ic2 c11454ic2 = (C11454ic2) obj;
        return this.f47210a == c11454ic2.f47210a && AbstractC10379bz0.m10859k(this.f47211b, c11454ic2.f47211b) && this.f47212c == c11454ic2.f47212c && this.f47213d.equals(c11454ic2.f47213d) && this.f47214e == c11454ic2.f47214e;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f47210a) * 31;
        InterfaceC13004s31 interfaceC13004s31 = this.f47211b;
        return this.f47214e.hashCode() + GD0.m2519a(this.f47213d.f55431a, AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((hashCode + (interfaceC13004s31 != null ? interfaceC13004s31.hashCode() : 0)) * 961, 31, false), 31, this.f47212c), 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "toggleable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(c10537cx0.f42950b, "value");
        c7826oi.m33063c(this.f47211b, "interactionSource");
        c7826oi.m33063c(null, "indicationNodeFactory");
        c7826oi.m33063c(Boolean.valueOf(this.f47212c), "enabled");
        c7826oi.m33063c(this.f47213d, "role");
        c7826oi.m33063c(this.f47214e, "onValueChange");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C11617jc2 c11617jc2 = (C11617jc2) abstractC11039g11;
        boolean z = c11617jc2.f50148z;
        boolean z2 = this.f47210a;
        if (z != z2) {
            c11617jc2.f50148z = z2;
            IK1.m3494s0(c11617jc2).m9467H();
        }
        c11617jc2.f50146A = this.f47214e;
        c11617jc2.m31399F0(this.f47211b, null, false, this.f47212c, null, this.f47213d, c11617jc2.f50147B);
    }
}
