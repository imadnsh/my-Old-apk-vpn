package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LWo;", "Ll11;", "LXo;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Wo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class C1512Wo extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f17192a;

    public C1512Wo(Function1 function1) {
        this.f17192a = function1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C1576Xo(this.f17192a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1512Wo) {
            return this.f17192a == ((C1512Wo) obj).f17192a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17192a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "graphicsLayer";
        c10537cx0.f42951c.m33063c(this.f17192a, "block");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        AbstractC11715k91 abstractC11715k91;
        C1576Xo c1576Xo = (C1576Xo) abstractC11039g11;
        Function1 function1 = this.f17192a;
        c1576Xo.f18001a = function1;
        if (c1576Xo.getNode().isAttached() && (abstractC11715k91 = IK1.m3492q0(c1576Xo, 2).f50654p) != null) {
            abstractC11715k91.m31880s1(function1, true);
        }
    }
}
