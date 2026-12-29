package p000;

import kotlin.jvm.functions.Function1;

/* renamed from: fe2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC10971fe2 {

    /* renamed from: a */
    public static final Object f45095a = AbstractC13019s81.m34079V(OM0.f10863c, new C11227h92(3));

    /* renamed from: a */
    public static final void m29497a(C10645de2 c10645de2, Zd2 zd2, Object obj, Object obj2, InterfaceC10896f80 interfaceC10896f80, InterfaceC1537XB interfaceC1537XB, int i) {
        int i2;
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(867041821);
        if ((i & 6) == 0) {
            i2 = (c6548fC.m29349f(c10645de2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= c6548fC.m29349f(zd2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? c6548fC.m29349f(obj) : c6548fC.m29353h(obj) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? c6548fC.m29349f(obj2) : c6548fC.m29353h(obj2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? c6548fC.m29349f(interfaceC10896f80) : c6548fC.m29353h(interfaceC10896f80) ? 16384 : 8192;
        }
        if (!c6548fC.m29327O(i2 & 1, (i2 & 9363) != 9362)) {
            c6548fC.m29330R();
        } else if (c10645de2.m28851g()) {
            zd2.m9022f(obj, obj2, interfaceC10896f80);
        } else {
            zd2.m9023g(obj2, interfaceC10896f80);
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C8085sB(c10645de2, zd2, obj, obj2, interfaceC10896f80, i);
        }
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [EI0, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r5v7, types: [EI0, kotlin.jvm.functions.Function1] */
    /* renamed from: b */
    public static final Vd2 m29498b(C10645de2 c10645de2, C12278nf2 c12278nf2, String str, InterfaceC1537XB interfaceC1537XB, int i, int i2) {
        Ud2 ud2;
        if ((i2 & 2) != 0) {
            str = "DeferredAnimation";
        }
        boolean m29349f = ((C6548fC) interfaceC1537XB).m29349f(c10645de2);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29349f || m29325L == z81) {
            m29325L = new Vd2(c10645de2, c12278nf2, str);
            c6548fC.m29358j0(m29325L);
        }
        Vd2 vd2 = (Vd2) m29325L;
        boolean m29349f2 = c6548fC.m29349f(c10645de2) | c6548fC.m29353h(vd2);
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f2 || m29325L2 == z81) {
            m29325L2 = new UN1(9, c10645de2, vd2);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2877e(vd2, (Function1) m29325L2, c6548fC);
        if (c10645de2.m28851g() && (ud2 = (Ud2) vd2.f16385b.getValue()) != null) {
            C10645de2 c10645de22 = vd2.f16386c;
            ud2.f15607a.m9022f(ud2.f15609c.invoke(c10645de22.m28850f().mo8232c()), ud2.f15609c.invoke(c10645de22.m28850f().mo8230a()), (InterfaceC10896f80) ud2.f15608b.invoke(c10645de22.m28850f()));
        }
        return vd2;
    }

    /* renamed from: c */
    public static final Zd2 m29499c(C10645de2 c10645de2, Object obj, Object obj2, InterfaceC10896f80 interfaceC10896f80, InterfaceC12115mf2 interfaceC12115mf2, InterfaceC1537XB interfaceC1537XB, int i) {
        boolean m29349f = ((C6548fC) interfaceC1537XB).m29349f(c10645de2);
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29349f || m29325L == z81) {
            OW1 m29041J = AbstractC6490eM.m29041J();
            Function1 mo5217e = m29041J != null ? m29041J.mo5217e() : null;
            OW1 m29059c0 = AbstractC6490eM.m29059c0(m29041J);
            try {
                AbstractC7902pd abstractC7902pd = (AbstractC7902pd) ((C12278nf2) interfaceC12115mf2).f53374a.invoke(obj2);
                abstractC7902pd.mo32241d();
                Zd2 zd2 = new Zd2(c10645de2, obj, abstractC7902pd, interfaceC12115mf2);
                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                c6548fC.m29358j0(zd2);
                m29325L = zd2;
            } catch (Throwable th) {
                AbstractC6490eM.m29075m0(m29041J, m29059c0, mo5217e);
                throw th;
            }
        }
        Zd2 zd22 = (Zd2) m29325L;
        m29497a(c10645de2, zd22, obj, obj2, interfaceC10896f80, c6548fC, 0);
        boolean m29349f2 = c6548fC.m29349f(c10645de2) | c6548fC.m29349f(zd22);
        Object m29325L2 = c6548fC.m29325L();
        if (m29349f2 || m29325L2 == z81) {
            m29325L2 = new UN1(10, c10645de2, zd22);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2877e(zd22, (Function1) m29325L2, c6548fC);
        return zd22;
    }

    /* renamed from: d */
    public static final C10645de2 m29500d(Object obj, String str, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        Object m29325L = c6548fC.m29325L();
        Z81 z81 = C1472WB.f16785a;
        if (m29325L == z81) {
            m29325L = new C10645de2(new C9568Qz0(obj), null, str);
            c6548fC.m29358j0(m29325L);
        }
        C10645de2 c10645de2 = (C10645de2) m29325L;
        c10645de2.m28845a(obj, c6548fC, (i & 8) | 48 | (i & 14));
        Object m29325L2 = c6548fC.m29325L();
        if (m29325L2 == z81) {
            m29325L2 = new C11441iX1(c10645de2, 8);
            c6548fC.m29358j0(m29325L2);
        }
        AbstractC9028Gz0.m2877e(c10645de2, (Function1) m29325L2, c6548fC);
        return c10645de2;
    }
}
