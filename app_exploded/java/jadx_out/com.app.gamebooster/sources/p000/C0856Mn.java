package p000;

/* renamed from: Mn */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0856Mn implements VO1 {

    /* renamed from: a */
    public final InterfaceC0988On f9628a;

    /* renamed from: b */
    public final long f9629b;

    /* renamed from: c */
    public final long f9630c;

    /* renamed from: d */
    public final long f9631d;

    /* renamed from: e */
    public final long f9632e;

    /* renamed from: f */
    public final long f9633f;

    public C0856Mn(InterfaceC0988On interfaceC0988On, long j, long j2, long j3, long j4, long j5) {
        this.f9628a = interfaceC0988On;
        this.f9629b = j;
        this.f9630c = j2;
        this.f9631d = j3;
        this.f9632e = j4;
        this.f9633f = j5;
    }

    @Override // p000.VO1
    /* renamed from: d */
    public final UO1 mo383d(long j) {
        XO1 xo1 = new XO1(j, C0921Nn.m5031a(this.f9628a.mo5377b(j), 0L, this.f9630c, this.f9631d, this.f9632e, this.f9633f));
        return new UO1(xo1, xo1);
    }

    @Override // p000.VO1
    /* renamed from: g */
    public final boolean mo384g() {
        return true;
    }

    @Override // p000.VO1
    /* renamed from: k */
    public final long mo385k() {
        return this.f9629b;
    }
}
