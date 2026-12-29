package p000;

/* renamed from: AP */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0027AP extends AbstractC11745kM1 {

    /* renamed from: c */
    public static final C0027AP f211c;

    static {
        int i = C62.f1597c;
        int i2 = C62.f1598d;
        long j = C62.f1599e;
        String str = C62.f1595a;
        C0027AP c0027ap = new C0027AP();
        c0027ap.f50789b = new ExecutorC1153RG(i, i2, str, j);
        f211c = c0027ap;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // p000.AbstractC0685KG
    public final String toString() {
        return "Dispatchers.Default";
    }
}
