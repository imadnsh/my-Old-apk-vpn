package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LeK0;", "Ll11;", "LfK0;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: eK0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C10762eK0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f44017a;

    /* renamed from: b */
    public final boolean f44018b;

    public C10762eK0(float f, boolean z) {
        this.f44017a = f;
        this.f44018b = z;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C10925fK0 c10925fK0 = new C10925fK0();
        c10925fK0.f44894a = this.f44017a;
        c10925fK0.f44895b = this.f44018b;
        return c10925fK0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C10762eK0 c10762eK0 = obj instanceof C10762eK0 ? (C10762eK0) obj : null;
        return c10762eK0 != null && this.f44017a == c10762eK0.f44017a && this.f44018b == c10762eK0.f44018b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f44018b) + (Float.hashCode(this.f44017a) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "weight";
        float f = this.f44017a;
        c10537cx0.f42950b = Float.valueOf(f);
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(Float.valueOf(f), "weight");
        c7826oi.m33063c(Boolean.valueOf(this.f44018b), "fill");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C10925fK0 c10925fK0 = (C10925fK0) abstractC11039g11;
        c10925fK0.f44894a = this.f44017a;
        c10925fK0.f44895b = this.f44018b;
    }
}
