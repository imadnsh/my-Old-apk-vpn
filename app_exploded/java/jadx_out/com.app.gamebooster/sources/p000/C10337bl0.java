package p000;

/* renamed from: bl0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C10337bl0 implements InterfaceC11901lJ0 {

    /* renamed from: a */
    public final C10735e82 f22019a;

    /* renamed from: b */
    public final int f22020b;

    /* renamed from: c */
    public final Md2 f22021c;

    /* renamed from: d */
    public final InterfaceC13254te0 f22022d;

    public C10337bl0(C10735e82 c10735e82, int i, Md2 md2, InterfaceC13254te0 interfaceC13254te0) {
        this.f22019a = c10735e82;
        this.f22020b = i;
        this.f22021c = md2;
        this.f22022d = interfaceC13254te0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10337bl0)) {
            return false;
        }
        C10337bl0 c10337bl0 = (C10337bl0) obj;
        return AbstractC10379bz0.m10859k(this.f22019a, c10337bl0.f22019a) && this.f22020b == c10337bl0.f22020b && AbstractC10379bz0.m10859k(this.f22021c, c10337bl0.f22021c) && AbstractC10379bz0.m10859k(this.f22022d, c10337bl0.f22022d);
    }

    public final int hashCode() {
        return this.f22022d.hashCode() + ((this.f22021c.hashCode() + GD0.m2519a(this.f22020b, this.f22019a.hashCode() * 31, 31)) * 31);
    }

    @Override // p000.InterfaceC11901lJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36436measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        long j2;
        if (interfaceC11440iX0.mo935N(C7945qE.m33512g(j)) < C7945qE.m33513h(j)) {
            j2 = j;
        } else {
            j2 = j;
            j = C7945qE.m33506a(j2, 0, Integer.MAX_VALUE, 0, 0, 13);
        }
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        int min = Math.min(mo936P.f44409a, C7945qE.m33513h(j2));
        return interfaceC12584pX0.mo3059R(min, mo936P.f44410b, C13157t00.f57499a, new C7889pR(min, 1, this, interfaceC12584pX0, mo936P));
    }

    public final String toString() {
        return "HorizontalScrollLayoutModifier(scrollerPosition=" + this.f22019a + ", cursorOffset=" + this.f22020b + ", transformedText=" + this.f22021c + ", textLayoutResultProvider=" + this.f22022d + ')';
    }
}
