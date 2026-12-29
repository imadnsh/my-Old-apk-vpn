package p000;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lri;", "Ll11;", "Lvi;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ri */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
final class C8055ri extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f56355a;

    public C8055ri(float f) {
        this.f56355a = f;
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        AbstractC12819qw0.m33730a("aspectRatio " + f + " must be > 0");
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C8321vi c8321vi = new C8321vi();
        c8321vi.f59284a = this.f56355a;
        return c8321vi;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C8055ri c8055ri = obj instanceof C8055ri ? (C8055ri) obj : null;
        if (c8055ri == null || this.f56355a != c8055ri.f56355a) {
            return false;
        }
        ((C8055ri) obj).getClass();
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + (Float.hashCode(this.f56355a) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C8321vi) abstractC11039g11).f59284a = this.f56355a;
    }
}
