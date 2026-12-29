package p000;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class VY0 {

    /* renamed from: a */
    public final BL0 f16319a;

    /* renamed from: b */
    public final C9076Hw0 f16320b;

    public VY0(BL0 bl0) {
        this.f16319a = bl0;
        C0834MR c0834mr = (C0834MR) bl0.f987a;
        this.f16320b = new C9076Hw0((InterfaceC12998s11) c0834mr.f9335b, (C1320Ts) c0834mr.f9345l);
    }

    /* renamed from: a */
    public final AbstractC0392G m7665a(InterfaceC7602lM interfaceC7602lM) {
        if (interfaceC7602lM instanceof InterfaceC9753Uj1) {
            C9576Rc0 c9576Rc0 = ((AbstractC9807Vj1) ((InterfaceC9753Uj1) interfaceC7602lM)).f16453f;
            BL0 bl0 = this.f16319a;
            return new C9667Su1(c9576Rc0, (InterfaceC12681q41) bl0.f988b, (QU1) bl0.f990d, (InterfaceC1685ZR) bl0.f993g);
        }
        if (interfaceC7602lM instanceof C1553XR) {
            return ((C1553XR) interfaceC7602lM).f17668u;
        }
        return null;
    }

    /* renamed from: b */
    public final InterfaceC1368Ud m7666b(AbstractC9420Of0 abstractC9420Of0, int i, int i2) {
        return !T80.f14467c.mo5911d(i).booleanValue() ? W81.f16751c : new C13185t91((C14038yR0) ((C0834MR) this.f16319a.f987a).f9334a, new SY0(this, abstractC9420Of0, i2, 0));
    }

    /* renamed from: c */
    public final InterfaceC1368Ud m7667c(C13140su1 c13140su1, boolean z) {
        return !T80.f14467c.mo5911d(c13140su1.f57337d).booleanValue() ? W81.f16751c : new C13185t91((C14038yR0) ((C0834MR) this.f16319a.f987a).f9334a, new TY0(this, z, c13140su1));
    }

    /* renamed from: d */
    public final C1029PR m7668d(C9935Xt1 c9935Xt1, boolean z) {
        BL0 m515a;
        BL0 bl0 = this.f16319a;
        InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) bl0.f989c;
        AbstractC10379bz0.m10863o(interfaceC7602lM, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC6464dx interfaceC6464dx = (InterfaceC6464dx) interfaceC7602lM;
        C1029PR c1029pr = new C1029PR(interfaceC6464dx, null, m7666b(c9935Xt1, c9935Xt1.f18066d, 1), z, 1, c9935Xt1, (InterfaceC12681q41) bl0.f988b, (QU1) bl0.f990d, (Bm2) bl0.f991e, (InterfaceC1685ZR) bl0.f993g, null);
        m515a = bl0.m515a(c1029pr, C12994s00.f56619a, (InterfaceC12681q41) bl0.f988b, (QU1) bl0.f990d, (Bm2) bl0.f991e, (AbstractC1188Rn) bl0.f992f);
        VY0 vy0 = (VY0) m515a.f995i;
        List list = c9935Xt1.f18067e;
        AbstractC10379bz0.m10864p(list, "getValueParameterList(...)");
        c1029pr.m8772V0(vy0.m7671g(list, c9935Xt1, 1), AbstractC11621je0.m31693v((EnumC9559Qu1) T80.f14468d.mo5911d(c9935Xt1.f18066d)));
        c1029pr.m8665R0(interfaceC6464dx.mo2810h());
        c1029pr.f18729s = interfaceC6464dx.mo907Z();
        c1029pr.f18733w = !T80.f14479o.mo5911d(c9935Xt1.f18066d).booleanValue();
        return c1029pr;
    }

    /* renamed from: e */
    public final C7535kS m7669e(C11833ku1 c11833ku1) {
        int i;
        BL0 m515a;
        AbstractC13206tI0 m33892g;
        C1305Td c1305Td = W81.f16751c;
        BL0 bl0 = this.f16319a;
        InterfaceC12681q41 interfaceC12681q41 = (InterfaceC12681q41) bl0.f988b;
        QU1 qu1 = (QU1) bl0.f990d;
        AbstractC10379bz0.m10865q(c11833ku1, "proto");
        int i2 = 1;
        if ((c11833ku1.f51208c & 1) == 1) {
            i = c11833ku1.f51209d;
        } else {
            int i3 = c11833ku1.f51210e;
            i = ((i3 >> 8) << 6) + (i3 & 63);
        }
        InterfaceC1368Ud m7666b = m7666b(c11833ku1, i, 1);
        int i4 = c11833ku1.f51208c;
        InterfaceC1368Ud c0898nr = ((i4 & 32) == 32 || (i4 & 64) == 64) ? new C0898NR((C14038yR0) ((C0834MR) bl0.f987a).f9334a, new SY0(this, c11833ku1, i2, 1)) : c1305Td;
        int i5 = i;
        C7535kS c7535kS = new C7535kS((InterfaceC7602lM) bl0.f989c, null, m7666b, AbstractC10369bv2.m10801w(interfaceC12681q41, c11833ku1.f51211f), AbstractC11621je0.m31646G((EnumC11996lu1) T80.f14480p.mo5911d(i)), c11833ku1, (InterfaceC12681q41) bl0.f988b, qu1, AbstractC0557IR.m3546g((InterfaceC7602lM) bl0.f989c).m6438a(AbstractC10369bv2.m10801w(interfaceC12681q41, c11833ku1.f51211f)).equals(N32.f9858a) ? Bm2.f1291b : (Bm2) bl0.f991e, (InterfaceC1685ZR) bl0.f993g, null);
        List list = c11833ku1.f51214i;
        AbstractC10379bz0.m10864p(list, "getTypeParameterList(...)");
        m515a = bl0.m515a(c7535kS, list, (InterfaceC12681q41) bl0.f988b, (QU1) bl0.f990d, (Bm2) bl0.f991e, (AbstractC1188Rn) bl0.f992f);
        C12936rg2 c12936rg2 = (C12936rg2) m515a.f994h;
        C8803Cu1 m33337L = AbstractC12602pe0.m33337L(c11833ku1, qu1);
        C11251hK0 m33608A = (m33337L == null || (m33892g = c12936rg2.m33892g(m33337L)) == null) ? null : AbstractC12776qh2.m33608A(c7535kS, m33892g, c0898nr);
        InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) bl0.f989c;
        InterfaceC6464dx interfaceC6464dx = interfaceC7602lM instanceof InterfaceC6464dx ? (InterfaceC6464dx) interfaceC7602lM : null;
        C11251hK0 mo4961s0 = interfaceC6464dx != null ? interfaceC6464dx.mo4961s0() : null;
        List m33371k = AbstractC12602pe0.m33371k(c11833ku1, qu1);
        ArrayList arrayList = new ArrayList();
        int i6 = 0;
        for (Object obj : m33371k) {
            int i7 = i6 + 1;
            if (i6 < 0) {
                Uv2.m7523p0();
                throw null;
            }
            C11251hK0 m33662u = AbstractC12776qh2.m33662u(c7535kS, c12936rg2.m33892g((C8803Cu1) obj), null, c1305Td, i6);
            if (m33662u != null) {
                arrayList.add(m33662u);
            }
            i6 = i7;
        }
        List m33889b = c12936rg2.m33889b();
        VY0 vy0 = (VY0) m515a.f995i;
        List list2 = c11833ku1.f51221p;
        AbstractC10379bz0.m10864p(list2, "getValueParameterList(...)");
        c7535kS.mo190V0(m33608A, mo4961s0, arrayList, m33889b, vy0.m7671g(list2, c11833ku1, 1), c12936rg2.m33892g(AbstractC12602pe0.m33344S(c11833ku1, qu1)), C10381bz2.m10879D((EnumC12159mu1) T80.f14469e.mo5911d(i5)), AbstractC11621je0.m31693v((EnumC9559Qu1) T80.f14468d.mo5911d(i5)), C13157t00.f57499a);
        c7535kS.f18724n = T80.f14481q.mo5911d(i5).booleanValue();
        c7535kS.f18725o = T80.f14482r.mo5911d(i5).booleanValue();
        c7535kS.f18726p = T80.f14485u.mo5911d(i5).booleanValue();
        c7535kS.f18727q = T80.f14483s.mo5911d(i5).booleanValue();
        c7535kS.f18728r = T80.f14484t.mo5911d(i5).booleanValue();
        c7535kS.f18732v = T80.f14486v.mo5911d(i5).booleanValue();
        c7535kS.f18729s = T80.f14487w.mo5911d(i5).booleanValue();
        c7535kS.f18733w = !T80.f14488x.mo5911d(i5).booleanValue();
        ((C14046yV0) ((C0834MR) bl0.f987a).f9346m).getClass();
        return c7535kS;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0174  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.C7471jS m7670f(p000.C13140su1 r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.VY0.m7670f(su1, boolean):jS");
    }

    /* renamed from: g */
    public final List m7671g(List list, AbstractC9420Of0 abstractC9420Of0, int i) {
        int i2;
        InterfaceC1368Ud interfaceC1368Ud;
        VY0 vy0 = this;
        BL0 bl0 = vy0.f16319a;
        QU1 qu1 = (QU1) bl0.f990d;
        C12936rg2 c12936rg2 = (C12936rg2) bl0.f994h;
        InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) bl0.f989c;
        AbstractC10379bz0.m10863o(interfaceC7602lM, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC7564kt interfaceC7564kt = (InterfaceC7564kt) interfaceC7602lM;
        InterfaceC7602lM mo521f = interfaceC7564kt.mo521f();
        AbstractC10379bz0.m10864p(mo521f, "getContainingDeclaration(...)");
        AbstractC0392G m7665a = vy0.m7665a(mo521f);
        List list2 = list;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list2, 10));
        int i3 = 0;
        for (Object obj : list2) {
            int i4 = i3 + 1;
            AbstractC13206tI0 abstractC13206tI0 = null;
            if (i3 < 0) {
                Uv2.m7523p0();
                throw null;
            }
            C9235Ku1 c9235Ku1 = (C9235Ku1) obj;
            int i5 = (c9235Ku1.f8264c & 1) == 1 ? c9235Ku1.f8265d : 0;
            if (m7665a == null || !T80.f14467c.mo5911d(i5).booleanValue()) {
                i2 = i3;
                interfaceC1368Ud = W81.f16751c;
            } else {
                i2 = i3;
                interfaceC1368Ud = new C13185t91((C14038yR0) ((C0834MR) bl0.f987a).f9334a, new UY0(vy0, m7665a, abstractC9420Of0, i, i2, c9235Ku1));
            }
            C12352o41 m10801w = AbstractC10369bv2.m10801w((InterfaceC12681q41) bl0.f988b, c9235Ku1.f8266e);
            AbstractC13206tI0 m33892g = c12936rg2.m33892g(AbstractC12602pe0.m33350Z(c9235Ku1, qu1));
            boolean booleanValue = T80.f14456H.mo5911d(i5).booleanValue();
            boolean booleanValue2 = T80.f14457I.mo5911d(i5).booleanValue();
            boolean booleanValue3 = T80.f14458J.mo5911d(i5).booleanValue();
            C8803Cu1 m33370j0 = AbstractC12602pe0.m33370j0(c9235Ku1, qu1);
            if (m33370j0 != null) {
                abstractC13206tI0 = c12936rg2.m33892g(m33370j0);
            }
            ArrayList arrayList2 = arrayList;
            arrayList2.add(new Ml2(interfaceC7564kt, null, i2, interfaceC1368Ud, m10801w, m33892g, booleanValue, booleanValue2, booleanValue3, abstractC13206tI0, IX1.f6443j9));
            arrayList = arrayList2;
            i3 = i4;
            vy0 = this;
        }
        return AbstractC8207tz.m34825u1(arrayList);
    }
}
