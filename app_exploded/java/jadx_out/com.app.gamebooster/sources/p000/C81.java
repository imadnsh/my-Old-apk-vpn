package p000;

import java.util.Collection;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C81 implements InterfaceC0191Cu {

    /* renamed from: a */
    public final Ig2 f1651a;

    /* renamed from: b */
    public InterfaceC13254te0 f1652b;

    /* renamed from: c */
    public final C81 f1653c;

    /* renamed from: d */
    public final Eg2 f1654d;

    /* renamed from: e */
    public final Object f1655e;

    public /* synthetic */ C81(Ig2 ig2, C1164RR c1164rr, Eg2 eg2, int i) {
        this(ig2, (i & 2) != 0 ? null : c1164rr, (C81) null, (i & 8) != 0 ? null : eg2);
    }

    @Override // p000.InterfaceC0191Cu
    /* renamed from: a */
    public final Ig2 mo1041a() {
        return this.f1651a;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC11466ig2
    /* renamed from: b */
    public final Collection mo1042b() {
        Collection collection = (List) this.f1655e.getValue();
        if (collection == null) {
            collection = C12994s00.f56619a;
        }
        return collection;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: c */
    public final InterfaceC8602zx mo1043c() {
        return null;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: d */
    public final boolean mo1044d() {
        return false;
    }

    @Override // p000.InterfaceC11466ig2
    /* renamed from: e */
    public final AbstractC11247hI0 mo1045e() {
        AbstractC13206tI0 mo3231b = this.f1651a.mo3231b();
        AbstractC10379bz0.m10864p(mo3231b, "getType(...)");
        return Uv2.m7473E(mo3231b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C81.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        C81 c81 = (C81) obj;
        C81 c812 = this.f1653c;
        if (c812 == null) {
            c812 = this;
        }
        C81 c813 = c81.f1653c;
        if (c813 != null) {
            obj = c813;
        }
        return c812 == obj;
    }

    @Override // p000.InterfaceC11466ig2
    public final List getParameters() {
        return C12994s00.f56619a;
    }

    public final int hashCode() {
        C81 c81 = this.f1653c;
        return c81 != null ? c81.hashCode() : super.hashCode();
    }

    public final String toString() {
        return "CapturedType(" + this.f1651a + ')';
    }

    public C81(Ig2 ig2, InterfaceC13254te0 interfaceC13254te0, C81 c81, Eg2 eg2) {
        AbstractC10379bz0.m10865q(ig2, "projection");
        this.f1651a = ig2;
        this.f1652b = interfaceC13254te0;
        this.f1653c = c81;
        this.f1654d = eg2;
        this.f1655e = AbstractC13019s81.m34079V(OM0.f10862b, new C6733i2(this, 28));
    }
}
