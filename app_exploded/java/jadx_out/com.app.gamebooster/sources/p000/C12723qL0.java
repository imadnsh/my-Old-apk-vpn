package p000;

import java.util.List;

/* renamed from: qL0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C12723qL0 implements InterfaceC14176zF0 {

    /* renamed from: a */
    public final XD0 f55481a;

    /* renamed from: b */
    public final boolean f55482b;

    /* renamed from: c */
    public final InterfaceC13254te0 f55483c;

    /* renamed from: d */
    public InterfaceC14176zF0 f55484d;

    public C12723qL0(XD0 xd0, boolean z, InterfaceC13254te0 interfaceC13254te0) {
        AbstractC10379bz0.m10865q(xd0, "classifier");
        AbstractC10379bz0.m10865q(interfaceC13254te0, "kTypeProvider");
        this.f55481a = xd0;
        this.f55482b = z;
        this.f55483c = interfaceC13254te0;
    }

    /* renamed from: a */
    public final InterfaceC14176zF0 m33520a() {
        if (this.f55484d == null) {
            this.f55484d = (InterfaceC14176zF0) this.f55483c.invoke();
        }
        InterfaceC14176zF0 interfaceC14176zF0 = this.f55484d;
        AbstractC10379bz0.m10862n(interfaceC14176zF0);
        return interfaceC14176zF0;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: c */
    public final boolean mo491c() {
        return this.f55482b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12723qL0)) {
            return m33520a().equals(obj);
        }
        C12723qL0 c12723qL0 = (C12723qL0) obj;
        return AbstractC10379bz0.m10859k(this.f55481a, c12723qL0.f55481a) && this.f55482b == c12723qL0.f55482b;
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: f */
    public final InterfaceC11728kE0 mo492f() {
        return this.f55481a;
    }

    @Override // p000.RD0
    public final List getAnnotations() {
        return m33520a().getAnnotations();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f55482b) + (this.f55481a.hashCode() * 31);
    }

    @Override // p000.InterfaceC14176zF0
    /* renamed from: j */
    public final List mo493j() {
        return m33520a().mo493j();
    }

    public final String toString() {
        return m33520a().toString();
    }
}
