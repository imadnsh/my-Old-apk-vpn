package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lyq;", "Ll11;", "LBq;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: yq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
final class C8530yq extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC8462xq f61436a;

    public C8530yq(InterfaceC8462xq interfaceC8462xq) {
        this.f61436a = interfaceC8462xq;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C0120Bq c0120Bq = new C0120Bq();
        c0120Bq.f1312a = this.f61436a;
        return c0120Bq;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8530yq) {
            return AbstractC10379bz0.m10859k(this.f61436a, ((C8530yq) obj).f61436a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f61436a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "bringIntoViewRequester";
        c10537cx0.f42951c.m33063c(this.f61436a, "bringIntoViewRequester");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C0120Bq c0120Bq = (C0120Bq) abstractC11039g11;
        InterfaceC8462xq interfaceC8462xq = c0120Bq.f1312a;
        if (interfaceC8462xq instanceof C0056Aq) {
            AbstractC10379bz0.m10863o(interfaceC8462xq, "null cannot be cast to non-null type androidx.compose.foundation.relocation.BringIntoViewRequesterImpl");
            ((C0056Aq) interfaceC8462xq).f529a.m8115k(c0120Bq);
        }
        InterfaceC8462xq interfaceC8462xq2 = this.f61436a;
        if (interfaceC8462xq2 instanceof C0056Aq) {
            ((C0056Aq) interfaceC8462xq2).f529a.m8107b(c0120Bq);
        }
        c0120Bq.f1312a = interfaceC8462xq2;
    }
}
