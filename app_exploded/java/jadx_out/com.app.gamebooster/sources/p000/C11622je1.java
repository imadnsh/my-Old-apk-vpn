package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lje1;", "Ll11;", "Lke1;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: je1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final class C11622je1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final Function1 f50173a;

    public C11622je1(Function1 function1) {
        this.f50173a = function1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C11785ke1 c11785ke1 = new C11785ke1();
        c11785ke1.f51046a = this.f50173a;
        long j = Integer.MIN_VALUE;
        c11785ke1.f51047b = (j & 4294967295L) | (j << 32);
        return c11785ke1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C11622je1) {
            return this.f50173a == ((C11622je1) obj).f50173a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f50173a.hashCode();
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "onSizeChanged";
        c10537cx0.f42951c.m33063c(this.f50173a, "onSizeChanged");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C11785ke1 c11785ke1 = (C11785ke1) abstractC11039g11;
        c11785ke1.f51046a = this.f50173a;
        long j = Integer.MIN_VALUE;
        c11785ke1.f51047b = (j & 4294967295L) | (j << 32);
    }
}
