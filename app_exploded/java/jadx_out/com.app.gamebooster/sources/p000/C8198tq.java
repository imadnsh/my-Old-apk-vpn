package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Ltq;", "Ll11;", "Lwq;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: tq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class C8198tq extends AbstractC11854l11 {

    /* renamed from: a */
    public final C8182tb f58014a;

    public C8198tq(C8182tb c8182tb) {
        this.f58014a = c8182tb;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C8393wq(this.f58014a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8198tq) {
            return this.f58014a == ((C8198tq) obj).f58014a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f58014a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "requestRectangleBringIntoViewBridge";
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C8393wq c8393wq = (C8393wq) abstractC11039g11;
        C8182tb c8182tb = this.f58014a;
        c8393wq.f59981a = c8182tb;
        if (c8393wq.isAttached()) {
            c8182tb.invoke(c8393wq.f59982b);
        }
    }
}
