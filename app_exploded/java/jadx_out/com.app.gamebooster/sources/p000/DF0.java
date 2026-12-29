package p000;

import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class DF0 implements CF0, InterfaceC11891lE0 {

    /* renamed from: d */
    public static final /* synthetic */ InterfaceC12711qF0[] f2537d = {IF1.f6249a.mo3774h(new C8963Ft1(DF0.class, "upperBounds", "getUpperBounds()Ljava/util/List;", 0))};

    /* renamed from: a */
    public final Eg2 f2538a;

    /* renamed from: b */
    public final HF1 f2539b;

    /* renamed from: c */
    public final EF0 f2540c;

    public DF0(EF0 ef0, Eg2 eg2) {
        Class cls;
        C10913fE0 c10913fE0;
        Object mo520c0;
        AbstractC10379bz0.m10865q(eg2, "descriptor");
        this.f2538a = eg2;
        this.f2539b = AbstractC1609YI.m8541w(null, new C6733i2(this, 25));
        if (ef0 == null) {
            InterfaceC7602lM mo521f = eg2.mo521f();
            AbstractC10379bz0.m10864p(mo521f, "getContainingDeclaration(...)");
            if (mo521f instanceof InterfaceC6464dx) {
                mo520c0 = m1480c((InterfaceC6464dx) mo521f);
            } else {
                if (!(mo521f instanceof InterfaceC7703mt)) {
                    throw new C12554pI0("Unknown type parameter container: " + mo521f);
                }
                InterfaceC7602lM mo521f2 = ((InterfaceC7703mt) mo521f).mo521f();
                AbstractC10379bz0.m10864p(mo521f2, "getContainingDeclaration(...)");
                if (mo521f2 instanceof InterfaceC6464dx) {
                    c10913fE0 = m1480c((InterfaceC6464dx) mo521f2);
                } else {
                    InterfaceC2017cS interfaceC2017cS = mo521f instanceof InterfaceC2017cS ? (InterfaceC2017cS) mo521f : null;
                    if (interfaceC2017cS == null) {
                        throw new C12554pI0("Non-class callable descriptor must be deserialized: " + mo521f);
                    }
                    InterfaceC1685ZR mo5623B = interfaceC2017cS.mo5623B();
                    C11889lD0 c11889lD0 = mo5623B instanceof C11889lD0 ? (C11889lD0) mo5623B : null;
                    EF1 ef1 = c11889lD0 != null ? c11889lD0.f51413c : null;
                    EF1 ef12 = ef1 instanceof EF1 ? ef1 : null;
                    if (ef12 == null || (cls = ef12.f3257a) == null) {
                        throw new C12554pI0("Container of deserialized member is not resolved: " + interfaceC2017cS);
                    }
                    c10913fE0 = (C10913fE0) AbstractC13019s81.m34068K(cls);
                }
                mo520c0 = mo521f.mo520c0(new C13893xZ1(c10913fE0, 11), Ti2.f14964a);
            }
            ef0 = (EF0) mo520c0;
        }
        this.f2540c = ef0;
    }

    /* renamed from: c */
    public static C10913fE0 m1480c(InterfaceC6464dx interfaceC6464dx) {
        Class m30382k = AbstractC11481il2.m30382k(interfaceC6464dx);
        C10913fE0 c10913fE0 = (C10913fE0) (m30382k != null ? AbstractC13019s81.m34068K(m30382k) : null);
        if (c10913fE0 != null) {
            return c10913fE0;
        }
        throw new C12554pI0("Type parameter container is not resolved: " + interfaceC6464dx.mo521f());
    }

    /* renamed from: a */
    public final String m1481a() {
        String m32911b = this.f2538a.getName().m32911b();
        AbstractC10379bz0.m10864p(m32911b, "asString(...)");
        return m32911b;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof DF0)) {
            return false;
        }
        DF0 df0 = (DF0) obj;
        return AbstractC10379bz0.m10859k(this.f2540c, df0.f2540c) && m1481a().equals(df0.m1481a());
    }

    @Override // p000.InterfaceC11891lE0
    public final InterfaceC8602zx getDescriptor() {
        return this.f2538a;
    }

    public final int hashCode() {
        return m1481a().hashCode() + (this.f2540c.hashCode() * 31);
    }

    public final String toString() {
        IF0 if0;
        StringBuilder sb = new StringBuilder();
        int ordinal = this.f2538a.mo1944s().ordinal();
        if (ordinal == 0) {
            if0 = IF0.f6245a;
        } else if (ordinal == 1) {
            if0 = IF0.f6246b;
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            if0 = IF0.f6247c;
        }
        int ordinal2 = if0.ordinal();
        if (ordinal2 != 0) {
            if (ordinal2 == 1) {
                sb.append("in ");
            } else {
                if (ordinal2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                sb.append("out ");
            }
        }
        sb.append(m1481a());
        return sb.toString();
    }
}
