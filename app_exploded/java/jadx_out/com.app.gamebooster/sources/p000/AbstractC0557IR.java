package p000;

import java.util.Collection;
import kotlin.jvm.functions.Function1;

/* renamed from: IR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public abstract class AbstractC0557IR {

    /* renamed from: a */
    public static final /* synthetic */ int f6359a = 0;

    static {
        C12352o41.m32908e("value");
    }

    /* renamed from: a */
    public static final boolean m3540a(Ml2 ml2) {
        Boolean m10522r = AbstractC10216az0.m10522r(Uv2.m7483R(ml2), Z81.f19035d, C0494HR.f5770b);
        AbstractC10379bz0.m10864p(m10522r, "ifAny(...)");
        return m10522r.booleanValue();
    }

    /* renamed from: b */
    public static InterfaceC7703mt m3541b(InterfaceC7703mt interfaceC7703mt, Function1 function1) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "<this>");
        return (InterfaceC7703mt) AbstractC10216az0.m10513i(Uv2.m7483R(interfaceC7703mt), new C6505eZ(19), new C2007cJ(new YE1(), function1));
    }

    /* renamed from: c */
    public static final C9576Rc0 m3542c(InterfaceC7733nM interfaceC7733nM) {
        AbstractC10379bz0.m10865q(interfaceC7733nM, "<this>");
        C9630Sc0 m3547h = m3547h(interfaceC7733nM);
        if (!m3547h.m6761d()) {
            m3547h = null;
        }
        if (m3547h != null) {
            return m3547h.m6763g();
        }
        return null;
    }

    /* renamed from: d */
    public static final InterfaceC6464dx m3543d(InterfaceC0569Id interfaceC0569Id) {
        AbstractC10379bz0.m10865q(interfaceC0569Id, "<this>");
        InterfaceC8602zx mo1043c = interfaceC0569Id.getType().mo362r0().mo1043c();
        if (mo1043c instanceof InterfaceC6464dx) {
            return (InterfaceC6464dx) mo1043c;
        }
        return null;
    }

    /* renamed from: e */
    public static final AbstractC11247hI0 m3544e(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        return m3549j(interfaceC7602lM).mo3720e();
    }

    /* renamed from: f */
    public static final C7576kx m3545f(InterfaceC8602zx interfaceC8602zx) {
        InterfaceC7602lM mo521f;
        C7576kx m3545f;
        if (interfaceC8602zx == null || (mo521f = interfaceC8602zx.mo521f()) == null) {
            return null;
        }
        if (mo521f instanceof InterfaceC9753Uj1) {
            C9576Rc0 c9576Rc0 = ((AbstractC9807Vj1) ((InterfaceC9753Uj1) mo521f)).f16453f;
            C12352o41 name = interfaceC8602zx.getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            return new C7576kx(c9576Rc0, name);
        }
        if (!(mo521f instanceof InterfaceC0063Ax) || (m3545f = m3545f((InterfaceC8602zx) mo521f)) == null) {
            return null;
        }
        C12352o41 name2 = interfaceC8602zx.getName();
        AbstractC10379bz0.m10864p(name2, "getName(...)");
        return m3545f.m32097d(name2);
    }

    /* renamed from: g */
    public static final C9576Rc0 m3546g(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        C9576Rc0 m2606h = AbstractC0420GR.m2606h(interfaceC7602lM);
        return m2606h != null ? m2606h : AbstractC0420GR.m2605g(interfaceC7602lM.mo521f()).m6758a(interfaceC7602lM.getName()).m6763g();
    }

    /* renamed from: h */
    public static final C9630Sc0 m3547h(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        C9630Sc0 m2605g = AbstractC0420GR.m2605g(interfaceC7602lM);
        AbstractC10379bz0.m10864p(m2605g, "getFqName(...)");
        return m2605g;
    }

    /* renamed from: i */
    public static final void m3548i(InterfaceC12998s11 interfaceC12998s11) {
        AbstractC10379bz0.m10865q(interfaceC12998s11, "<this>");
        if (interfaceC12998s11.mo3723n0(AbstractC6490eM.f44027c) != null) {
            throw new ClassCastException();
        }
    }

    /* renamed from: j */
    public static final InterfaceC12998s11 m3549j(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        InterfaceC12998s11 m2602d = AbstractC0420GR.m2602d(interfaceC7602lM);
        AbstractC10379bz0.m10864p(m2602d, "getContainingModule(...)");
        return m2602d;
    }

    /* renamed from: k */
    public static final InterfaceC7703mt m3550k(InterfaceC7703mt interfaceC7703mt) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "<this>");
        if (!(interfaceC7703mt instanceof InterfaceC13300tt1)) {
            return interfaceC7703mt;
        }
        InterfaceC14276zt1 m35008H0 = ((AbstractC13463ut1) ((InterfaceC13300tt1) interfaceC7703mt)).m35008H0();
        AbstractC10379bz0.m10864p(m35008H0, "getCorrespondingProperty(...)");
        return m35008H0;
    }

    /* renamed from: l */
    public static final U80 m3551l(InterfaceC7703mt interfaceC7703mt) {
        AbstractC10379bz0.m10865q(interfaceC7703mt, "<this>");
        InterfaceC12571pQ1 m32283b0 = AbstractC7626li.m32283b0(new InterfaceC7703mt[]{interfaceC7703mt});
        Collection mo913g = interfaceC7703mt.mo913g();
        AbstractC10379bz0.m10864p(mo913g, "getOverriddenDescriptors(...)");
        return AbstractC13386uQ1.m34894k0(AbstractC7626li.m32283b0(new InterfaceC12571pQ1[]{m32283b0, new U80(AbstractC8207tz.m34787I0(mo913g), new C0824MH(1), C13875xQ1.f60369b)}));
    }
}
