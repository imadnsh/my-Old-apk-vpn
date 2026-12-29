package p000;

/* renamed from: q02, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public abstract class AbstractC12670q02 implements InterfaceC12507p02 {

    /* renamed from: a */
    public final C6451dj f55249a = new C6451dj(0);

    /* renamed from: e */
    public final boolean m33464e(int i) {
        return (i & this.f55249a.get()) != 0;
    }

    /* renamed from: g */
    public final void m33465g(int i) {
        C6451dj c6451dj;
        int i2;
        do {
            c6451dj = this.f55249a;
            i2 = c6451dj.get();
            if ((i2 & i) != 0) {
                return;
            }
        } while (!c6451dj.compareAndSet(i2, i2 | i));
    }
}
