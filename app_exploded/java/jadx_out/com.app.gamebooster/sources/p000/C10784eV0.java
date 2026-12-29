package p000;

import android.view.View;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LeV0;", "Ll11;", "LhV0;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: eV0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10784eV0 extends AbstractC11854l11 {

    /* renamed from: a */
    public final C1689ZV f44137a;

    /* renamed from: b */
    public final C13183t82 f44138b;

    /* renamed from: c */
    public final InterfaceC13937xo1 f44139c;

    public C10784eV0(C1689ZV c1689zv, C13183t82 c13183t82, InterfaceC13937xo1 interfaceC13937xo1) {
        this.f44137a = c1689zv;
        this.f44138b = c13183t82;
        this.f44139c = interfaceC13937xo1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C11273hV0(this.f44137a, this.f44138b, this.f44139c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10784eV0)) {
            return false;
        }
        C1689ZV c1689zv = ((C10784eV0) obj).f44137a;
        return false;
    }

    public final int hashCode() {
        return this.f44139c.hashCode() + ((this.f44138b.hashCode() + AbstractC13186t92.m34587e(AbstractC8432xM.m35716b(Float.NaN, AbstractC8432xM.m35716b(Float.NaN, AbstractC9327Mm1.m4799f(AbstractC13186t92.m34587e(AbstractC8432xM.m35716b(Float.NaN, this.f44137a.hashCode() * 961, 31), 31, true), 31, 9205357640488583168L), 31), 31), 31, true)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "magnifier";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(this.f44137a, "sourceCenter");
        c7826oi.m33063c(null, "magnifierCenter");
        c7826oi.m33063c(Float.valueOf(Float.NaN), "zoom");
        c7826oi.m33063c(new C0625JV(9205357640488583168L), "size");
        c7826oi.m33063c(new C0432GV(Float.NaN), "cornerRadius");
        c7826oi.m33063c(new C0432GV(Float.NaN), "elevation");
        c7826oi.m33063c(Boolean.TRUE, "clippingEnabled");
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C11273hV0 c11273hV0 = (C11273hV0) abstractC11039g11;
        c11273hV0.getClass();
        InterfaceC13937xo1 interfaceC13937xo1 = c11273hV0.f46317c;
        View view = c11273hV0.f46318d;
        InterfaceC2015cR interfaceC2015cR = c11273hV0.f46319e;
        c11273hV0.f46315a = this.f44137a;
        c11273hV0.f46316b = this.f44138b;
        InterfaceC13937xo1 interfaceC13937xo12 = this.f44139c;
        c11273hV0.f46317c = interfaceC13937xo12;
        View m2920U = H02.m2920U(c11273hV0);
        InterfaceC2015cR interfaceC2015cR2 = IK1.m3494s0(c11273hV0).f20688z;
        if (c11273hV0.f46320f != null) {
            XP1 xp1 = AbstractC11436iV0.f47144a;
            if (((!Float.isNaN(Float.NaN) || !Float.isNaN(Float.NaN)) && !interfaceC13937xo12.mo35861b()) || !C0432GV.m2636b(Float.NaN, Float.NaN) || !C0432GV.m2636b(Float.NaN, Float.NaN) || !interfaceC13937xo12.equals(interfaceC13937xo1) || !m2920U.equals(view) || !AbstractC10379bz0.m10859k(interfaceC2015cR2, interfaceC2015cR)) {
                c11273hV0.m30069s0();
            }
        }
        c11273hV0.m30070t0();
    }
}
