package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LkP1;", "Ll11;", "LmP1;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: kP1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
final class C11751kP1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final boolean f50821a;

    /* renamed from: b */
    public final InterfaceC13004s31 f50822b;

    /* renamed from: c */
    public final InterfaceC9396Nu0 f50823c;

    /* renamed from: d */
    public final boolean f50824d;

    /* renamed from: e */
    public final InterfaceC13254te0 f50825e;

    public C11751kP1(boolean z, InterfaceC13004s31 interfaceC13004s31, InterfaceC9396Nu0 interfaceC9396Nu0, boolean z2, InterfaceC13254te0 interfaceC13254te0) {
        this.f50821a = z;
        this.f50822b = interfaceC13004s31;
        this.f50823c = interfaceC9396Nu0;
        this.f50824d = z2;
        this.f50825e = interfaceC13254te0;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C12077mP1 c12077mP1 = new C12077mP1(this.f50822b, this.f50823c, false, this.f50824d, null, null, this.f50825e);
        c12077mP1.f52460z = this.f50821a;
        return c12077mP1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C11751kP1.class != obj.getClass()) {
            return false;
        }
        C11751kP1 c11751kP1 = (C11751kP1) obj;
        return this.f50821a == c11751kP1.f50821a && AbstractC10379bz0.m10859k(this.f50822b, c11751kP1.f50822b) && AbstractC10379bz0.m10859k(this.f50823c, c11751kP1.f50823c) && this.f50824d == c11751kP1.f50824d && this.f50825e == c11751kP1.f50825e;
    }

    public final int hashCode() {
        int hashCode = Boolean.hashCode(this.f50821a) * 31;
        InterfaceC13004s31 interfaceC13004s31 = this.f50822b;
        int hashCode2 = (hashCode + (interfaceC13004s31 != null ? interfaceC13004s31.hashCode() : 0)) * 31;
        InterfaceC9396Nu0 interfaceC9396Nu0 = this.f50823c;
        return this.f50825e.hashCode() + AbstractC13186t92.m34587e(AbstractC13186t92.m34587e((hashCode2 + (interfaceC9396Nu0 != null ? interfaceC9396Nu0.hashCode() : 0)) * 31, 31, false), 961, this.f50824d);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "selectable";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(Boolean.valueOf(this.f50821a), "selected");
        c7826oi.m33063c(this.f50822b, "interactionSource");
        c7826oi.m33063c(this.f50823c, "indicationNodeFactory");
        c7826oi.m33063c(Boolean.valueOf(this.f50824d), "enabled");
        c7826oi.m33063c(null, "role");
        c7826oi.m33063c(this.f50825e, "onClick");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C12077mP1 c12077mP1 = (C12077mP1) abstractC11039g11;
        boolean z = c12077mP1.f52460z;
        boolean z2 = this.f50821a;
        if (z != z2) {
            c12077mP1.f52460z = z2;
            IK1.m3494s0(c12077mP1).m9467H();
        }
        c12077mP1.m31399F0(this.f50822b, this.f50823c, false, this.f50824d, null, null, this.f50825e);
    }
}
