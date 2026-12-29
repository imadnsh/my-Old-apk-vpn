package p000;

/* renamed from: pc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C7901pc extends AbstractC9890Wy0 {

    /* renamed from: b */
    public Vd2 f54932b;

    /* renamed from: c */
    public V31 f54933c;

    /* renamed from: d */
    public C7969qc f54934d;

    /* renamed from: e */
    public long f54935e;

    @Override // p000.AbstractC9890Wy0, p000.InterfaceC12227nJ0
    /* renamed from: measure-3p2s80s */
    public final InterfaceC12420oX0 mo36419measure3p2s80s(InterfaceC12584pX0 interfaceC12584pX0, InterfaceC11440iX0 interfaceC11440iX0, long j) {
        long j2;
        AbstractC10837eo1 mo936P = interfaceC11440iX0.mo936P(j);
        if (interfaceC12584pX0.mo1144z()) {
            j2 = (mo936P.f44409a << 32) | (mo936P.f44410b & 4294967295L);
        } else {
            Vd2 vd2 = this.f54932b;
            if (vd2 == null) {
                j2 = (mo936P.f44409a << 32) | (mo936P.f44410b & 4294967295L);
                this.f54935e = j2;
            } else {
                long j3 = (mo936P.f44410b & 4294967295L) | (mo936P.f44409a << 32);
                Ud2 m7692a = vd2.m7692a(new C7820oc(this, j3, 0), new C7820oc(this, j3, 1));
                this.f54934d.getClass();
                j2 = ((C9024Gx0) m7692a.getValue()).f5379a;
                this.f54935e = ((C9024Gx0) m7692a.getValue()).f5379a;
            }
        }
        return interfaceC12584pX0.mo3059R((int) (j2 >> 32), (int) (4294967295L & j2), C13157t00.f57499a, new C7749nc(this, mo936P, j2));
    }

    @Override // p000.AbstractC11039g11
    public final void onReset() {
        super.onReset();
        this.f54935e = AbstractC6575fc.f45069a;
    }
}
