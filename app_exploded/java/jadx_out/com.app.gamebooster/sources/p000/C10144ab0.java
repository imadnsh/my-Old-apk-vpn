package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lab0;", "Ll11;", "Lcb0;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ab0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* data */ class C10144ab0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C10002Za0 f20152a;

    public C10144ab0(C10002Za0 c10002Za0) {
        this.f20152a = c10002Za0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C10470cb0 c10470cb0 = new C10470cb0();
        c10470cb0.f22618a = this.f20152a;
        return c10470cb0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C10144ab0) && AbstractC10379bz0.m10859k(this.f20152a, ((C10144ab0) obj).f20152a);
    }

    public final int hashCode() {
        return this.f20152a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "focusRequester";
        c10537cx0.f42951c.m33063c(this.f20152a, "focusRequester");
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f20152a + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C10470cb0 c10470cb0 = (C10470cb0) abstractC11039g11;
        c10470cb0.f22618a.f19411a.m8115k(c10470cb0);
        C10002Za0 c10002Za0 = this.f20152a;
        c10470cb0.f22618a = c10002Za0;
        c10002Za0.f19411a.m8107b(c10470cb0);
    }
}
