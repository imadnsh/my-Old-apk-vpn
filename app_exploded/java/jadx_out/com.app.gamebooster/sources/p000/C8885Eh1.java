package p000;

import androidx.compose.foundation.layout.AbstractC1783b;
import com.unity3d.services.UnityAdsConstants;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: Eh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C8885Eh1 extends EI0 implements Function2 {

    /* renamed from: A */
    public final /* synthetic */ AS1 f3564A;

    /* renamed from: i */
    public final /* synthetic */ InterfaceC11202h11 f3565i;

    /* renamed from: j */
    public final /* synthetic */ Function2 f3566j;

    /* renamed from: k */
    public final /* synthetic */ InterfaceC2015cR f3567k;

    /* renamed from: l */
    public final /* synthetic */ boolean f3568l;

    /* renamed from: m */
    public final /* synthetic */ F72 f3569m;

    /* renamed from: n */
    public final /* synthetic */ B82 f3570n;

    /* renamed from: o */
    public final /* synthetic */ Function1 f3571o;

    /* renamed from: p */
    public final /* synthetic */ boolean f3572p;

    /* renamed from: q */
    public final /* synthetic */ F92 f3573q;

    /* renamed from: r */
    public final /* synthetic */ DG0 f3574r;

    /* renamed from: s */
    public final /* synthetic */ C10591dG0 f3575s;

    /* renamed from: t */
    public final /* synthetic */ boolean f3576t;

    /* renamed from: u */
    public final /* synthetic */ int f3577u;

    /* renamed from: v */
    public final /* synthetic */ int f3578v;

    /* renamed from: w */
    public final /* synthetic */ Pp2 f3579w;

    /* renamed from: x */
    public final /* synthetic */ InterfaceC13004s31 f3580x;

    /* renamed from: y */
    public final /* synthetic */ Function2 f3581y;

    /* renamed from: z */
    public final /* synthetic */ Function2 f3582z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8885Eh1(InterfaceC11202h11 interfaceC11202h11, Function2 function2, InterfaceC2015cR interfaceC2015cR, boolean z, F72 f72, B82 b82, Function1 function1, boolean z2, F92 f92, DG0 dg0, C10591dG0 c10591dG0, boolean z3, int i, int i2, Pp2 pp2, InterfaceC13004s31 interfaceC13004s31, Function2 function22, Function2 function23, AS1 as1) {
        super(2);
        this.f3565i = interfaceC11202h11;
        this.f3566j = function2;
        this.f3567k = interfaceC2015cR;
        this.f3568l = z;
        this.f3569m = f72;
        this.f3570n = b82;
        this.f3571o = function1;
        this.f3572p = z2;
        this.f3573q = f92;
        this.f3574r = dg0;
        this.f3575s = c10591dG0;
        this.f3576t = z3;
        this.f3577u = i;
        this.f3578v = i2;
        this.f3579w = pp2;
        this.f3580x = interfaceC13004s31;
        this.f3581y = function22;
        this.f3582z = function23;
        this.f3564A = as1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj;
        if ((((Number) obj2).intValue() & 3) == 2) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        Function2 function2 = this.f3566j;
        InterfaceC11202h11 interfaceC11202h11 = C10713e11.f43760a;
        if (function2 != null) {
            interfaceC11202h11 = H02.m2913L(NP1.m4973c(interfaceC11202h11, true, C7952qL.f55461L), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, this.f3567k.mo1661n(AbstractC9101Ih1.f6537b), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 13);
        }
        InterfaceC11202h11 then = this.f3565i.then(interfaceC11202h11);
        String m4019N = AbstractC0677K8.m4019N(interfaceC1537XB, 2131951801);
        float f = S72.f13672b;
        if (this.f3568l) {
            then = NP1.m4973c(then, false, new C1731a7(m4019N, 8));
        }
        InterfaceC11202h11 m9422a = AbstractC1783b.m9422a(then, C8723Bh1.f1213c, C8723Bh1.f1212b);
        F72 f72 = this.f3569m;
        boolean z = this.f3568l;
        AX1 ax1 = new AX1(z ? f72.f4024j : f72.f4023i);
        Function2 function22 = this.f3582z;
        AS1 as1 = this.f3564A;
        B82 b82 = this.f3570n;
        boolean z2 = this.f3572p;
        boolean z3 = this.f3576t;
        Pp2 pp2 = this.f3579w;
        InterfaceC13004s31 interfaceC13004s31 = this.f3580x;
        AbstractC6519en.m29198a(b82, this.f3571o, m9422a, z2, this.f3573q, this.f3574r, this.f3575s, z3, this.f3577u, this.f3578v, pp2, null, interfaceC13004s31, ax1, FB1.m2174x0(-757328870, new C8831Dh1(b82, z2, z3, pp2, interfaceC13004s31, z, this.f3566j, this.f3581y, function22, f72, as1), interfaceC1537XB), interfaceC1537XB, 0, 4096);
        return Ti2.f14964a;
    }
}
