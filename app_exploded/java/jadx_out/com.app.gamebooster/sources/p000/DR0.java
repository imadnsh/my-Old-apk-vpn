package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class DR0 implements JH1, F50 {

    /* renamed from: e */
    public static final C7473jU f2668e = AbstractC10075a61.m9133D0(20, new Z81(27));

    /* renamed from: a */
    public final C12996s02 f2669a = new C12996s02();

    /* renamed from: b */
    public JH1 f2670b;

    /* renamed from: c */
    public boolean f2671c;

    /* renamed from: d */
    public boolean f2672d;

    @Override // p000.JH1
    /* renamed from: a */
    public final Class mo1510a() {
        return this.f2670b.mo1510a();
    }

    @Override // p000.F50
    /* renamed from: b */
    public final C12996s02 mo1511b() {
        return this.f2669a;
    }

    /* renamed from: c */
    public final synchronized void m1512c() {
        this.f2669a.m34045a();
        if (!this.f2671c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.f2671c = false;
        if (this.f2672d) {
            recycle();
        }
    }

    @Override // p000.JH1
    public final Object get() {
        return this.f2670b.get();
    }

    @Override // p000.JH1
    public final int getSize() {
        return this.f2670b.getSize();
    }

    @Override // p000.JH1
    public final synchronized void recycle() {
        this.f2669a.m34045a();
        this.f2672d = true;
        if (!this.f2671c) {
            this.f2670b.recycle();
            this.f2670b = null;
            f2668e.mo3939a(this);
        }
    }
}
