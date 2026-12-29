package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Ll9;", "Ll11;", "LNV;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: l9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7589l9 extends AbstractC11854l11 {

    /* renamed from: a */
    public final /* synthetic */ ViewOnDragListenerC7657m9 f51383a;

    public C7589l9(ViewOnDragListenerC7657m9 viewOnDragListenerC7657m9) {
        this.f51383a = viewOnDragListenerC7657m9;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return this.f51383a.f52152a;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.f51383a.f52152a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "RootDragAndDropNode";
    }

    @Override // p000.AbstractC11854l11
    public final /* bridge */ /* synthetic */ void update(AbstractC11039g11 abstractC11039g11) {
    }
}
