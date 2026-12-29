package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LKx;", "Ll11;", "LMx;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Kx */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C0735Kx extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC13004s31 f8290a;

    /* renamed from: b */
    public final InterfaceC9396Nu0 f8291b;

    /* renamed from: c */
    public final boolean f8292c;

    /* renamed from: d */
    public final boolean f8293d;

    /* renamed from: e */
    public final String f8294e;

    /* renamed from: f */
    public final C12720qJ1 f8295f;

    /* renamed from: g */
    public final InterfaceC13254te0 f8296g;

    public C0735Kx(InterfaceC13004s31 interfaceC13004s31, InterfaceC9396Nu0 interfaceC9396Nu0, boolean z, boolean z2, String str, C12720qJ1 c12720qJ1, InterfaceC13254te0 interfaceC13254te0) {
        this.f8290a = interfaceC13004s31;
        this.f8291b = interfaceC9396Nu0;
        this.f8292c = z;
        this.f8293d = z2;
        this.f8294e = str;
        this.f8295f = c12720qJ1;
        this.f8296g = interfaceC13254te0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C0866Mx(this.f8290a, this.f8291b, this.f8292c, this.f8293d, this.f8294e, this.f8295f, this.f8296g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0735Kx.class != obj.getClass()) {
            return false;
        }
        C0735Kx c0735Kx = (C0735Kx) obj;
        return AbstractC10379bz0.m10859k(this.f8290a, c0735Kx.f8290a) && AbstractC10379bz0.m10859k(this.f8291b, c0735Kx.f8291b) && this.f8292c == c0735Kx.f8292c && this.f8293d == c0735Kx.f8293d && AbstractC10379bz0.m10859k(this.f8294e, c0735Kx.f8294e) && AbstractC10379bz0.m10859k(this.f8295f, c0735Kx.f8295f) && this.f8296g == c0735Kx.f8296g;
    }

    public final int hashCode() {
        InterfaceC13004s31 interfaceC13004s31 = this.f8290a;
        int hashCode = (interfaceC13004s31 != null ? interfaceC13004s31.hashCode() : 0) * 31;
        InterfaceC9396Nu0 interfaceC9396Nu0 = this.f8291b;
        int m34587e = AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((hashCode + (interfaceC9396Nu0 != null ? interfaceC9396Nu0.hashCode() : 0)) * 31, 31, this.f8292c), 31, this.f8293d);
        String str = this.f8294e;
        int hashCode2 = (m34587e + (str != null ? str.hashCode() : 0)) * 31;
        C12720qJ1 c12720qJ1 = this.f8295f;
        return this.f8296g.hashCode() + ((hashCode2 + (c12720qJ1 != null ? Integer.hashCode(c12720qJ1.f55431a) : 0)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "clickable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(Boolean.valueOf(this.f8293d), "enabled");
        c7826oi.m33063c(this.f8296g, "onClick");
        c7826oi.m33063c(this.f8294e, "onClickLabel");
        c7826oi.m33063c(this.f8295f, "role");
        c7826oi.m33063c(this.f8290a, "interactionSource");
        c7826oi.m33063c(this.f8291b, "indicationNodeFactory");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C0866Mx) abstractC11039g11).m31399F0(this.f8290a, this.f8291b, this.f8292c, this.f8293d, this.f8294e, this.f8295f, this.f8296g);
    }
}
