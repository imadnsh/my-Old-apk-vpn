package p000;

import java.lang.reflect.Method;

/* renamed from: tK1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC13211tK1 {

    /* renamed from: a */
    public static final C7576kx f57663a;

    static {
        C9576Rc0 c9576Rc0 = new C9576Rc0("java.lang.Void");
        f57663a = new C7576kx(c9576Rc0.m6439b(), c9576Rc0.f13237a.m6762f());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static C11074gD0 m34637a(InterfaceC9850We0 interfaceC9850We0) {
        String m33287o = AbstractC12586pY0.m33287o(interfaceC9850We0);
        if (m33287o == null) {
            if (interfaceC9850We0 instanceof C8801Ct1) {
                String m32911b = AbstractC0557IR.m3550k(interfaceC9850We0).getName().m32911b();
                AbstractC10379bz0.m10864p(m32911b, "asString(...)");
                m33287o = JC0.m3754a(m32911b);
            } else if (interfaceC9850We0 instanceof C9125It1) {
                String m32911b2 = AbstractC0557IR.m3550k(interfaceC9850We0).getName().m32911b();
                AbstractC10379bz0.m10864p(m32911b2, "asString(...)");
                m33287o = JC0.m3755b(m32911b2);
            } else {
                m33287o = ((AbstractC7670mM) interfaceC9850We0).getName().m32911b();
                AbstractC10379bz0.m10864p(m33287o, "asString(...)");
            }
        }
        return new C11074gD0(new C11400iD0(m33287o, AbstractC10075a61.m9209x(interfaceC9850We0, 1)));
    }

    /* renamed from: b */
    public static IK1 m34638b(InterfaceC14276zt1 interfaceC14276zt1) {
        AbstractC10379bz0.m10865q(interfaceC14276zt1, "possiblyOverriddenProperty");
        InterfaceC14276zt1 mo191a = ((InterfaceC14276zt1) AbstractC0420GR.m2617s(interfaceC14276zt1)).mo191a();
        AbstractC10379bz0.m10864p(mo191a, "getOriginal(...)");
        if (mo191a instanceof C7471jS) {
            C7471jS c7471jS = (C7471jS) mo191a;
            C13140su1 c13140su1 = c7471jS.f50003B;
            C9582Rf0 c9582Rf0 = ED0.f3236d;
            AbstractC10379bz0.m10864p(c9582Rf0, "propertySignature");
            C14010yD0 c14010yD0 = (C14010yD0) C90.m1060L(c13140su1, c9582Rf0);
            if (c14010yD0 != null) {
                return new C12870rD0(mo191a, c13140su1, c14010yD0, c7471jS.f50004C, c7471jS.f50005D);
            }
        } else if (mo191a instanceof C12861rA0) {
            C12861rA0 c12861rA0 = (C12861rA0) mo191a;
            IX1 source = c12861rA0.getSource();
            C13048sK1 c13048sK1 = source instanceof C13048sK1 ? (C13048sK1) source : null;
            AbstractC12875rF1 abstractC12875rF1 = c13048sK1 != null ? c13048sK1.f56912a : null;
            if (abstractC12875rF1 instanceof C13201tF1) {
                return new C12544pD0(((C13201tF1) abstractC12875rF1).f57630a);
            }
            if (!(abstractC12875rF1 instanceof C13690wF1)) {
                throw new C12554pI0("Incorrect resolution sequence for Java field " + mo191a + " (source = " + abstractC12875rF1 + ')');
            }
            Method method = ((C13690wF1) abstractC12875rF1).f59616a;
            C9125It1 c9125It1 = c12861rA0.f1387y;
            IX1 source2 = c9125It1 != null ? c9125It1.getSource() : null;
            C13048sK1 c13048sK12 = source2 instanceof C13048sK1 ? (C13048sK1) source2 : null;
            AbstractC12875rF1 abstractC12875rF12 = c13048sK12 != null ? c13048sK12.f56912a : null;
            C13690wF1 c13690wF1 = abstractC12875rF12 instanceof C13690wF1 ? (C13690wF1) abstractC12875rF12 : null;
            return new C12707qD0(method, c13690wF1 != null ? c13690wF1.f59616a : null);
        }
        C8801Ct1 getter = mo191a.getGetter();
        AbstractC10379bz0.m10862n(getter);
        C11074gD0 m34637a = m34637a(getter);
        C9125It1 setter = mo191a.getSetter();
        return new C13033sD0(m34637a, setter != null ? m34637a(setter) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static R81 m34639c(InterfaceC9850We0 interfaceC9850We0) {
        Method method;
        AbstractC10379bz0.m10865q(interfaceC9850We0, "possiblySubstitutedFunction");
        InterfaceC9850We0 mo191a = ((InterfaceC9850We0) AbstractC0420GR.m2617s(interfaceC9850We0)).mo191a();
        AbstractC10379bz0.m10864p(mo191a, "getOriginal(...)");
        if (!(mo191a instanceof InterfaceC0963OR)) {
            if (mo191a instanceof C12369oA0) {
                IX1 source = ((C12369oA0) mo191a).getSource();
                C13048sK1 c13048sK1 = source instanceof C13048sK1 ? (C13048sK1) source : null;
                AbstractC12875rF1 abstractC12875rF1 = c13048sK1 != null ? c13048sK1.f56912a : null;
                C13690wF1 c13690wF1 = abstractC12875rF1 instanceof C13690wF1 ? (C13690wF1) abstractC12875rF1 : null;
                if (c13690wF1 != null && (method = c13690wF1.f59616a) != null) {
                    return new C10748eD0(method);
                }
                throw new C12554pI0("Incorrect resolution sequence for Java method " + mo191a);
            }
            if (!(mo191a instanceof C10739eA0)) {
                AbstractC7670mM abstractC7670mM = (AbstractC7670mM) mo191a;
                if ((abstractC7670mM.getName().equals(GZ1.f5073c) && AbstractC12776qh2.m33628X(mo191a)) || ((abstractC7670mM.getName().equals(GZ1.f5071a) && AbstractC12776qh2.m33628X(mo191a)) || (AbstractC10379bz0.m10859k(abstractC7670mM.getName(), C1066Py.f12068e) && mo191a.mo1413z().isEmpty()))) {
                    return m34637a(mo191a);
                }
                throw new C12554pI0("Unknown origin of " + mo191a + " (" + mo191a.getClass() + ')');
            }
            IX1 source2 = ((C10739eA0) mo191a).getSource();
            C13048sK1 c13048sK12 = source2 instanceof C13048sK1 ? (C13048sK1) source2 : null;
            Object obj = c13048sK12 != null ? c13048sK12.f56912a : null;
            if (obj instanceof C12712qF1) {
                return new C10585dD0(((C12712qF1) obj).f55410a);
            }
            if (obj instanceof C12220nF1) {
                C12220nF1 c12220nF1 = (C12220nF1) obj;
                if (c12220nF1.f53079a.isAnnotation()) {
                    return new C10421cD0(c12220nF1.f53079a);
                }
            }
            throw new C12554pI0("Incorrect resolution sequence for Java constructor " + mo191a + " (" + obj + ')');
        }
        InterfaceC2017cS interfaceC2017cS = (InterfaceC2017cS) mo191a;
        AbstractC0200D1 mo5625W = interfaceC2017cS.mo5625W();
        if (mo5625W instanceof C11833ku1) {
            X40 x40 = FD0.f4107a;
            C11400iD0 m2247c = FD0.m2247c((C11833ku1) mo5625W, interfaceC2017cS.mo5622A(), interfaceC2017cS.mo5628w());
            if (m2247c != null) {
                return new C11074gD0(m2247c);
            }
        }
        if (mo5625W instanceof C9935Xt1) {
            X40 x402 = FD0.f4107a;
            C11400iD0 m2245a = FD0.m2245a((C9935Xt1) mo5625W, interfaceC2017cS.mo5622A(), interfaceC2017cS.mo5628w());
            if (m2245a != null) {
                String str = m2245a.f46995f;
                String str2 = m2245a.f46996g;
                InterfaceC7602lM mo521f = interfaceC9850We0.mo521f();
                AbstractC10379bz0.m10864p(mo521f, "getContainingDeclaration(...)");
                if (AbstractC13960xw0.m35929b(mo521f)) {
                    return new C11074gD0(m2245a);
                }
                InterfaceC7602lM mo521f2 = interfaceC9850We0.mo521f();
                AbstractC10379bz0.m10864p(mo521f2, "getContainingDeclaration(...)");
                if (!AbstractC13960xw0.m35931d(mo521f2)) {
                    return new C10911fD0(m2245a);
                }
                InterfaceC8556zE interfaceC8556zE = (InterfaceC8556zE) interfaceC9850We0;
                if (interfaceC8556zE.mo8768T()) {
                    if (!AbstractC10379bz0.m10859k(str, "constructor-impl") || !E12.m1724k0(str2, ")V", false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + m2245a).toString());
                    }
                } else {
                    if (!AbstractC10379bz0.m10859k(str, "constructor-impl")) {
                        throw new IllegalArgumentException(("Invalid signature: " + m2245a).toString());
                    }
                    InterfaceC6464dx mo8770U = interfaceC8556zE.mo8770U();
                    AbstractC10379bz0.m10864p(mo8770U, "getConstructedClass(...)");
                    C7576kx m3545f = AbstractC0557IR.m3545f(mo8770U);
                    AbstractC10379bz0.m10862n(m3545f);
                    String m33102b = AbstractC7858ox.m33102b(m3545f.m32096b());
                    if (E12.m1724k0(str2, ")V", false)) {
                        String str3 = AbstractC13814x12.m35607S0(str2, "V") + m33102b;
                        AbstractC10379bz0.m10865q(str, "name");
                        AbstractC10379bz0.m10865q(str3, "desc");
                        m2245a = new C11400iD0(str, str3);
                    } else if (!E12.m1724k0(str2, m33102b, false)) {
                        throw new IllegalArgumentException(("Invalid signature: " + m2245a).toString());
                    }
                }
                return new C11074gD0(m2245a);
            }
        }
        return m34637a(mo191a);
    }
}
