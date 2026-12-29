package p000;

/* renamed from: a10, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C10059a10 implements JH1 {

    /* renamed from: a */
    public final boolean f19768a;

    /* renamed from: b */
    public final boolean f19769b;

    /* renamed from: c */
    public final JH1 f19770c;

    /* renamed from: d */
    public final Z00 f19771d;

    /* renamed from: e */
    public final KF0 f19772e;

    /* renamed from: f */
    public int f19773f;

    /* renamed from: g */
    public boolean f19774g;

    public C10059a10(JH1 jh1, boolean z, boolean z2, KF0 kf0, Z00 z00) {
        H02.m2941p(jh1, "Argument must not be null");
        this.f19770c = jh1;
        this.f19768a = z;
        this.f19769b = z2;
        this.f19772e = kf0;
        H02.m2941p(z00, "Argument must not be null");
        this.f19771d = z00;
    }

    @Override // p000.JH1
    /* renamed from: a */
    public final Class mo1510a() {
        return this.f19770c.mo1510a();
    }

    /* renamed from: b */
    public final synchronized void m9111b() {
        if (this.f19774g) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f19773f++;
    }

    /* renamed from: c */
    public final void m9112c() {
        boolean z;
        synchronized (this) {
            int i = this.f19773f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f19773f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            ((S00) this.f19771d).m6563e(this.f19772e, this);
        }
    }

    @Override // p000.JH1
    public final Object get() {
        return this.f19770c.get();
    }

    @Override // p000.JH1
    public final int getSize() {
        return this.f19770c.getSize();
    }

    @Override // p000.JH1
    public final synchronized void recycle() {
        if (this.f19773f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.f19774g) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.f19774g = true;
        if (this.f19769b) {
            this.f19770c.recycle();
        }
    }

    public final synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.f19768a + ", listener=" + this.f19771d + ", key=" + this.f19772e + ", acquired=" + this.f19773f + ", isRecycled=" + this.f19774g + ", resource=" + this.f19770c + '}';
    }
}
