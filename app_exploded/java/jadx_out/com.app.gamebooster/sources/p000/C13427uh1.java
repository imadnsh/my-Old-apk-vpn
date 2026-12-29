package p000;

/* renamed from: uh1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13427uh1 extends AbstractC13590vh1 {

    /* renamed from: a */
    public final MJ1 f58592a;

    /* renamed from: b */
    public final C6768ia f58593b;

    public C13427uh1(MJ1 mj1) {
        C6768ia c6768ia;
        this.f58592a = mj1;
        if (U51.m7263v(mj1)) {
            c6768ia = null;
        } else {
            c6768ia = AbstractC7544ka.m32011a();
            InterfaceC11809km1.m32044c(c6768ia, mj1);
        }
        this.f58593b = c6768ia;
    }

    @Override // p000.AbstractC13590vh1
    /* renamed from: a */
    public final C11403iE1 mo34379a() {
        MJ1 mj1 = this.f58592a;
        return new C11403iE1(mj1.f9277a, mj1.f9278b, mj1.f9279c, mj1.f9280d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C13427uh1) {
            return AbstractC10379bz0.m10859k(this.f58592a, ((C13427uh1) obj).f58592a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f58592a.hashCode();
    }
}
