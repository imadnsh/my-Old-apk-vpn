package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LSF0;", "Ll11;", "LUF0;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class SF0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f13762a;

    /* renamed from: b */
    public final Function1 f13763b;

    public SF0(Function1 function1, Function1 function12) {
        this.f13762a = function1;
        this.f13763b = function12;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        UF0 uf0 = new UF0();
        uf0.f15301a = this.f13762a;
        uf0.f15302b = this.f13763b;
        return uf0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SF0)) {
            return false;
        }
        SF0 sf0 = (SF0) obj;
        return this.f13762a == sf0.f13762a && this.f13763b == sf0.f13763b;
    }

    public final int hashCode() {
        Function1 function1 = this.f13762a;
        int hashCode = (function1 != null ? function1.hashCode() : 0) * 31;
        Function1 function12 = this.f13763b;
        return hashCode + (function12 != null ? function12.hashCode() : 0);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        Function1 function1 = this.f13762a;
        if (function1 != null) {
            c10537cx0.f42949a = "onKeyEvent";
            c10537cx0.f42951c.m33063c(function1, "onKeyEvent");
        }
        Function1 function12 = this.f13763b;
        if (function12 != null) {
            c10537cx0.f42949a = "onPreviewKeyEvent";
            c10537cx0.f42951c.m33063c(function12, "onPreviewKeyEvent");
        }
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        UF0 uf0 = (UF0) abstractC11039g11;
        uf0.f15301a = this.f13762a;
        uf0.f15302b = this.f13763b;
    }
}
