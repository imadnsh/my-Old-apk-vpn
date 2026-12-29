package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LVk0;", "Ll11;", "LWk0;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Vk0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C9808Vk0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C0117Bn f16458a;

    public C9808Vk0(C0117Bn c0117Bn) {
        this.f16458a = c0117Bn;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C9862Wk0 c9862Wk0 = new C9862Wk0();
        c9862Wk0.f17160a = this.f16458a;
        return c9862Wk0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C9808Vk0 c9808Vk0 = obj instanceof C9808Vk0 ? (C9808Vk0) obj : null;
        if (c9808Vk0 == null) {
            return false;
        }
        return this.f16458a.equals(c9808Vk0.f16458a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f16458a.f1293a);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "align";
        c10537cx0.f42950b = this.f16458a;
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C9862Wk0) abstractC11039g11).f17160a = this.f16458a;
    }
}
