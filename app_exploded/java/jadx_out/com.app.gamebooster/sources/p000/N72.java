package p000;

import com.unity3d.services.UnityAdsConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N72 extends EI0 implements Function2 {

    /* renamed from: i */
    public final /* synthetic */ F92 f9926i;

    /* renamed from: j */
    public final /* synthetic */ F92 f9927j;

    /* renamed from: k */
    public final /* synthetic */ float f9928k;

    /* renamed from: l */
    public final /* synthetic */ InterfaceC10548d02 f9929l;

    /* renamed from: m */
    public final /* synthetic */ Function2 f9930m;

    /* renamed from: n */
    public final /* synthetic */ boolean f9931n;

    /* renamed from: o */
    public final /* synthetic */ InterfaceC10548d02 f9932o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N72(F92 f92, F92 f922, float f, Zd2 zd2, Function2 function2, boolean z, Zd2 zd22) {
        super(2);
        this.f9926i = f92;
        this.f9927j = f922;
        this.f9928k = f;
        this.f9929l = zd2;
        this.f9930m = function2;
        this.f9931n = z;
        this.f9932o = zd22;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        C9547Qo1 c9547Qo1;
        C8737Bo1 c8737Bo1;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        F92 f92 = this.f9926i;
        PX1 px1 = f92.f4060a;
        F92 f922 = this.f9927j;
        PX1 px12 = f922.f4060a;
        D82 d82 = QX1.f12526d;
        D82 d822 = px1.f11631a;
        D82 d823 = px12.f11631a;
        boolean z = d822 instanceof C1318Tq;
        D82 d824 = C82.f1656a;
        float f = this.f9928k;
        if (!z && !(d823 instanceof C1318Tq)) {
            long m36008L = AbstractC14007yB2.m36008L(d822.mo1047b(), d823.mo1047b(), f);
            if (m36008L != 16) {
                d824 = new C1263Sz(m36008L);
            }
        } else if (z && (d823 instanceof C1318Tq)) {
            C1318Tq c1318Tq = (C1318Tq) d822;
            C1318Tq c1318Tq2 = (C1318Tq) d823;
            AbstractC1191Rq abstractC1191Rq = (AbstractC1191Rq) QX1.m6059b(f, c1318Tq.f15008a, c1318Tq2.f15008a);
            float m29056a0 = AbstractC6490eM.m29056a0(c1318Tq.f15009b, c1318Tq2.f15009b, f);
            if (abstractC1191Rq != null) {
                if (abstractC1191Rq instanceof AX1) {
                    long m5959M = QF0.m5959M(m29056a0, ((AX1) abstractC1191Rq).f271a);
                    if (m5959M != 16) {
                        d824 = new C1263Sz(m5959M);
                    }
                } else {
                    if (!(abstractC1191Rq instanceof AbstractC12738qS1)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    d824 = new C1318Tq((AbstractC12738qS1) abstractC1191Rq, m29056a0);
                }
            }
        } else {
            d824 = (D82) QX1.m6059b(f, d822, d823);
        }
        D82 d825 = d824;
        AbstractC9087Ib0 abstractC9087Ib0 = (AbstractC9087Ib0) QX1.m6059b(f, px1.f11636f, px12.f11636f);
        long m6060c = QX1.m6060c(px1.f11632b, px12.f11632b, f);
        C12432oc0 c12432oc0 = px1.f11633c;
        if (c12432oc0 == null) {
            c12432oc0 = C12432oc0.f54095e;
        }
        C12432oc0 c12432oc02 = px12.f11633c;
        if (c12432oc02 == null) {
            c12432oc02 = C12432oc0.f54095e;
        }
        C12432oc0 c12432oc03 = new C12432oc0(C10987fk0.m29587r(AbstractC6490eM.m29057b0(f, c12432oc0.f54099a, c12432oc02.f54099a), 1, 1000));
        C11289hc0 c11289hc0 = (C11289hc0) QX1.m6059b(f, px1.f11634d, px12.f11634d);
        C11452ic0 c11452ic0 = (C11452ic0) QX1.m6059b(f, px1.f11635e, px12.f11635e);
        String str = (String) QX1.m6059b(f, px1.f11637g, px12.f11637g);
        long m6060c2 = QX1.m6060c(px1.f11638h, px12.f11638h, f);
        C1377Um c1377Um = px1.f11639i;
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f3 = c1377Um != null ? c1377Um.f15713a : 0.0f;
        C1377Um c1377Um2 = px12.f11639i;
        if (c1377Um2 != null) {
            f2 = c1377Um2.f15713a;
        }
        float m29056a02 = AbstractC6490eM.m29056a0(f3, f2, f);
        E82 e82 = px1.f11640j;
        E82 e822 = E82.f3158c;
        if (e82 == null) {
            e82 = e822;
        }
        E82 e823 = px12.f11640j;
        if (e823 != null) {
            e822 = e823;
        }
        E82 e824 = new E82(AbstractC6490eM.m29056a0(e82.f3159a, e822.f3159a, f), AbstractC6490eM.m29056a0(e82.f3160b, e822.f3160b, f));
        JQ0 jq0 = (JQ0) QX1.m6059b(f, px1.f11641k, px12.f11641k);
        long m36008L2 = AbstractC14007yB2.m36008L(px1.f11642l, px12.f11642l, f);
        C13506v72 c13506v72 = (C13506v72) QX1.m6059b(f, px1.f11643m, px12.f11643m);
        C13064sS1 c13064sS1 = px1.f11644n;
        if (c13064sS1 == null) {
            c13064sS1 = new C13064sS1();
        }
        C13064sS1 c13064sS12 = px12.f11644n;
        if (c13064sS12 == null) {
            c13064sS12 = new C13064sS1();
        }
        C13064sS1 c13064sS13 = new C13064sS1(AbstractC14007yB2.m36008L(c13064sS1.f57002a, c13064sS12.f57002a, f), AbstractC12937rh0.m33898F(c13064sS1.f57003b, c13064sS12.f57003b, f), AbstractC6490eM.m29056a0(c13064sS1.f57004c, c13064sS12.f57004c, f));
        C9547Qo1 c9547Qo12 = px1.f11645o;
        C9547Qo1 c9547Qo13 = px12.f11645o;
        if (c9547Qo12 == null && c9547Qo13 == null) {
            c9547Qo1 = null;
        } else {
            if (c9547Qo12 == null) {
                c9547Qo12 = C9547Qo1.f12691a;
            }
            c9547Qo1 = c9547Qo12;
        }
        PX1 px13 = new PX1(d825, m6060c, c12432oc03, c11289hc0, c11452ic0, abstractC9087Ib0, str, m6060c2, new C1377Um(m29056a02), e824, jq0, m36008L2, c13506v72, c13064sS13, c9547Qo1, (AbstractC0626JW) QX1.m6059b(f, px1.f11646p, px12.f11646p));
        C12787ql1 c12787ql1 = f92.f4061b;
        C12787ql1 c12787ql12 = f922.f4061b;
        int i = AbstractC12950rl1.f56441b;
        int i2 = ((J62) QX1.m6059b(f, new J62(c12787ql1.f55748a), new J62(c12787ql12.f55748a))).f6844a;
        int i3 = ((C14157z72) QX1.m6059b(f, new C14157z72(c12787ql1.f55749b), new C14157z72(c12787ql12.f55749b))).f61640a;
        long m6060c3 = QX1.m6060c(c12787ql1.f55750c, c12787ql12.f55750c, f);
        F82 f82 = c12787ql1.f55751d;
        if (f82 == null) {
            f82 = F82.f4046c;
        }
        F82 f822 = c12787ql12.f55751d;
        if (f822 == null) {
            f822 = F82.f4046c;
        }
        F82 f823 = new F82(QX1.m6060c(f82.f4047a, f822.f4047a, f), QX1.m6060c(f82.f4048b, f822.f4048b, f));
        C8737Bo1 c8737Bo12 = c12787ql1.f55752e;
        C8737Bo1 c8737Bo13 = c12787ql12.f55752e;
        if (c8737Bo12 == null && c8737Bo13 == null) {
            c8737Bo1 = null;
        } else {
            C8737Bo1 c8737Bo14 = C8737Bo1.f1300c;
            C8737Bo1 c8737Bo15 = c8737Bo12 == null ? c8737Bo14 : c8737Bo12;
            boolean z2 = c8737Bo15.f1301a;
            if (c8737Bo13 == null) {
                c8737Bo13 = c8737Bo14;
            }
            boolean z3 = c8737Bo13.f1301a;
            c8737Bo1 = z2 == z3 ? c8737Bo15 : new C8737Bo1(((C10382c00) QX1.m6059b(f, new C10382c00(c8737Bo15.f1302b), new C10382c00(c8737Bo13.f1302b))).f22207a, ((Boolean) QX1.m6059b(f, Boolean.valueOf(z2), Boolean.valueOf(z3))).booleanValue());
        }
        F92 f923 = new F92(px13, new C12787ql1(i2, i3, m6060c3, f823, c8737Bo1, (C12892rO0) QX1.m6059b(f, c12787ql1.f55753f, c12787ql12.f55753f), ((C12074mO0) QX1.m6059b(f, new C12074mO0(c12787ql1.f55754g), new C12074mO0(c12787ql12.f55754g))).f52452a, ((C9108Il0) QX1.m6059b(f, new C9108Il0(c12787ql1.f55755h), new C9108Il0(c12787ql12.f55755h))).f6578a, (C12205n92) QX1.m6059b(f, c12787ql1.f55756i, c12787ql12.f55756i)));
        if (this.f9931n) {
            f923 = F92.m2119a(f923, ((C8604zz) this.f9932o.getValue()).f62156a, 0L, null, null, 0L, null, 0L, null, null, 16777214);
        }
        S72.m6647b(((C8604zz) this.f9929l.getValue()).f62156a, f923, this.f9930m, interfaceC1537XB, 0);
        return Ti2.f14964a;
    }
}
