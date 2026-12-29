package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class MY1 implements InterfaceC10896f80 {

    /* renamed from: a */
    public final float f9394a;

    /* renamed from: b */
    public final float f9395b;

    /* renamed from: c */
    public final Object f9396c;

    public MY1(float f, float f2, Object obj) {
        this.f9394a = f;
        this.f9395b = f2;
        this.f9396c = obj;
    }

    @Override // p000.InterfaceC6771id
    /* renamed from: a */
    public final InterfaceC12136mm2 mo4748a(InterfaceC12115mf2 interfaceC12115mf2) {
        Object obj = this.f9396c;
        AbstractC7902pd abstractC7902pd = obj == null ? null : (AbstractC7902pd) ((C12278nf2) interfaceC12115mf2).f53374a.invoke(obj);
        int[] iArr = AbstractC12299nm2.f53440a;
        float f = this.f9394a;
        float f2 = this.f9395b;
        InterfaceC7970qd c14213zX1 = abstractC7902pd != null ? new C14213zX1(abstractC7902pd, f, f2) : new Q22(f, f2);
        QU1 qu1 = new QU1();
        qu1.f12499a = new RQ1(c14213zX1);
        return qu1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof MY1) {
            MY1 my1 = (MY1) obj;
            if (my1.f9394a == this.f9394a && my1.f9395b == this.f9395b && AbstractC10379bz0.m10859k(my1.f9396c, this.f9396c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f9396c;
        return Float.hashCode(this.f9395b) + AbstractC8432xM.m35716b(this.f9394a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ MY1(Object obj, int i) {
        this(1.0f, 1500.0f, (i & 4) != 0 ? null : obj);
    }
}
