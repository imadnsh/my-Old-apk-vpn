package p000;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;

/* renamed from: my1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12171my1 extends Og2 {

    /* renamed from: c */
    public static final OA0 f52845c;

    /* renamed from: d */
    public static final OA0 f52846d;

    /* renamed from: b */
    public final HU1 f52847b = new HU1(new C9695Th1());

    static {
        Sg2 sg2 = Sg2.f14064b;
        f52845c = OA0.m5181a(AbstractC12937rh0.m33906O(sg2, false, null, 5), PA0.f11384c, false, null, null, 61);
        f52846d = OA0.m5181a(AbstractC12937rh0.m33906O(sg2, false, null, 5), PA0.f11383b, false, null, null, 61);
    }

    @Override // p000.Og2
    /* renamed from: d */
    public final Ig2 mo2026d(AbstractC13206tI0 abstractC13206tI0) {
        return new IZ1(m32561h(abstractC13206tI0, new OA0(Sg2.f14064b, false, false, null, 62)));
    }

    /* renamed from: g */
    public final Pair m32560g(KU1 ku1, InterfaceC6464dx interfaceC6464dx, OA0 oa0) {
        if (ku1.mo362r0().getParameters().isEmpty()) {
            return new Pair(ku1, Boolean.FALSE);
        }
        if (AbstractC11247hI0.m30007z(ku1)) {
            Ig2 ig2 = (Ig2) ku1.mo360l0().get(0);
            Rl2 mo3230a = ig2.mo3230a();
            AbstractC13206tI0 mo3231b = ig2.mo3231b();
            AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
            return new Pair(AbstractC11621je0.m31656Q(ku1.mo361o0(), ku1.mo362r0(), Uv2.m7483R(new IZ1(m32561h(mo3231b, oa0), mo3230a)), ku1.mo363t0()), Boolean.FALSE);
        }
        if (AbstractC12602pe0.m33328C(ku1)) {
            return new Pair(X10.m8101c(W10.f16662n, ku1.mo362r0().toString()), Boolean.FALSE);
        }
        InterfaceC10139aZ0 mo4963x = interfaceC6464dx.mo4963x(this);
        AbstractC10379bz0.m10864p(mo4963x, "getMemberScope(...)");
        C10651dg2 mo361o0 = ku1.mo361o0();
        InterfaceC11466ig2 mo2811o = interfaceC6464dx.mo2811o();
        AbstractC10379bz0.m10864p(mo2811o, "getTypeConstructor(...)");
        List parameters = interfaceC6464dx.mo2811o().getParameters();
        AbstractC10379bz0.m10864p(parameters, "getParameters(...)");
        List<Eg2> list = parameters;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        for (Eg2 eg2 : list) {
            AbstractC10379bz0.m10862n(eg2);
            HU1 hu1 = this.f52847b;
            arrayList.add(C9695Th1.m7066c(eg2, oa0, hu1, hu1.m3207j(eg2, oa0)));
        }
        return new Pair(AbstractC11621je0.m31658S(mo361o0, mo2811o, arrayList, ku1.mo363t0(), mo4963x, new C0463H(interfaceC6464dx, this, ku1, oa0)), Boolean.TRUE);
    }

    /* renamed from: h */
    public final AbstractC13206tI0 m32561h(AbstractC13206tI0 abstractC13206tI0, OA0 oa0) {
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (mo1043c instanceof Eg2) {
            oa0.getClass();
            return m32561h(this.f52847b.m3207j((Eg2) mo1043c, OA0.m5181a(oa0, null, true, null, null, 59)), oa0);
        }
        if (!(mo1043c instanceof InterfaceC6464dx)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + mo1043c).toString());
        }
        InterfaceC8602zx mo1043c2 = AbstractC14007yB2.m36025c0(abstractC13206tI0).mo362r0().mo1043c();
        if (mo1043c2 instanceof InterfaceC6464dx) {
            Pair m32560g = m32560g(AbstractC14007yB2.m36010N(abstractC13206tI0), (InterfaceC6464dx) mo1043c, f52845c);
            KU1 ku1 = (KU1) m32560g.f51157a;
            boolean booleanValue = ((Boolean) m32560g.f51158b).booleanValue();
            Pair m32560g2 = m32560g(AbstractC14007yB2.m36025c0(abstractC13206tI0), (InterfaceC6464dx) mo1043c2, f52846d);
            KU1 ku12 = (KU1) m32560g2.f51157a;
            return (booleanValue || ((Boolean) m32560g2.f51158b).booleanValue()) ? new C12334ny1(ku1, ku12) : AbstractC11621je0.m31696y(ku1, ku12);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + mo1043c2 + "\" while for lower it's \"" + mo1043c + '\"').toString());
    }
}
