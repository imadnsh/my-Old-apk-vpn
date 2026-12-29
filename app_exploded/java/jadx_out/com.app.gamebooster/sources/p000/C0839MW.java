package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LMW;", "Ll11;", "LNW;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: MW */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C0839MW extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f9380a;

    public C0839MW(Function1 function1) {
        this.f9380a = function1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C0903NW c0903nw = new C0903NW();
        c0903nw.f10207a = this.f9380a;
        return c0903nw;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0839MW) {
            return this.f9380a == ((C0839MW) obj).f9380a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f9380a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "drawWithContent";
        c10537cx0.f42951c.m33063c(this.f9380a, "onDraw");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C0903NW) abstractC11039g11).f10207a = this.f9380a;
    }
}
