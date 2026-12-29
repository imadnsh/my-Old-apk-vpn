package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lae1;", "Ll11;", "Lbe1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ae1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C10154ae1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f20199a;

    public C10154ae1(Function1 function1) {
        this.f20199a = function1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C10317be1 c10317be1 = new C10317be1();
        c10317be1.f21903a = this.f20199a;
        return c10317be1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C10154ae1) {
            return this.f20199a == ((C10154ae1) obj).f20199a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20199a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "onGloballyPositioned";
        c10537cx0.f42951c.m33063c(this.f20199a, "onGloballyPositioned");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        ((C10317be1) abstractC11039g11).f21903a = this.f20199a;
    }
}
