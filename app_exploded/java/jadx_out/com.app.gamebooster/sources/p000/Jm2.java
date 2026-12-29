package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Jm2 implements InterfaceC11901lJ0 {

    /* renamed from: a */
    public final C10735e82 f7419a;

    /* renamed from: b */
    public final int f7420b;

    /* renamed from: c */
    public final Md2 f7421c;

    /* renamed from: d */
    public final InterfaceC13254te0 f7422d;

    public Jm2(C10735e82 c10735e82, int i, Md2 md2, InterfaceC13254te0 interfaceC13254te0) {
        this.f7419a = c10735e82;
        this.f7420b = i;
        this.f7421c = md2;
        this.f7422d = interfaceC13254te0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Jm2)) {
            return false;
        }
        Jm2 jm2 = (Jm2) obj;
        return AbstractC10379bz0.m10859k(this.f7419a, jm2.f7419a) && this.f7420b == jm2.f7420b && AbstractC10379bz0.m10859k(this.f7421c, jm2.f7421c) && AbstractC10379bz0.m10859k(this.f7422d, jm2.f7422d);
    }

    public final int hashCode() {
        return this.f7422d.hashCode() + ((this.f7421c.hashCode() + GD0.m2519a(this.f7420b, this.f7419a.hashCode() * 31, 31)) * 31);
    }

    @Override // p000.InterfaceC11901lJ0
    /* renamed from: measure-3p2s80s, reason: not valid java name */
    public final InterfaceC12420oX0 mo36436measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(C7945qE.m33506a(j, 0, 0, 0, Integer.MAX_VALUE, 7));
        int min = Math.min(mo936P.f44410b, C7945qE.m33512g(j));
        return interfaceC12584pX0.mo3059R(mo936P.f44409a, min, C13157t00.f57499a, new MD1(this, mo936P, min));
    }

    public final String toString() {
        return "VerticalScrollLayoutModifier(scrollerPosition=" + this.f7419a + ", cursorOffset=" + this.f7420b + ", transformedText=" + this.f7421c + ", textLayoutResultProvider=" + this.f7422d + ')';
    }
}
