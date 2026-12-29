package p000;

/* renamed from: t20, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C13163t20 extends AbstractRunnableC13326u20 {

    /* renamed from: c */
    public final Runnable f57520c;

    public C13163t20(long j, Runnable runnable) {
        super(j);
        this.f57520c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f57520c.run();
    }

    @Override // p000.AbstractRunnableC13326u20
    public final String toString() {
        return super.toString() + this.f57520c;
    }
}
