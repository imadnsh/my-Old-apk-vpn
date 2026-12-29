package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lsk1;", "Ll11;", "Luk1;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: sk1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class C13110sk1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC12947rk1 f57203a;

    /* renamed from: b */
    public final C11599jV0 f57204b;

    public C13110sk1(InterfaceC12947rk1 interfaceC12947rk1, C11599jV0 c11599jV0) {
        this.f57203a = interfaceC12947rk1;
        this.f57204b = c11599jV0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C13436uk1 c13436uk1 = new C13436uk1();
        c13436uk1.f58629a = this.f57203a;
        return c13436uk1;
    }

    public final boolean equals(Object obj) {
        C13110sk1 c13110sk1 = obj instanceof C13110sk1 ? (C13110sk1) obj : null;
        if (c13110sk1 == null) {
            return false;
        }
        return AbstractC10379bz0.m10859k(this.f57203a, c13110sk1.f57203a);
    }

    public final int hashCode() {
        return this.f57203a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        this.f57204b.invoke(c10537cx0);
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C13436uk1) abstractC11039g11).f58629a = this.f57203a;
    }
}
