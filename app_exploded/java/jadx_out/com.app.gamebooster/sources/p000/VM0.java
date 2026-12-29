package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LVM0;", "Ll11;", "LXM0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final /* data */ class VM0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C1078Q9 f16222a;

    /* renamed from: b */
    public final C10768eN0 f16223b;

    /* renamed from: c */
    public final C12694q82 f16224c;

    public VM0(C1078Q9 c1078q9, C10768eN0 c10768eN0, C12694q82 c12694q82) {
        this.f16222a = c1078q9;
        this.f16223b = c10768eN0;
        this.f16224c = c12694q82;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new XM0(this.f16222a, this.f16223b, this.f16224c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VM0)) {
            return false;
        }
        VM0 vm0 = (VM0) obj;
        return AbstractC10379bz0.m10859k(this.f16222a, vm0.f16222a) && AbstractC10379bz0.m10859k(this.f16223b, vm0.f16223b) && AbstractC10379bz0.m10859k(this.f16224c, vm0.f16224c);
    }

    public final int hashCode() {
        return this.f16224c.hashCode() + ((this.f16223b.hashCode() + (this.f16222a.hashCode() * 31)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    public final String toString() {
        return "LegacyAdaptingPlatformTextInputModifier(serviceAdapter=" + this.f16222a + ", legacyTextFieldState=" + this.f16223b + ", textFieldSelectionManager=" + this.f16224c + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        XM0 xm0 = (XM0) abstractC11039g11;
        if (xm0.isAttached()) {
            xm0.f17625a.mo5917c();
            xm0.f17625a.m5926k(xm0);
        }
        xm0.f17625a = this.f16222a;
        if (xm0.isAttached()) {
            C1078Q9 c1078q9 = xm0.f17625a;
            if (c1078q9.f12276a != null) {
                AbstractC13634vw0.m35246c("Expected textInputModifierNode to be null");
            }
            c1078q9.f12276a = xm0;
        }
        xm0.f17626b = this.f16223b;
        xm0.f17627c = this.f16224c;
    }
}
