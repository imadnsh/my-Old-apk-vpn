package p000;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class YE0 implements VE0 {

    /* renamed from: e */
    public static final /* synthetic */ InterfaceC12711qF0[] f18423e;

    /* renamed from: a */
    public final WD0 f18424a;

    /* renamed from: b */
    public final int f18425b;

    /* renamed from: c */
    public final UE0 f18426c;

    /* renamed from: d */
    public final HF1 f18427d;

    static {
        C8963Ft1 c8963Ft1 = new C8963Ft1(YE0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ParameterDescriptor;", 0);
        JF1 jf1 = IF1.f6249a;
        f18423e = new InterfaceC12711qF0[]{jf1.mo3774h(c8963Ft1), GD0.m2521c(YE0.class, "annotations", "getAnnotations()Ljava/util/List;", 0, jf1)};
    }

    public YE0(WD0 wd0, int i, UE0 ue0, InterfaceC13254te0 interfaceC13254te0) {
        this.f18424a = wd0;
        this.f18425b = i;
        this.f18426c = ue0;
        this.f18427d = AbstractC1609YI.m8541w(null, interfaceC13254te0);
        AbstractC1609YI.m8541w(null, new WE0(this, 0));
    }

    /* renamed from: a */
    public final InterfaceC13113sl1 m8481a() {
        InterfaceC12711qF0 interfaceC12711qF0 = f18423e[0];
        Object invoke = this.f18427d.invoke();
        AbstractC10379bz0.m10864p(invoke, "getValue(...)");
        return (InterfaceC13113sl1) invoke;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof YE0)) {
            return false;
        }
        YE0 ye0 = (YE0) obj;
        return AbstractC10379bz0.m10859k(this.f18424a, ye0.f18424a) && this.f18425b == ye0.f18425b;
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        throw null;
    }

    public final String getName() {
        InterfaceC13113sl1 m8481a = m8481a();
        Ml2 ml2 = m8481a instanceof Ml2 ? (Ml2) m8481a : null;
        if (ml2 != null && !ml2.mo521f().mo4879X()) {
            C12352o41 name = ml2.getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            if (!name.f53732b) {
                return name.m32911b();
            }
        }
        return null;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f18425b) + (this.f18424a.hashCode() * 31);
    }

    /* renamed from: k */
    public final BF0 m8482k() {
        AbstractC13206tI0 type = m8481a().getType();
        AbstractC10379bz0.m10864p(type, "getType(...)");
        return new BF0(type, new WE0(this, 1));
    }

    /* renamed from: m */
    public final boolean m8483m() {
        InterfaceC13113sl1 m8481a = m8481a();
        Ml2 ml2 = m8481a instanceof Ml2 ? (Ml2) m8481a : null;
        if (ml2 != null) {
            return AbstractC0557IR.m3540a(ml2);
        }
        return false;
    }

    /* renamed from: n */
    public final boolean m8484n() {
        InterfaceC13113sl1 m8481a = m8481a();
        return (m8481a instanceof Ml2) && ((Ml2) m8481a).f9619k != null;
    }

    public final String toString() {
        String m5565b;
        C0095BR c0095br = PF1.f11447a;
        StringBuilder sb = new StringBuilder();
        int ordinal = this.f18426c.ordinal();
        if (ordinal == 0) {
            sb.append("instance parameter");
        } else if (ordinal == 1) {
            sb.append("extension receiver parameter");
        } else {
            if (ordinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            sb.append("parameter #" + this.f18425b + ' ' + getName());
        }
        sb.append(" of ");
        InterfaceC7703mt mo7883p = this.f18424a.mo7883p();
        if (mo7883p instanceof InterfaceC14276zt1) {
            m5565b = PF1.m5566c((InterfaceC14276zt1) mo7883p);
        } else {
            if (!(mo7883p instanceof InterfaceC9850We0)) {
                throw new IllegalStateException(("Illegal callable: " + mo7883p).toString());
            }
            m5565b = PF1.m5565b((InterfaceC9850We0) mo7883p);
        }
        sb.append(m5565b);
        return sb.toString();
    }
}
