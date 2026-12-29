package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"Lua2;", "Ll11;", "Lza2;", "material3_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: ua2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
final /* data */ class C13407ua2 extends AbstractC11854l11 {

    /* renamed from: a */
    public final InterfaceC9672Sx0 f58537a;

    /* renamed from: b */
    public final boolean f58538b;

    public C13407ua2(InterfaceC9672Sx0 interfaceC9672Sx0, boolean z) {
        this.f58537a = interfaceC9672Sx0;
        this.f58538b = z;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        C14220za2 c14220za2 = new C14220za2();
        c14220za2.f61884a = this.f58537a;
        c14220za2.f61885b = this.f58538b;
        c14220za2.f61889f = Float.NaN;
        c14220za2.f61890g = Float.NaN;
        return c14220za2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13407ua2)) {
            return false;
        }
        C13407ua2 c13407ua2 = (C13407ua2) obj;
        return AbstractC10379bz0.m10859k(this.f58537a, c13407ua2.f58537a) && this.f58538b == c13407ua2.f58538b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f58538b) + (this.f58537a.hashCode() * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "switchThumb";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f58537a, "interactionSource");
        c7826oi.m33063c(Boolean.valueOf(this.f58538b), "checked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThumbElement(interactionSource=");
        sb.append(this.f58537a);
        sb.append(", checked=");
        return GD0.m2532n(sb, this.f58538b, ')');
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C14220za2 c14220za2 = (C14220za2) abstractC11039g11;
        c14220za2.f61884a = this.f58537a;
        boolean z = c14220za2.f61885b;
        boolean z2 = this.f58538b;
        if (z != z2) {
            IK1.m3494s0(c14220za2).m9466G();
        }
        c14220za2.f61885b = z2;
        if (c14220za2.f61888e == null && !Float.isNaN(c14220za2.f61890g)) {
            c14220za2.f61888e = AbstractC12937rh0.m33907a(c14220za2.f61890g);
        }
        if (c14220za2.f61887d != null || Float.isNaN(c14220za2.f61889f)) {
            return;
        }
        c14220za2.f61887d = AbstractC12937rh0.m33907a(c14220za2.f61889f);
    }
}
