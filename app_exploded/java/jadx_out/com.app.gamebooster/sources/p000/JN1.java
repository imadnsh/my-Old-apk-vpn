package p000;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LJN1;", "Ll11;", "LLN1;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class JN1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC10608dO1 f7074a;

    /* renamed from: b */
    public final EnumC8937Fg1 f7075b;

    /* renamed from: c */
    public final boolean f7076c;

    /* renamed from: d */
    public final boolean f7077d;

    /* renamed from: e */
    public final InterfaceC10083a90 f7078e;

    /* renamed from: f */
    public final InterfaceC13004s31 f7079f;

    /* renamed from: g */
    public final InterfaceC0657Jq f7080g;

    /* renamed from: h */
    public final boolean f7081h;

    /* renamed from: i */
    public final C8083s9 f7082i;

    public JN1(C8083s9 c8083s9, InterfaceC0657Jq interfaceC0657Jq, InterfaceC10083a90 interfaceC10083a90, InterfaceC13004s31 interfaceC13004s31, EnumC8937Fg1 enumC8937Fg1, InterfaceC10608dO1 interfaceC10608dO1, boolean z, boolean z2, boolean z3) {
        this.f7074a = interfaceC10608dO1;
        this.f7075b = enumC8937Fg1;
        this.f7076c = z;
        this.f7077d = z2;
        this.f7078e = interfaceC10083a90;
        this.f7079f = interfaceC13004s31;
        this.f7080g = interfaceC0657Jq;
        this.f7081h = z3;
        this.f7082i = c8083s9;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        LN1 ln1 = new LN1();
        ln1.f8657c = this.f7074a;
        ln1.f8658d = this.f7075b;
        ln1.f8659e = this.f7076c;
        ln1.f8660f = this.f7077d;
        ln1.f8661g = this.f7078e;
        ln1.f8662h = this.f7079f;
        ln1.f8663i = this.f7080g;
        ln1.f8664j = this.f7081h;
        ln1.f8665k = this.f7082i;
        return ln1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || JN1.class != obj.getClass()) {
            return false;
        }
        JN1 jn1 = (JN1) obj;
        return AbstractC10379bz0.m10859k(this.f7074a, jn1.f7074a) && this.f7075b == jn1.f7075b && this.f7076c == jn1.f7076c && this.f7077d == jn1.f7077d && AbstractC10379bz0.m10859k(this.f7078e, jn1.f7078e) && AbstractC10379bz0.m10859k(this.f7079f, jn1.f7079f) && AbstractC10379bz0.m10859k(this.f7080g, jn1.f7080g) && this.f7081h == jn1.f7081h && AbstractC10379bz0.m10859k(this.f7082i, jn1.f7082i);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((this.f7075b.hashCode() + (this.f7074a.hashCode() * 31)) * 31, 31, this.f7076c), 31, this.f7077d);
        InterfaceC10083a90 interfaceC10083a90 = this.f7078e;
        int hashCode = (m34587e + (interfaceC10083a90 != null ? interfaceC10083a90.hashCode() : 0)) * 31;
        InterfaceC13004s31 interfaceC13004s31 = this.f7079f;
        int hashCode2 = (hashCode + (interfaceC13004s31 != null ? interfaceC13004s31.hashCode() : 0)) * 31;
        InterfaceC0657Jq interfaceC0657Jq = this.f7080g;
        int m34587e2 = AbstractC13186t92.m34587e((hashCode2 + (interfaceC0657Jq != null ? interfaceC0657Jq.hashCode() : 0)) * 31, 31, this.f7081h);
        C8083s9 c8083s9 = this.f7082i;
        return m34587e2 + (c8083s9 != null ? c8083s9.hashCode() : 0);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "scrollableArea";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f7074a, "state");
        c7826oi.m33063c(this.f7075b, C5126m4.i.f35979n);
        if (!this.f7081h) {
            c7826oi.m33063c(this.f7082i, "overscrollEffect");
        }
        c7826oi.m33063c(Boolean.valueOf(this.f7076c), "enabled");
        c7826oi.m33063c(Boolean.valueOf(this.f7077d), "reverseScrolling");
        c7826oi.m33063c(this.f7078e, "flingBehavior");
        c7826oi.m33063c(this.f7079f, "interactionSource");
        c7826oi.m33063c(this.f7080g, "bringIntoViewSpec");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        InterfaceC13004s31 interfaceC13004s31 = this.f7079f;
        ((LN1) abstractC11039g11).m4334w0(this.f7082i, this.f7080g, this.f7078e, interfaceC13004s31, this.f7075b, this.f7074a, this.f7081h, this.f7076c, this.f7077d);
    }
}
