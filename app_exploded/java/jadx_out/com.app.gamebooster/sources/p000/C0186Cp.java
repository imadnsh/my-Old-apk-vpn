package p000;

import com.ironsource.C5126m4;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m32050d2 = {"LCp;", "Ll11;", "LBp;", "foundation"}, m32051k = 1, m32052mv = {2, 0, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* renamed from: Cp */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* data */ class C0186Cp extends AbstractC11854l11 {

    /* renamed from: a */
    public final float f2223a;

    /* renamed from: b */
    public final AbstractC1191Rq f2224b;

    /* renamed from: c */
    public final AS1 f2225c;

    public C0186Cp(float f, AbstractC1191Rq abstractC1191Rq, AS1 as1) {
        this.f2223a = f;
        this.f2224b = abstractC1191Rq;
        this.f2225c = as1;
    }

    @Override // p000.AbstractC11854l11
    public final AbstractC11039g11 create() {
        return new C0119Bp(this.f2223a, this.f2224b, this.f2225c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0186Cp)) {
            return false;
        }
        C0186Cp c0186Cp = (C0186Cp) obj;
        return C0432GV.m2636b(this.f2223a, c0186Cp.f2223a) && AbstractC10379bz0.m10859k(this.f2224b, c0186Cp.f2224b) && AbstractC10379bz0.m10859k(this.f2225c, c0186Cp.f2225c);
    }

    public final int hashCode() {
        return this.f2225c.hashCode() + ((this.f2224b.hashCode() + (Float.hashCode(this.f2223a) * 31)) * 31);
    }

    @Override // p000.AbstractC11854l11
    public final void inspectableProperties(C10537cx0 c10537cx0) {
        c10537cx0.f42949a = "border";
        C7826oi c7826oi = c10537cx0.f42951c;
        c7826oi.m33063c(new C0432GV(this.f2223a), "width");
        AbstractC1191Rq abstractC1191Rq = this.f2224b;
        if (abstractC1191Rq instanceof AX1) {
            AX1 ax1 = (AX1) abstractC1191Rq;
            c7826oi.m33063c(new C8604zz(ax1.f271a), C5126m4.i.f35949V);
            c10537cx0.f42950b = new C8604zz(ax1.f271a);
        } else {
            c7826oi.m33063c(abstractC1191Rq, "brush");
        }
        c7826oi.m33063c(this.f2225c, "shape");
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) C0432GV.m2637c(this.f2223a)) + ", brush=" + this.f2224b + ", shape=" + this.f2225c + ')';
    }

    @Override // p000.AbstractC11854l11
    public final void update(AbstractC11039g11 abstractC11039g11) {
        C0119Bp c0119Bp = (C0119Bp) abstractC11039g11;
        float f = c0119Bp.f1304d;
        C0584Is c0584Is = c0119Bp.f1307g;
        float f2 = this.f2223a;
        if (!C0432GV.m2636b(f, f2)) {
            c0119Bp.f1304d = f2;
            c0584Is.m3687r0();
        }
        AbstractC1191Rq abstractC1191Rq = c0119Bp.f1305e;
        AbstractC1191Rq abstractC1191Rq2 = this.f2224b;
        if (!AbstractC10379bz0.m10859k(abstractC1191Rq, abstractC1191Rq2)) {
            c0119Bp.f1305e = abstractC1191Rq2;
            c0584Is.m3687r0();
        }
        AS1 as1 = c0119Bp.f1306f;
        AS1 as12 = this.f2225c;
        if (AbstractC10379bz0.m10859k(as1, as12)) {
            return;
        }
        c0119Bp.f1306f = as12;
        c0584Is.m3687r0();
        IK1.m3494s0(c0119Bp).m9467H();
    }
}
