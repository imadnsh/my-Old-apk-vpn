package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LEW;", "Ll11;", "LDW;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: EW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C0296EW extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f3436a;

    public C0296EW(Function1 function1) {
        this.f3436a = function1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C0233DW c0233dw = new C0233DW();
        c0233dw.f2706a = this.f3436a;
        return c0233dw;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0296EW) {
            return this.f3436a == ((C0296EW) obj).f3436a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3436a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "drawBehind";
        c10537cx0.f42951c.m33063c(this.f3436a, "onDraw");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C0233DW) abstractC11039g11).f2706a = this.f3436a;
    }
}
