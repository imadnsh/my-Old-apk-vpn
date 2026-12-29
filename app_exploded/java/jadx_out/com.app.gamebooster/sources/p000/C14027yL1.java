package p000;

/* renamed from: yL1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C14027yL1 implements PN0, AutoCloseable {

    /* renamed from: a */
    public final String f61045a;

    /* renamed from: b */
    public final C13865xL1 f61046b;

    /* renamed from: c */
    public boolean f61047c;

    public C14027yL1(String str, C13865xL1 c13865xL1) {
        this.f61045a = str;
        this.f61046b = c13865xL1;
    }

    /* renamed from: c */
    public final void m36066c(HN0 hn0, EL1 el1) {
        AbstractC10379bz0.m10865q(el1, "registry");
        AbstractC10379bz0.m10865q(hn0, "lifecycle");
        if (this.f61047c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f61047c = true;
        hn0.mo3078a(this);
        el1.m1859c(this.f61045a, (C1600YA) this.f61046b.f60298a.f56942f);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }

    @Override // p000.PN0
    public final void onStateChanged(XN0 xn0, EN0 en0) {
        if (en0 == EN0.ON_DESTROY) {
            this.f61047c = false;
            xn0.getLifecycle().mo3079b(this);
        }
    }
}
