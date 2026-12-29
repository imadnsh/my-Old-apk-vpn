package p000;

/* renamed from: a00, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10056a00 implements InterfaceC1693ZZ {

    /* renamed from: a */
    public final int f19749a;

    /* renamed from: b */
    public int f19750b = -1;

    /* renamed from: c */
    public int f19751c = -1;

    public C10056a00(int i) {
        this.f19749a = i;
    }

    @Override // p000.InterfaceC1693ZZ
    /* renamed from: c */
    public final boolean mo3353c(CharSequence charSequence, int i, int i2, C11306hh2 c11306hh2) {
        int i3 = this.f19749a;
        if (i > i3 || i3 >= i2) {
            return i2 <= i3;
        }
        this.f19750b = i;
        this.f19751c = i2;
        return false;
    }

    @Override // p000.InterfaceC1693ZZ
    public final Object getResult() {
        return this;
    }
}
