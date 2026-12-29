package p000;

import java.util.Collection;
import java.util.List;

/* renamed from: l2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC7582l2 implements InterfaceC11466ig2 {

    /* renamed from: a */
    public int f51323a;

    /* renamed from: b */
    public final C12898rR0 f51324b;

    public AbstractC7582l2(V02 v02) {
        AbstractC10379bz0.m10865q(v02, "storageManager");
        this.f51324b = new C12898rR0((C14038yR0) v02, new C6733i2(this, 1), new C0463H(this, 5));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof InterfaceC11466ig2) && obj.hashCode() == hashCode()) {
            InterfaceC11466ig2 interfaceC11466ig2 = (InterfaceC11466ig2) obj;
            if (interfaceC11466ig2.getParameters().size() == getParameters().size()) {
                InterfaceC8602zx mo1043c = mo1043c();
                InterfaceC8602zx mo1043c2 = interfaceC11466ig2.mo1043c();
                if (mo1043c2 == null || X10.m8104f(mo1043c) || AbstractC0420GR.m2612n(mo1043c) || X10.m8104f(mo1043c2) || AbstractC0420GR.m2612n(mo1043c2)) {
                    return false;
                }
                return mo5482j(mo1043c2);
            }
        }
        return false;
    }

    /* renamed from: f */
    public abstract Collection mo6451f();

    /* renamed from: g */
    public abstract AbstractC13206tI0 mo5481g();

    /* renamed from: h */
    public abstract V81 mo6452h();

    public final int hashCode() {
        int i = this.f51323a;
        if (i != 0) {
            return i;
        }
        InterfaceC8602zx mo1043c = mo1043c();
        int identityHashCode = (X10.m8104f(mo1043c) || AbstractC0420GR.m2612n(mo1043c)) ? System.identityHashCode(this) : AbstractC0420GR.m2605g(mo1043c).f14001a.hashCode();
        this.f51323a = identityHashCode;
        return identityHashCode;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public final List mo1042b() {
        return ((C7509k2) this.f51324b.invoke()).f50555b;
    }

    /* renamed from: j */
    public abstract boolean mo5482j(InterfaceC8602zx interfaceC8602zx);

    /* renamed from: k */
    public List mo32125k(List list) {
        return list;
    }
}
