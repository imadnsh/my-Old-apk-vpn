package p000;

import androidx.compose.p003ui.platform.AndroidComposeView;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00030\u0001¨\u0006\u0004"}, m32050d2 = {"Lv8;", "Ll11;", "Ll8;", "Landroidx/compose/ui/platform/AndroidComposeView;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: v8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8283v8 extends AbstractC11854l11 {

    /* renamed from: a */
    public final /* synthetic */ AndroidComposeView f58859a;

    public C8283v8(AndroidComposeView androidComposeView) {
        this.f58859a = androidComposeView;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C7588l8(this.f58859a);
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.f58859a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "rootModifier";
    }

    @Override // p000.AbstractC11854l11
    public final /* bridge */ /* synthetic */ void update(AbstractC11039g11 abstractC11039g11) {
    }
}
