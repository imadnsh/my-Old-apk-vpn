package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class JL0 implements InterfaceC10548d02 {

    /* renamed from: a */
    public final int f7057a;

    /* renamed from: b */
    public final int f7058b;

    /* renamed from: c */
    public final C9433Ol1 f7059c;

    /* renamed from: d */
    public int f7060d;

    public JL0(int i, int i2, int i3) {
        this.f7057a = i2;
        this.f7058b = i3;
        int i4 = (i / i2) * i2;
        this.f7059c = new C9433Ol1(C10987fk0.m29598w0(Math.max(i4 - i3, 0), i4 + i2 + i3), U81.f15242l);
        this.f7060d = i;
    }

    /* renamed from: b */
    public final void m3787b(int i) {
        if (i != this.f7060d) {
            this.f7060d = i;
            int i2 = this.f7057a;
            int i3 = (i / i2) * i2;
            int i4 = this.f7058b;
            this.f7059c.setValue(C10987fk0.m29598w0(Math.max(i3 - i4, 0), i3 + i2 + i4));
        }
    }

    @Override // p000.InterfaceC10548d02
    public final Object getValue() {
        return (C8754Bx0) this.f7059c.getValue();
    }
}
