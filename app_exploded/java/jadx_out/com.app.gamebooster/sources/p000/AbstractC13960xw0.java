package p000;

/* renamed from: xw0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC13960xw0 {
    static {
        C9576Rc0 c9576Rc0 = new C9576Rc0("kotlin.jvm.JvmInline");
        c9576Rc0.m6439b();
        C12352o41 m6762f = c9576Rc0.f13237a.m6762f();
        C9576Rc0 c9576Rc02 = C9576Rc0.f13236c;
        AbstractC10075a61.m9137F0(m6762f).f13237a.m6760c();
        new C9576Rc0("kotlin.jvm.JvmName");
    }

    /* renamed from: a */
    public static final boolean m35928a(InterfaceC7703mt interfaceC7703mt) {
        Al2 mo4950N;
        AbstractC10379bz0.m10865q(interfaceC7703mt, "<this>");
        if (!(interfaceC7703mt instanceof C8801Ct1)) {
            return false;
        }
        InterfaceC14276zt1 m35008H0 = ((C8801Ct1) interfaceC7703mt).m35008H0();
        AbstractC10379bz0.m10864p(m35008H0, "getCorrespondingProperty(...)");
        if (m35008H0.mo899I() != null) {
            return false;
        }
        InterfaceC7602lM mo521f = m35008H0.mo521f();
        InterfaceC6464dx interfaceC6464dx = mo521f instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo521f : null;
        if (interfaceC6464dx == null || (mo4950N = interfaceC6464dx.mo4950N()) == null) {
            return false;
        }
        C12352o41 name = m35008H0.getName();
        AbstractC10379bz0.m10864p(name, "getName(...)");
        return mo4950N.mo298a(name);
    }

    /* renamed from: b */
    public static final boolean m35929b(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        return (interfaceC7602lM instanceof InterfaceC6464dx) && (((InterfaceC6464dx) interfaceC7602lM).mo4950N() instanceof C13797ww0);
    }

    /* renamed from: c */
    public static final boolean m35930c(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (mo1043c != null) {
            return m35929b(mo1043c);
        }
        return false;
    }

    /* renamed from: d */
    public static final boolean m35931d(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        return (interfaceC7602lM instanceof InterfaceC6464dx) && (((InterfaceC6464dx) interfaceC7602lM).mo4950N() instanceof I21);
    }

    /* renamed from: e */
    public static final boolean m35932e(Pl2 pl2) {
        if (pl2.mo899I() != null) {
            return false;
        }
        InterfaceC7602lM mo521f = pl2.mo521f();
        C12352o41 c12352o41 = null;
        InterfaceC6464dx interfaceC6464dx = mo521f instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo521f : null;
        if (interfaceC6464dx != null) {
            int i = AbstractC0557IR.f6359a;
            Al2 mo4950N = interfaceC6464dx.mo4950N();
            C13797ww0 c13797ww0 = mo4950N instanceof C13797ww0 ? (C13797ww0) mo4950N : null;
            if (c13797ww0 != null) {
                c12352o41 = c13797ww0.f60024a;
            }
        }
        return AbstractC10379bz0.m10859k(c12352o41, pl2.getName());
    }

    /* renamed from: f */
    public static final boolean m35933f(InterfaceC7602lM interfaceC7602lM) {
        AbstractC10379bz0.m10865q(interfaceC7602lM, "<this>");
        return m35929b(interfaceC7602lM) || m35931d(interfaceC7602lM);
    }

    /* renamed from: g */
    public static final boolean m35934g(AbstractC13206tI0 abstractC13206tI0) {
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (mo1043c != null) {
            return m35933f(mo1043c);
        }
        return false;
    }

    /* renamed from: h */
    public static final boolean m35935h(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        return (mo1043c == null || !m35931d(mo1043c) || Ug2.m7392e(abstractC13206tI0)) ? false : true;
    }

    /* renamed from: i */
    public static final KU1 m35936i(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "<this>");
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        InterfaceC6464dx interfaceC6464dx = mo1043c instanceof InterfaceC6464dx ? (InterfaceC6464dx) mo1043c : null;
        if (interfaceC6464dx != null) {
            int i = AbstractC0557IR.f6359a;
            Al2 mo4950N = interfaceC6464dx.mo4950N();
            C13797ww0 c13797ww0 = mo4950N instanceof C13797ww0 ? (C13797ww0) mo4950N : null;
            if (c13797ww0 != null) {
                return (KU1) c13797ww0.f60025b;
            }
        }
        return null;
    }
}
