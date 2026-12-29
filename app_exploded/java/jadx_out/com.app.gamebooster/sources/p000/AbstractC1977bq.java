package p000;

/* renamed from: bq */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC1977bq {

    /* renamed from: a */
    public static final O31 f22043a = m10734c(true);

    /* renamed from: b */
    public static final O31 f22044b = m10734c(false);

    /* renamed from: c */
    public static final C6741i9 f22045c = C6741i9.f46937e;

    /* renamed from: a */
    public static final void m10732a(InterfaceC11202h11 interfaceC11202h11, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-211209833);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(interfaceC11202h11) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            int hashCode = Long.hashCode(c6548fC.f44763T);
            InterfaceC11202h11 m34941E = AbstractC13426uh0.m34941E(c6548fC, interfaceC11202h11);
            InterfaceC13119sn1 m29361l = c6548fC.m29361l();
            InterfaceC1340UB.f15274S8.getClass();
            C1081QC c1081qc = C1276TB.f14533b;
            c6548fC.m29344c0();
            if (c6548fC.f44762S) {
                c6548fC.m29359k(c1081qc);
            } else {
                c6548fC.m29364m0();
            }
            C90.m1074Z(c6548fC, f22045c, C1276TB.f14537f);
            C90.m1074Z(c6548fC, m29361l, C1276TB.f14536e);
            C90.m1070V(c6548fC, C1276TB.f14539h);
            C90.m1074Z(c6548fC, m34941E, C1276TB.f14535d);
            C90.m1064P(c6548fC, Integer.valueOf(hashCode), C1276TB.f14538g);
            c6548fC.m29367p(true);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C1598Y8(interfaceC11202h11, i);
        }
    }

    /* renamed from: b */
    public static final void m10733b(AbstractC10674do1 abstractC10674do1, AbstractC10837eo1 abstractC10837eo1, InterfaceC11440iX0 interfaceC11440iX0, EnumC10270bJ0 enumC10270bJ0, int i, int i2, InterfaceC7869p7 interfaceC7869p7) {
        InterfaceC7869p7 interfaceC7869p72;
        Object mo3081t = interfaceC11440iX0.mo3081t();
        C1644Yp c1644Yp = mo3081t instanceof C1644Yp ? (C1644Yp) mo3081t : null;
        AbstractC10674do1.m28912o(abstractC10674do1, abstractC10837eo1, ((c1644Yp == null || (interfaceC7869p72 = c1644Yp.f18845a) == null) ? interfaceC7869p7 : interfaceC7869p72).mo312a((abstractC10837eo1.f44409a << 32) | (abstractC10837eo1.f44410b & 4294967295L), (i << 32) | (i2 & 4294967295L), enumC10270bJ0));
    }

    /* renamed from: c */
    public static final O31 m10734c(boolean z) {
        O31 o31 = new O31(9);
        C0250Dn c0250Dn = C14046yV0.f61191b;
        o31.m5141m(c0250Dn, new C6522eq(z, c0250Dn));
        C0250Dn c0250Dn2 = C14046yV0.f61192c;
        o31.m5141m(c0250Dn2, new C6522eq(z, c0250Dn2));
        C0250Dn c0250Dn3 = C14046yV0.f61193d;
        o31.m5141m(c0250Dn3, new C6522eq(z, c0250Dn3));
        C0250Dn c0250Dn4 = C14046yV0.f61194e;
        o31.m5141m(c0250Dn4, new C6522eq(z, c0250Dn4));
        C0250Dn c0250Dn5 = C14046yV0.f61195f;
        o31.m5141m(c0250Dn5, new C6522eq(z, c0250Dn5));
        C0250Dn c0250Dn6 = C14046yV0.f61196g;
        o31.m5141m(c0250Dn6, new C6522eq(z, c0250Dn6));
        C0250Dn c0250Dn7 = C14046yV0.f61197h;
        o31.m5141m(c0250Dn7, new C6522eq(z, c0250Dn7));
        C0250Dn c0250Dn8 = C14046yV0.f61198i;
        o31.m5141m(c0250Dn8, new C6522eq(z, c0250Dn8));
        C0250Dn c0250Dn9 = C14046yV0.f61199j;
        o31.m5141m(c0250Dn9, new C6522eq(z, c0250Dn9));
        return o31;
    }

    /* renamed from: d */
    public static final InterfaceC12255nX0 m10735d(boolean z, InterfaceC7869p7 interfaceC7869p7) {
        InterfaceC12255nX0 interfaceC12255nX0 = (InterfaceC12255nX0) (z ? f22043a : f22044b).m5135g(interfaceC7869p7);
        return interfaceC12255nX0 == null ? new C6522eq(z, interfaceC7869p7) : interfaceC12255nX0;
    }
}
