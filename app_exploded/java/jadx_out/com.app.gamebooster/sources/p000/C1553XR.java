package p000;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: XR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1553XR extends AbstractC0935O implements InterfaceC7602lM {

    /* renamed from: e */
    public final C9773Ut1 f17652e;

    /* renamed from: f */
    public final AbstractC1188Rn f17653f;

    /* renamed from: g */
    public final IX1 f17654g;

    /* renamed from: h */
    public final C7576kx f17655h;

    /* renamed from: i */
    public final N01 f17656i;

    /* renamed from: j */
    public final C0621JR f17657j;

    /* renamed from: k */
    public final EnumC7707mx f17658k;

    /* renamed from: l */
    public final BL0 f17659l;

    /* renamed from: m */
    public final AbstractC10302bZ0 f17660m;

    /* renamed from: n */
    public final C1419VR f17661n;

    /* renamed from: o */
    public final C13704wM1 f17662o;

    /* renamed from: p */
    public final C1320Ts f17663p;

    /* renamed from: q */
    public final InterfaceC7602lM f17664q;

    /* renamed from: r */
    public final C13387uR0 f17665r;

    /* renamed from: s */
    public final C13550vR0 f17666s;

    /* renamed from: t */
    public final C13387uR0 f17667t;

    /* renamed from: u */
    public final C9613Ru1 f17668u;

    /* renamed from: v */
    public final InterfaceC1368Ud f17669v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1553XR(BL0 bl0, C9773Ut1 c9773Ut1, InterfaceC12681q41 interfaceC12681q41, AbstractC1188Rn abstractC1188Rn, IX1 ix1) {
        super((C14038yR0) ((C0834MR) bl0.f987a).f9334a, AbstractC10369bv2.m10799u(interfaceC12681q41, c9773Ut1.f15804e).m32099f());
        EnumC7707mx enumC7707mx;
        AbstractC10302bZ0 abstractC10302bZ0;
        AbstractC10379bz0.m10865q(bl0, "outerContext");
        AbstractC10379bz0.m10865q(c9773Ut1, "classProto");
        AbstractC10379bz0.m10865q(interfaceC12681q41, "nameResolver");
        AbstractC10379bz0.m10865q(ix1, "sourceElement");
        this.f17652e = c9773Ut1;
        this.f17653f = abstractC1188Rn;
        this.f17654g = ix1;
        this.f17655h = AbstractC10369bv2.m10799u(interfaceC12681q41, c9773Ut1.f15804e);
        this.f17656i = C10381bz2.m10879D((EnumC12159mu1) T80.f14469e.mo5911d(c9773Ut1.f15803d));
        this.f17657j = AbstractC11621je0.m31693v((EnumC9559Qu1) T80.f14468d.mo5911d(c9773Ut1.f15803d));
        EnumC9719Tt1 enumC9719Tt1 = (EnumC9719Tt1) T80.f14470f.mo5911d(c9773Ut1.f15803d);
        switch (enumC9719Tt1 == null ? -1 : AbstractC9775Uu1.f15855b[enumC9719Tt1.ordinal()]) {
            case 1:
                enumC7707mx = EnumC7707mx.f52833a;
                break;
            case 2:
                enumC7707mx = EnumC7707mx.f52834b;
                break;
            case 3:
                enumC7707mx = EnumC7707mx.f52835c;
                break;
            case 4:
                enumC7707mx = EnumC7707mx.f52836d;
                break;
            case 5:
                enumC7707mx = EnumC7707mx.f52837e;
                break;
            case 6:
            case 7:
                enumC7707mx = EnumC7707mx.f52838f;
                break;
            default:
                enumC7707mx = EnumC7707mx.f52833a;
                break;
        }
        EnumC7707mx enumC7707mx2 = enumC7707mx;
        this.f17658k = enumC7707mx2;
        List list = c9773Ut1.f15806g;
        AbstractC10379bz0.m10864p(list, "getTypeParameterList(...)");
        C9127Iu1 c9127Iu1 = c9773Ut1.f15795F;
        AbstractC10379bz0.m10864p(c9127Iu1, "getTypeTable(...)");
        QU1 qu1 = new QU1(c9127Iu1);
        Bm2 bm2 = Bm2.f1291b;
        C9505Pu1 c9505Pu1 = c9773Ut1.f15797H;
        AbstractC10379bz0.m10864p(c9505Pu1, "getVersionRequirementTable(...)");
        BL0 m515a = bl0.m515a(this, list, interfaceC12681q41, qu1, AbstractC8978Ga2.m2717t(c9505Pu1), abstractC1188Rn);
        C0834MR c0834mr = (C0834MR) m515a.f987a;
        C14038yR0 c14038yR0 = (C14038yR0) c0834mr.f9334a;
        this.f17659l = m515a;
        boolean booleanValue = T80.f14477m.mo5911d(c9773Ut1.f15803d).booleanValue();
        EnumC7707mx enumC7707mx3 = EnumC7707mx.f52835c;
        int i = 0;
        if (enumC7707mx2 == enumC7707mx3) {
            abstractC10302bZ0 = new F02(c14038yR0, this, booleanValue || AbstractC10379bz0.m10859k(((InterfaceC13323u10) c0834mr.f9352s).mo7582r(), Boolean.TRUE));
        } else {
            abstractC10302bZ0 = ZY0.f19402b;
        }
        this.f17660m = abstractC10302bZ0;
        this.f17661n = new C1419VR(this);
        C13252td1 c13252td1 = C13704wM1.f59674d;
        ((L81) ((K81) c0834mr.f9350q)).getClass();
        C1391V c1391v = new C1391V(1, this, C1356UR.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0, 4);
        c13252td1.getClass();
        AbstractC10379bz0.m10865q(c14038yR0, "storageManager");
        this.f17662o = new C13704wM1(this, c14038yR0, c1391v);
        this.f17663p = enumC7707mx2 == enumC7707mx3 ? new C1320Ts(this) : null;
        InterfaceC7602lM interfaceC7602lM = (InterfaceC7602lM) bl0.f989c;
        this.f17664q = interfaceC7602lM;
        C1096QR c1096qr = new C1096QR(this, i);
        c14038yR0.getClass();
        this.f17665r = new C13387uR0(c14038yR0, c1096qr);
        this.f17666s = new C13550vR0(c14038yR0, new C1096QR(this, 1));
        new C13387uR0(c14038yR0, new C1096QR(this, 2));
        c14038yR0.m36092a(new C1096QR(this, 3));
        this.f17667t = new C13387uR0(c14038yR0, new C1096QR(this, 4));
        InterfaceC12681q41 interfaceC12681q412 = (InterfaceC12681q41) m515a.f988b;
        QU1 qu12 = (QU1) m515a.f990d;
        C1553XR c1553xr = interfaceC7602lM instanceof C1553XR ? (C1553XR) interfaceC7602lM : null;
        this.f17668u = new C9613Ru1(c9773Ut1, interfaceC12681q412, qu12, ix1, c1553xr != null ? c1553xr.f17668u : null);
        this.f17669v = !T80.f14467c.mo5911d(c9773Ut1.f15803d).booleanValue() ? W81.f16751c : new C13185t91(c14038yR0, new C1096QR(this, 5));
    }

    @Override // p000.AbstractC12343o11
    /* renamed from: G */
    public final InterfaceC10139aZ0 mo4948G(C14182zI0 c14182zI0) {
        C13704wM1 c13704wM1 = this.f17662o;
        AbstractC0557IR.m3549j(c13704wM1.f59676a);
        return (InterfaceC10139aZ0) R81.m6211I(c13704wM1.f59678c, C13704wM1.f59675e[0]);
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: N */
    public final Al2 mo4950N() {
        return (Al2) this.f17667t.invoke();
    }

    @Override // p000.QY0
    /* renamed from: P */
    public final boolean mo906P() {
        return false;
    }

    @Override // p000.AbstractC0935O, p000.InterfaceC6464dx
    /* renamed from: Q */
    public final List mo4952Q() {
        BL0 bl0 = this.f17659l;
        List m33369j = AbstractC12602pe0.m33369j(this.f17652e, (QU1) bl0.f990d);
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(m33369j, 10));
        Iterator it = m33369j.iterator();
        while (it.hasNext()) {
            arrayList.add(new C11251hK0(mo4961s0(), new C7522kF(this, ((C12936rg2) bl0.f994h).m33892g((C8803Cu1) it.next()), (C12352o41) null), W81.f16751c));
        }
        return arrayList;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: S */
    public final boolean mo4953S() {
        return T80.f14470f.mo5911d(this.f17652e.f15803d) == EnumC9719Tt1.COMPANION_OBJECT;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: V */
    public final boolean mo4954V() {
        return T80.f14476l.mo5911d(this.f17652e.f15803d).booleanValue();
    }

    @Override // p000.QY0
    /* renamed from: Z */
    public final boolean mo907Z() {
        return T80.f14474j.mo5911d(this.f17652e.f15803d).booleanValue();
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: a0 */
    public final InterfaceC10139aZ0 mo4956a0() {
        return this.f17660m;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: b */
    public final EnumC7707mx mo4957b() {
        return this.f17658k;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: d */
    public final Collection mo4958d() {
        return (Collection) this.f17666s.invoke();
    }

    @Override // p000.InterfaceC7602lM
    /* renamed from: f */
    public final InterfaceC7602lM mo521f() {
        return this.f17664q;
    }

    @Override // p000.InterfaceC8037rd
    public final InterfaceC1368Ud getAnnotations() {
        return this.f17669v;
    }

    @Override // p000.InterfaceC7733nM
    public final IX1 getSource() {
        return this.f17654g;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    public final C0621JR getVisibility() {
        return this.f17657j;
    }

    @Override // p000.InterfaceC6464dx, p000.InterfaceC0063Ax
    /* renamed from: i */
    public final List mo394i() {
        return ((C12936rg2) this.f17659l.f994h).m33889b();
    }

    @Override // p000.QY0
    public final boolean isExternal() {
        return T80.f14473i.mo5911d(this.f17652e.f15803d).booleanValue();
    }

    @Override // p000.InterfaceC6464dx
    public final boolean isInline() {
        if (!T80.f14475k.mo5911d(this.f17652e.f15803d).booleanValue()) {
            return false;
        }
        AbstractC1188Rn abstractC1188Rn = this.f17653f;
        int i = abstractC1188Rn.f13346b;
        if (i >= 1) {
            if (i > 1) {
                return false;
            }
            int i2 = abstractC1188Rn.f13347c;
            if (i2 >= 4 && (i2 > 4 || abstractC1188Rn.f13348d > 1)) {
                return false;
            }
        }
        return true;
    }

    @Override // p000.InterfaceC6464dx, p000.QY0
    /* renamed from: k */
    public final N01 mo916k() {
        return this.f17656i;
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: l */
    public final boolean mo4959l() {
        return T80.f14475k.mo5911d(this.f17652e.f15803d).booleanValue() && this.f17653f.m6476a(1, 4, 2);
    }

    /* renamed from: l0 */
    public final C1356UR m8211l0() {
        ((L81) ((K81) ((C0834MR) this.f17659l.f987a).f9350q)).getClass();
        C13704wM1 c13704wM1 = this.f17662o;
        AbstractC0557IR.m3549j(c13704wM1.f59676a);
        return (C1356UR) ((InterfaceC10139aZ0) R81.m6211I(c13704wM1.f59678c, C13704wM1.f59675e[0]));
    }

    @Override // p000.InterfaceC8602zx
    /* renamed from: o */
    public final InterfaceC11466ig2 mo2811o() {
        return this.f17661n;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x002d, code lost:
    
        if (r1 == false) goto L8;
     */
    /* renamed from: o0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p000.KU1 m8212o0(p000.C12352o41 r6) {
        /*
            r5 = this;
            UR r0 = r5.m8211l0()
            T81 r1 = p000.T81.f14497g
            java.util.Collection r6 = r0.mo1496b(r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r0 = 0
            r1 = 0
            r2 = r0
        L13:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r6.next()
            r4 = r3
            zt1 r4 = (p000.InterfaceC14276zt1) r4
            hK0 r4 = r4.mo899I()
            if (r4 != 0) goto L13
            if (r1 == 0) goto L2a
        L28:
            r2 = r0
            goto L30
        L2a:
            r1 = 1
            r2 = r3
            goto L13
        L2d:
            if (r1 != 0) goto L30
            goto L28
        L30:
            zt1 r2 = (p000.InterfaceC14276zt1) r2
            if (r2 == 0) goto L38
            tI0 r0 = r2.getType()
        L38:
            KU1 r0 = (p000.KU1) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1553XR.m8212o0(o41):KU1");
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: p0 */
    public final boolean mo4960p0() {
        return T80.f14472h.mo5911d(this.f17652e.f15803d).booleanValue();
    }

    @Override // p000.InterfaceC0063Ax
    /* renamed from: r */
    public final boolean mo395r() {
        return T80.f14471g.mo5911d(this.f17652e.f15803d).booleanValue();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("deserialized ");
        sb.append(mo907Z() ? "expect " : "");
        sb.append("class ");
        sb.append(getName());
        return sb.toString();
    }

    @Override // p000.InterfaceC6464dx
    /* renamed from: v */
    public final C1652Yw mo4962v() {
        return (C1652Yw) this.f17665r.invoke();
    }
}
