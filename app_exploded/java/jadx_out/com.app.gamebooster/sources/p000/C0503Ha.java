package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: Ha */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final /* synthetic */ class C0503Ha implements InterfaceC9040He0 {

    /* renamed from: a */
    public final /* synthetic */ int f5854a = 0;

    /* renamed from: b */
    public final /* synthetic */ boolean f5855b;

    /* renamed from: c */
    public final /* synthetic */ InterfaceC13254te0 f5856c;

    public /* synthetic */ C0503Ha(InterfaceC13254te0 interfaceC13254te0, boolean z) {
        this.f5856c = interfaceC13254te0;
        this.f5855b = z;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC13004s31 interfaceC13004s31;
        int i = this.f5854a;
        InterfaceC11202h11 interfaceC11202h11 = (InterfaceC11202h11) obj;
        InterfaceC1537XB interfaceC1537XB = (InterfaceC1537XB) obj2;
        ((Integer) obj3).getClass();
        switch (i) {
            case 0:
                C6548fC c6548fC = (C6548fC) interfaceC1537XB;
                c6548fC.m29337Y(-196777734);
                final long j = ((C14163z92) c6548fC.m29357j(A92.f88a)).f61698a;
                boolean m29347e = c6548fC.m29347e(j);
                final InterfaceC13254te0 interfaceC13254te0 = this.f5856c;
                boolean m29349f = m29347e | c6548fC.m29349f(interfaceC13254te0);
                final boolean z = this.f5855b;
                boolean m29351g = m29349f | c6548fC.m29351g(z);
                Object m29325L = c6548fC.m29325L();
                if (m29351g || m29325L == C1472WB.f16785a) {
                    m29325L = new Function1() { // from class: Ia
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            C0659Js c0659Js = (C0659Js) obj4;
                            final InterfaceC9928Xq0 m1295I = Cg2.m1295I(c0659Js, Float.intBitsToFloat((int) (c0659Js.f7475a.mo3686b() >> 32)) / 2.0f);
                            final C1054Po c1054Po = new C1054Po(j, 5);
                            final InterfaceC13254te0 interfaceC13254te02 = interfaceC13254te0;
                            final boolean z2 = z;
                            return c0659Js.m3918a(new Function1() { // from class: Ja
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) {
                                    C13697wJ0 c13697wJ0 = (C13697wJ0) ((InterfaceC0683KE) obj5);
                                    c13697wJ0.m35344a();
                                    C8333vu c8333vu = c13697wJ0.f59631a;
                                    if (((Boolean) InterfaceC13254te0.this.invoke()).booleanValue()) {
                                        boolean z3 = z2;
                                        InterfaceC9928Xq0 interfaceC9928Xq0 = m1295I;
                                        C1054Po c1054Po2 = c1054Po;
                                        if (z3) {
                                            long mo3595k0 = c8333vu.mo3595k0();
                                            C0495HS c0495hs = c8333vu.f59386b;
                                            long m3158G = c0495hs.m3158G();
                                            c0495hs.m3155B().mo28761n();
                                            try {
                                                ((Q71) c0495hs.f5793a).m5909y(-1.0f, 1.0f, mo3595k0);
                                                c8333vu.m35241f(interfaceC9928Xq0, c1054Po2);
                                            } finally {
                                                c0495hs.m3155B().mo28755h();
                                                c0495hs.m3172V(m3158G);
                                            }
                                        } else {
                                            c8333vu.m35241f(interfaceC9928Xq0, c1054Po2);
                                        }
                                    }
                                    return Ti2.f14964a;
                                }
                            });
                        }
                    };
                    c6548fC.m29358j0(m29325L);
                }
                InterfaceC11202h11 m34975s = AbstractC13426uh0.m34975s(interfaceC11202h11, (Function1) m29325L);
                c6548fC.m29367p(false);
                return m34975s;
            default:
                C6548fC c6548fC2 = (C6548fC) interfaceC1537XB;
                c6548fC2.m29337Y(-756081143);
                InterfaceC9072Hu0 interfaceC9072Hu0 = (InterfaceC9072Hu0) c6548fC2.m29357j(AbstractC9180Ju0.f7500a);
                if (interfaceC9072Hu0 instanceof InterfaceC9396Nu0) {
                    c6548fC2.m29337Y(-1604682242);
                    c6548fC2.m29367p(false);
                    interfaceC13004s31 = null;
                } else {
                    c6548fC2.m29337Y(-1604549624);
                    Object m29325L2 = c6548fC2.m29325L();
                    if (m29325L2 == C1472WB.f16785a) {
                        m29325L2 = AbstractC8323vk.m35193d(c6548fC2);
                    }
                    interfaceC13004s31 = (InterfaceC13004s31) m29325L2;
                    c6548fC2.m29367p(false);
                }
                InterfaceC11202h11 m34112o = AbstractC13019s81.m34112o(C10713e11.f43760a, interfaceC13004s31, interfaceC9072Hu0, this.f5855b, null, this.f5856c);
                c6548fC2.m29367p(false);
                return m34112o;
        }
    }

    public /* synthetic */ C0503Ha(boolean z, InterfaceC13254te0 interfaceC13254te0) {
        this.f5855b = z;
        this.f5856c = interfaceC13254te0;
    }
}
