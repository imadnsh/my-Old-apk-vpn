package p000;

/* renamed from: Fh */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0373Fh extends AbstractC13263th0 {

    /* renamed from: q */
    public static volatile C0373Fh f4459q;

    /* renamed from: r */
    public static final ExecutorC0308Eh f4460r = new ExecutorC0308Eh(0);

    /* renamed from: p */
    public final C1290TP f4461p = new C1290TP();

    /* renamed from: e0 */
    public static C0373Fh m2337e0() {
        if (f4459q != null) {
            return f4459q;
        }
        synchronized (C0373Fh.class) {
            try {
                if (f4459q == null) {
                    f4459q = new C0373Fh();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4459q;
    }
}
