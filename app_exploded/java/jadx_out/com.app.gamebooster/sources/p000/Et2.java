package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class Et2 {

    /* renamed from: a */
    public final Qt2 f3792a;

    /* renamed from: b */
    public C9670Sw0[] f3793b;

    public Et2() {
        this(new Qt2((Qt2) null));
    }

    /* renamed from: a */
    public final void m2022a() {
        C9670Sw0[] c9670Sw0Arr = this.f3793b;
        if (c9670Sw0Arr != null) {
            C9670Sw0 c9670Sw0 = c9670Sw0Arr[0];
            C9670Sw0 c9670Sw02 = c9670Sw0Arr[1];
            Qt2 qt2 = this.f3792a;
            if (c9670Sw02 == null) {
                c9670Sw02 = qt2.f12764a.mo2445g(2);
            }
            if (c9670Sw0 == null) {
                c9670Sw0 = qt2.f12764a.mo2445g(1);
            }
            mo357g(C9670Sw0.m6811a(c9670Sw0, c9670Sw02));
            C9670Sw0 c9670Sw03 = this.f3793b[Nt2.m5059f(16)];
            if (c9670Sw03 != null) {
                mo356f(c9670Sw03);
            }
            C9670Sw0 c9670Sw04 = this.f3793b[Nt2.m5059f(32)];
            if (c9670Sw04 != null) {
                mo354d(c9670Sw04);
            }
            C9670Sw0 c9670Sw05 = this.f3793b[Nt2.m5059f(64)];
            if (c9670Sw05 != null) {
                mo358h(c9670Sw05);
            }
        }
    }

    /* renamed from: b */
    public abstract Qt2 mo353b();

    /* renamed from: c */
    public void mo920c(int i, C9670Sw0 c9670Sw0) {
        if (this.f3793b == null) {
            this.f3793b = new C9670Sw0[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.f3793b[Nt2.m5059f(i2)] = c9670Sw0;
            }
        }
    }

    /* renamed from: d */
    public void mo354d(C9670Sw0 c9670Sw0) {
    }

    /* renamed from: e */
    public abstract void mo355e(C9670Sw0 c9670Sw0);

    /* renamed from: f */
    public void mo356f(C9670Sw0 c9670Sw0) {
    }

    /* renamed from: g */
    public abstract void mo357g(C9670Sw0 c9670Sw0);

    /* renamed from: h */
    public void mo358h(C9670Sw0 c9670Sw0) {
    }

    public Et2(Qt2 qt2) {
        this.f3792a = qt2;
    }
}
