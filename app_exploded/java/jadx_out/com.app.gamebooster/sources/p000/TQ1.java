package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TQ1 implements Runnable {

    /* renamed from: a */
    public final ZN0 f14700a;

    /* renamed from: b */
    public final EN0 f14701b;

    /* renamed from: c */
    public boolean f14702c;

    public TQ1(ZN0 zn0, EN0 en0) {
        AbstractC10379bz0.m10865q(zn0, "registry");
        AbstractC10379bz0.m10865q(en0, "event");
        this.f14700a = zn0;
        this.f14701b = en0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f14702c) {
            return;
        }
        this.f14700a.m8953e(this.f14701b);
        this.f14702c = true;
    }
}
