package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Le72;", "Ll11;", "Lh72;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: e72, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C10732e72 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C10898f82 f43841a;

    public C10732e72(C10898f82 c10898f82) {
        this.f43841a = c10898f82;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C11221h72(this.f43841a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10732e72) {
            return this.f43841a == ((C10732e72) obj).f43841a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f43841a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "TextContextMenuGestures";
        c10537cx0.f42951c.m33063c(this.f43841a, "onPreShowContextMenu");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C11221h72) abstractC11039g11).f46119c = this.f43841a;
    }
}
