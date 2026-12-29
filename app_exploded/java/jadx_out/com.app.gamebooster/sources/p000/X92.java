package p000;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class X92 {

    /* renamed from: a */
    public static final ThreadLocal f17489a = new ThreadLocal();

    /* renamed from: a */
    public static AbstractC13815x20 m8152a() {
        ThreadLocal threadLocal = f17489a;
        AbstractC13815x20 abstractC13815x20 = (AbstractC13815x20) threadLocal.get();
        if (abstractC13815x20 != null) {
            return abstractC13815x20;
        }
        C1709Zo c1709Zo = new C1709Zo(Thread.currentThread());
        threadLocal.set(c1709Zo);
        return c1709Zo;
    }
}
