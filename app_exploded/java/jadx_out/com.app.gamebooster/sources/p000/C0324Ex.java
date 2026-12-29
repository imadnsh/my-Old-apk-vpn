package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003¨\u0006\u0004"}, m32050d2 = {"LEx;", "Ll11;", "LaG;", "LMP1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Ex */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0324Ex extends AbstractC11854l11 implements MP1 {

    /* renamed from: a */
    public final Function1 f3866a;

    public C0324Ex(Function1 function1) {
        this.f3866a = function1;
    }

    @Override // p000.MP1
    /* renamed from: b */
    public final KP1 mo2043b() {
        KP1 kp1 = new KP1();
        kp1.f7902c = false;
        kp1.f7903d = true;
        this.f3866a.invoke(kp1);
        return kp1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C1740aG(false, true, this.f3866a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0324Ex) {
            return this.f3866a == ((C0324Ex) obj).f3866a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f3866a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "clearAndSetSemantics";
        NP1.m4971a(c10537cx0, mo2043b());
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C1740aG) abstractC11039g11).f19911c = this.f3866a;
    }
}
