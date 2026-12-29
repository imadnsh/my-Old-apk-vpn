package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0080\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LDy;", "Ll11;", "LLy;", "material3_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Dy */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class C0261Dy extends AbstractC11854l11 {

    /* renamed from: a */
    public final C0335F7 f3030a;

    /* renamed from: b */
    public final boolean f3031b;

    /* renamed from: c */
    public final int f3032c;

    public C0261Dy(C0335F7 c0335f7, boolean z, int i) {
        this.f3030a = c0335f7;
        this.f3031b = z;
        this.f3032c = i;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C0803Ly(this.f3030a, this.f3031b, this.f3032c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0261Dy)) {
            return false;
        }
        C0261Dy c0261Dy = (C0261Dy) obj;
        return AbstractC10379bz0.m10859k(this.f3030a, c0261Dy.f3030a) && this.f3031b == c0261Dy.f3031b && this.f3032c == c0261Dy.f3032c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3032c) + AbstractC13186t92.m34587e(this.f3030a.hashCode() * 31, 31, this.f3031b);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ClockDialModifier(state=");
        sb.append(this.f3030a);
        sb.append(", autoSwitchToMinute=");
        sb.append(this.f3031b);
        sb.append(", selection=");
        int i = this.f3032c;
        sb.append((Object) (i == 0 ? "Hour" : i == 1 ? "Minute" : ""));
        sb.append(')');
        return sb.toString();
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C0803Ly c0803Ly = (C0803Ly) abstractC11039g11;
        C0335F7 c0335f7 = this.f3030a;
        c0803Ly.f9052c = c0335f7;
        c0803Ly.f9053d = this.f3031b;
        int i = c0803Ly.f9054e;
        int i2 = this.f3032c;
        if (i == i2) {
            return;
        }
        c0803Ly.f9054e = i2;
        AbstractC13263th0.m34687G(c0803Ly.getCoroutineScope(), null, null, new C0736Ky(c0335f7, null), 3);
    }
}
