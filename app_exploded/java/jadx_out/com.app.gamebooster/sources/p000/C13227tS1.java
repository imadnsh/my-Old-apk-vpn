package p000;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LtS1;", "Ll11;", "LXo;", "ui"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: tS1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final /* data */ class C13227tS1 extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f57705a;

    /* renamed from: b */
    public final AS1 f57706b;

    /* renamed from: c */
    public final boolean f57707c;

    /* renamed from: d */
    public final long f57708d;

    /* renamed from: e */
    public final long f57709e;

    public C13227tS1(float f, AS1 as1, boolean z, long j, long j2) {
        this.f57705a = f;
        this.f57706b = as1;
        this.f57707c = z;
        this.f57708d = j;
        this.f57709e = j2;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C1576Xo(new C9739Uc1(this, 7));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13227tS1)) {
            return false;
        }
        C13227tS1 c13227tS1 = (C13227tS1) obj;
        return C0432GV.m2636b(this.f57705a, c13227tS1.f57705a) && AbstractC10379bz0.m10859k(this.f57706b, c13227tS1.f57706b) && this.f57707c == c13227tS1.f57707c && C8604zz.m36409c(this.f57708d, c13227tS1.f57708d) && C8604zz.m36409c(this.f57709e, c13227tS1.f57709e);
    }

    public final int hashCode() {
        int m34587e = AbstractC13186t92.m34587e((this.f57706b.hashCode() + (Float.hashCode(this.f57705a) * 31)) * 31, 31, this.f57707c);
        int i = C8604zz.f62155h;
        return Long.hashCode(this.f57709e) + AbstractC9327Mm1.m4799f(m34587e, 31, this.f57708d);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "shadow";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(new C0432GV(this.f57705a), "elevation");
        c7826oi.m33063c(this.f57706b, "shape");
        c7826oi.m33063c(Boolean.valueOf(this.f57707c), "clip");
        c7826oi.m33063c(new C8604zz(this.f57708d), "ambientColor");
        c7826oi.m33063c(new C8604zz(this.f57709e), "spotColor");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) C0432GV.m2637c(this.f57705a));
        sb.append(", shape=");
        sb.append(this.f57706b);
        sb.append(", clip=");
        sb.append(this.f57707c);
        sb.append(", ambientColor=");
        GD0.m2536r(this.f57708d, ", spotColor=", sb);
        sb.append((Object) C8604zz.m36415i(this.f57709e));
        sb.append(')');
        return sb.toString();
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        AbstractC11715k91 abstractC11715k91;
        C1576Xo c1576Xo = (C1576Xo) abstractC11039g11;
        C9739Uc1 c9739Uc1 = new C9739Uc1(this, 7);
        c1576Xo.f18001a = c9739Uc1;
        if (c1576Xo.getNode().isAttached() && (abstractC11715k91 = IK1.m3492q0(c1576Xo, 2).f50654p) != null) {
            abstractC11715k91.m31880s1(c9739Uc1, true);
        }
    }
}
