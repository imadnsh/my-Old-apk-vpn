package p000;

import kotlin.jvm.functions.Function2;

/* renamed from: Dh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8831Dh1 extends EI0 implements InterfaceC9040He0 {

    /* renamed from: i */
    public final /* synthetic */ B82 f2845i;

    /* renamed from: j */
    public final /* synthetic */ boolean f2846j;

    /* renamed from: k */
    public final /* synthetic */ boolean f2847k;

    /* renamed from: l */
    public final /* synthetic */ Pp2 f2848l;

    /* renamed from: m */
    public final /* synthetic */ InterfaceC13004s31 f2849m;

    /* renamed from: n */
    public final /* synthetic */ boolean f2850n;

    /* renamed from: o */
    public final /* synthetic */ Function2 f2851o;

    /* renamed from: p */
    public final /* synthetic */ Function2 f2852p;

    /* renamed from: q */
    public final /* synthetic */ Function2 f2853q;

    /* renamed from: r */
    public final /* synthetic */ F72 f2854r;

    /* renamed from: s */
    public final /* synthetic */ AS1 f2855s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8831Dh1(B82 b82, boolean z, boolean z2, Pp2 pp2, InterfaceC13004s31 interfaceC13004s31, boolean z3, Function2 function2, Function2 function22, Function2 function23, F72 f72, AS1 as1) {
        super(3);
        this.f2845i = b82;
        this.f2846j = z;
        this.f2847k = z2;
        this.f2848l = pp2;
        this.f2849m = interfaceC13004s31;
        this.f2850n = z3;
        this.f2851o = function2;
        this.f2852p = function22;
        this.f2853q = function23;
        this.f2854r = f72;
        this.f2855s = as1;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Function2 function2 = (Function2) obj;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= ((C6548fC) interfaceC1537XB).m29353h(function2) ? 4 : 2;
        }
        if ((intValue & 19) == 18) {
            C6548fC c6548fC = (C6548fC) interfaceC1537XB;
            if (c6548fC.m29314A()) {
                c6548fC.m29330R();
                return Ti2.f14964a;
            }
        }
        int i = intValue;
        C8723Bh1 c8723Bh1 = C8723Bh1.f1211a;
        String str = this.f2845i.f882a.f59823b;
        AS1 as1 = this.f2855s;
        boolean z = this.f2846j;
        boolean z2 = this.f2850n;
        InterfaceC13004s31 interfaceC13004s31 = this.f2849m;
        F72 f72 = this.f2854r;
        c8723Bh1.m716b(str, function2, z, this.f2847k, this.f2848l, interfaceC13004s31, z2, this.f2851o, this.f2852p, this.f2853q, f72, null, FB1.m2174x0(255570733, new C8777Ch1(z, z2, interfaceC13004s31, f72, as1), interfaceC1537XB), interfaceC1537XB, (i << 3) & 112);
        return Ti2.f14964a;
    }
}
