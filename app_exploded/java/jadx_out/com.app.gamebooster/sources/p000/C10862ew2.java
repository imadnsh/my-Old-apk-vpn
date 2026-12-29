package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lew2;", "Ll11;", "Lfw2;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ew2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class C10862ew2 extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f44487a;

    public C10862ew2(float f) {
        this.f44487a = f;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C11025fw2 c11025fw2 = new C11025fw2();
        c11025fw2.f45315a = this.f44487a;
        return c11025fw2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10862ew2) && Float.compare(this.f44487a, ((C10862ew2) obj).f44487a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f44487a);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "zIndex";
        c10537cx0.f42951c.m33063c(Float.valueOf(this.f44487a), "zIndex");
    }

    public final String toString() {
        return AbstractC0804Lz.m4596m(new StringBuilder("ZIndexElement(zIndex="), this.f44487a, ')');
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C11025fw2) abstractC11039g11).f45315a = this.f44487a;
    }
}
