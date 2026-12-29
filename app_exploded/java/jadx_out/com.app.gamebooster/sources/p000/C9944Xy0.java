package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LXy0;", "Ll11;", "LZy0;", "foundation-layout"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Xy0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class C9944Xy0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final EnumC9836Vy0 f18154a;

    public C9944Xy0(EnumC9836Vy0 enumC9836Vy0) {
        this.f18154a = enumC9836Vy0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C10052Zy0 c10052Zy0 = new C10052Zy0(0);
        c10052Zy0.f19726b = this.f18154a;
        c10052Zy0.f19727c = true;
        return c10052Zy0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        C9944Xy0 c9944Xy0 = obj instanceof C9944Xy0 ? (C9944Xy0) obj : null;
        return c9944Xy0 != null && this.f18154a == c9944Xy0.f18154a;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.f18154a.hashCode() * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C10052Zy0 c10052Zy0 = (C10052Zy0) abstractC11039g11;
        c10052Zy0.f19726b = this.f18154a;
        c10052Zy0.f19727c = true;
    }
}
