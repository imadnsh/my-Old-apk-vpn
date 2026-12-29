package p000;

/* renamed from: lf2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C11952lf2 implements InterfaceC1758aY {

    /* renamed from: a */
    public final int f51702a;

    /* renamed from: b */
    public final int f51703b;

    /* renamed from: c */
    public final InterfaceC0905NY f51704c;

    public C11952lf2(int i, InterfaceC0905NY interfaceC0905NY, int i2) {
        this(i, 0, (i2 & 4) != 0 ? AbstractC1037PY.f11647a : interfaceC0905NY);
    }

    @Override // p000.InterfaceC6771id
    /* renamed from: a */
    public final InterfaceC12136mm2 mo4748a(InterfaceC12115mf2 interfaceC12115mf2) {
        return new C8661Ad1(this.f51702a, this.f51703b, this.f51704c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C11952lf2) {
            C11952lf2 c11952lf2 = (C11952lf2) obj;
            if (c11952lf2.f51702a == this.f51702a && c11952lf2.f51703b == this.f51703b && AbstractC10379bz0.m10859k(c11952lf2.f51704c, this.f51704c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f51704c.hashCode() + (this.f51702a * 31)) * 31) + this.f51703b;
    }

    @Override // p000.InterfaceC1758aY, p000.InterfaceC6771id
    /* renamed from: a */
    public final InterfaceC12465om2 mo4748a(InterfaceC12115mf2 interfaceC12115mf2) {
        return new C8661Ad1(this.f51702a, this.f51703b, this.f51704c);
    }

    public C11952lf2(int i, int i2, InterfaceC0905NY interfaceC0905NY) {
        this.f51702a = i;
        this.f51703b = i2;
        this.f51704c = interfaceC0905NY;
    }
}
