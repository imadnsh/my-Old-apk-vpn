package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LLu0;", "Ll11;", "LMu0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Lu0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C9288Lu0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC9672Sx0 f9006a;

    /* renamed from: b */
    public final InterfaceC9396Nu0 f9007b;

    public C9288Lu0(InterfaceC9672Sx0 interfaceC9672Sx0, InterfaceC9396Nu0 interfaceC9396Nu0) {
        this.f9006a = interfaceC9672Sx0;
        this.f9007b = interfaceC9396Nu0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        InterfaceC0620JQ mo4970a = this.f9007b.mo4970a(this.f9006a);
        C9342Mu0 c9342Mu0 = new C9342Mu0();
        c9342Mu0.f9740c = mo4970a;
        c9342Mu0.m4337r0(mo4970a);
        return c9342Mu0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9288Lu0)) {
            return false;
        }
        C9288Lu0 c9288Lu0 = (C9288Lu0) obj;
        return AbstractC10379bz0.m10859k(this.f9006a, c9288Lu0.f9006a) && AbstractC10379bz0.m10859k(this.f9007b, c9288Lu0.f9007b);
    }

    public final int hashCode() {
        return this.f9007b.hashCode() + (this.f9006a.hashCode() * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "indication";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f9006a, "interactionSource");
        c7826oi.m33063c(this.f9007b, "indication");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C9342Mu0 c9342Mu0 = (C9342Mu0) abstractC11039g11;
        InterfaceC0620JQ mo4970a = this.f9007b.mo4970a(this.f9006a);
        c9342Mu0.m4338s0(c9342Mu0.f9740c);
        c9342Mu0.f9740c = mo4970a;
        c9342Mu0.m4337r0(mo4970a);
    }
}
