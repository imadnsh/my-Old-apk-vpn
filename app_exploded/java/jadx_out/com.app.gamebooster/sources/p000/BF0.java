package p000;

import java.lang.reflect.Array;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class BF0 implements InterfaceC14176zF0 {

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC12711qF0[] f927e;

    /* renamed from: a */
    public final AbstractC13206tI0 f928a;

    /* renamed from: b */
    public final HF1 f929b;

    /* renamed from: c */
    public final HF1 f930c;

    /* renamed from: d */
    public final HF1 f931d;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(BF0.class, "classifier", "getClassifier()Lkotlin/reflect/KClassifier;", 0);
        JF1 jf1 = IF1.f6249a;
        f927e = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(BF0.class, "arguments", "getArguments()Ljava/util/List;", 0, jf1)};
    }

    public BF0(AbstractC13206tI0 abstractC13206tI0, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(abstractC13206tI0, "type");
        this.f928a = abstractC13206tI0;
        HF1 hf1 = interfaceC13254te0 instanceof HF1 ? (HF1) interfaceC13254te0 : null;
        this.f929b = hf1 == null ? interfaceC13254te0 != null ? AbstractC1609YI.m8541w(null, interfaceC13254te0) : null : hf1;
        this.f930c = AbstractC1609YI.m8541w(null, new AF0(this, 0));
        this.f931d = AbstractC1609YI.m8541w(null, new C7713n2(12, this, interfaceC13254te0));
    }

    /* renamed from: a */
    public final InterfaceC11728kE0 m490a(AbstractC13206tI0 abstractC13206tI0) {
        AbstractC13206tI0 mo3231b;
        InterfaceC8602zx mo1043c = abstractC13206tI0.mo362r0().mo1043c();
        if (mo1043c instanceof InterfaceC6464dx) {
            Class m30382k = AbstractC11481il2.m30382k((InterfaceC6464dx) mo1043c);
            if (m30382k != null) {
                if (!m30382k.isArray()) {
                    if (Ug2.m7392e(abstractC13206tI0)) {
                        return new C10913fE0(m30382k);
                    }
                    Class cls = (Class) AbstractC10426cF1.f22346b.get(m30382k);
                    if (cls != null) {
                        m30382k = cls;
                    }
                    return new C10913fE0(m30382k);
                }
                Ig2 ig2 = (Ig2) AbstractC8207tz.m34816l1(abstractC13206tI0.mo360l0());
                if (ig2 == null || (mo3231b = ig2.mo3231b()) == null) {
                    return new C10913fE0(m30382k);
                }
                InterfaceC11728kE0 m490a = m490a(mo3231b);
                if (m490a != null) {
                    return new C10913fE0(Array.newInstance((Class<?>) AbstractC13019s81.m34065H(AbstractC14007yB2.m36046w(m490a)), 0).getClass());
                }
                throw new C12554pI0("Cannot determine classifier for array element type: " + this);
            }
        } else {
            if (mo1043c instanceof Eg2) {
                return new DF0(null, (Eg2) mo1043c);
            }
            if (mo1043c instanceof InterfaceC10161ag2) {
                throw new A91("An operation is not implemented: Type alias classifiers are not yet supported");
            }
        }
        return null;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: c */
    public final boolean mo491c() {
        return this.f928a.mo363t0();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof BF0)) {
            return false;
        }
        BF0 bf0 = (BF0) obj;
        return AbstractC10379bz0.m10859k(this.f928a, bf0.f928a) && AbstractC10379bz0.m10859k(mo492f(), bf0.mo492f()) && mo493j().equals(bf0.mo493j());
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: f */
    public final InterfaceC11728kE0 mo492f() {
        InterfaceC12711qF0 interfaceC12711qF0 = f927e[0];
        return (InterfaceC11728kE0) this.f930c.invoke();
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        return AbstractC11481il2.m30375d(this.f928a);
    }

    public final int hashCode() {
        int hashCode = this.f928a.hashCode() * 31;
        InterfaceC11728kE0 mo492f = mo492f();
        return mo493j().hashCode() + ((hashCode + (mo492f != null ? mo492f.hashCode() : 0)) * 31);
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: j */
    public final List mo493j() {
        InterfaceC12711qF0 interfaceC12711qF0 = f927e[1];
        Object invoke = this.f931d.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (List) invoke;
    }

    public final String toString() {
        C0095BR c0095br = PF1.f11447a;
        return PF1.m5567d(this.f928a);
    }
}
