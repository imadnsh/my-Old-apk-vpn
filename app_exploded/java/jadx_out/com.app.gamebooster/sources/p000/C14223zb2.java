package p000;

/* renamed from: zb2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C14223zb2 implements InterfaceC13899xb2 {

    /* renamed from: a */
    public final boolean f61894a;

    /* renamed from: b */
    public final C9433Ol1 f61895b;

    /* renamed from: c */
    public final C9433Ol1 f61896c;

    /* renamed from: d */
    public final C9271Ll1 f61897d;

    /* renamed from: e */
    public final C9271Ll1 f61898e;

    public C14223zb2(int i, int i2, boolean z) {
        if (i < 0 || i >= 24) {
            throw new IllegalArgumentException("initialHour should in [0..23] range");
        }
        if (i2 < 0 || i2 >= 60) {
            throw new IllegalArgumentException("initialMinute should be in [0..59] range");
        }
        this.f61894a = z;
        this.f61895b = AbstractC11621je0.m31648I(new C13736wb2(0));
        this.f61896c = AbstractC11621je0.m31648I(Boolean.valueOf(i >= 12));
        this.f61897d = new C9271Ll1(i % 12);
        this.f61898e = new C9271Ll1(i2);
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: a */
    public final void mo2092a(boolean z) {
        this.f61896c.setValue(Boolean.valueOf(z));
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: b */
    public final void mo2093b(int i) {
        this.f61895b.setValue(new C13736wb2(i));
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: c */
    public final int mo2094c() {
        return ((C13736wb2) this.f61895b.getValue()).f59812a;
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: d */
    public final void mo2095d(int i) {
        mo2092a(i >= 12);
        this.f61897d.m4511i(i % 12);
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: e */
    public final void mo2096e(int i) {
        this.f61898e.m4511i(i);
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: f */
    public final int mo2097f() {
        return this.f61898e.m4510h();
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: g */
    public final boolean mo2098g() {
        return this.f61894a;
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: h */
    public final int mo2099h() {
        return this.f61897d.m4510h() + (mo2100i() ? 12 : 0);
    }

    @Override // p000.InterfaceC13899xb2
    /* renamed from: i */
    public final boolean mo2100i() {
        return ((Boolean) this.f61896c.getValue()).booleanValue();
    }
}
