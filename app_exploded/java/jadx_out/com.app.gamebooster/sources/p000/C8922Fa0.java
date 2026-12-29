package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LFa0;", "Ll11;", "LGa0;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Fa0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C8922Fa0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f4377a;

    public C8922Fa0(Function1 function1) {
        this.f4377a = function1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C8976Ga0 c8976Ga0 = new C8976Ga0();
        c8976Ga0.f5091a = this.f4377a;
        return c8976Ga0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8922Fa0) {
            return this.f4377a == ((C8922Fa0) obj).f4377a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f4377a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "onFocusChanged";
        c10537cx0.f42951c.m33063c(this.f4377a, "onFocusChanged");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C8976Ga0) abstractC11039g11).f5091a = this.f4377a;
    }
}
