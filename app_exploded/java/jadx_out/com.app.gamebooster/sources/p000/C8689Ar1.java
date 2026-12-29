package p000;

/* renamed from: Ar1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C8689Ar1 extends AbstractC14237zg1 {

    /* renamed from: a */
    public final Object f569a;

    public C8689Ar1(Object obj) {
        this.f569a = obj;
    }

    @Override // p000.AbstractC14237zg1
    /* renamed from: a */
    public final Object mo331a() {
        return this.f569a;
    }

    @Override // p000.AbstractC14237zg1
    /* renamed from: b */
    public final boolean mo332b() {
        return true;
    }

    @Override // p000.AbstractC14237zg1
    /* renamed from: c */
    public final Object mo333c(InterfaceC11861l32 interfaceC11861l32) {
        return this.f569a;
    }

    @Override // p000.AbstractC14237zg1
    /* renamed from: d */
    public final Object mo334d() {
        return this.f569a;
    }

    @Override // p000.AbstractC14237zg1
    public final boolean equals(Object obj) {
        if (obj instanceof C8689Ar1) {
            return this.f569a.equals(((C8689Ar1) obj).f569a);
        }
        return false;
    }

    @Override // p000.AbstractC14237zg1
    public final int hashCode() {
        return this.f569a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f569a + ")";
    }
}
