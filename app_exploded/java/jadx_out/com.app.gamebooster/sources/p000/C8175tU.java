package p000;

/* renamed from: tU */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8175tU implements InterfaceC12024m32 {

    /* renamed from: a */
    public final C8364wN f57752a;

    /* renamed from: b */
    public final C6773ig f57753b;

    /* renamed from: c */
    public final V20 f57754c;

    /* renamed from: d */
    public final X81 f57755d;

    /* renamed from: e */
    public final C7538kU f57756e;

    /* renamed from: f */
    public final C7538kU f57757f;

    /* renamed from: g */
    public final Object f57758g;

    public C8175tU(C8364wN c8364wN, C14269zr0 c14269zr0) {
        C6773ig c6773ig = c14269zr0.f62077n;
        C8097sN c8097sN = c14269zr0.f62071h;
        X81 x81 = c14269zr0.f62072i;
        C7538kU c7538kU = c14269zr0.f62074k;
        C7538kU c7538kU2 = c14269zr0.f62083t;
        AbstractC10379bz0.m10865q(c6773ig, "poolFactory");
        AbstractC10379bz0.m10865q(c8097sN, "executorSupplier");
        AbstractC10379bz0.m10865q(x81, "imageCacheStatsTracker");
        AbstractC10379bz0.m10865q(c7538kU, "mainDiskCacheConfig");
        AbstractC10379bz0.m10865q(c7538kU2, "smallImageDiskCacheConfig");
        this.f57752a = c8364wN;
        this.f57753b = c6773ig;
        this.f57754c = c8097sN;
        this.f57755d = x81;
        this.f57756e = c7538kU;
        this.f57757f = c7538kU2;
        this.f57758g = AbstractC13019s81.m34079V(OM0.f10861a, new C7961qU(this, 0));
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.InterfaceC12024m32
    public final Object get() {
        return (C8104sU) this.f57758g.getValue();
    }
}
