package p000;

/* renamed from: w9 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C8350w9 {

    /* renamed from: b */
    public static final C8350w9 f59553b = new C8350w9();

    /* renamed from: c */
    public static final int f59554c;

    /* renamed from: d */
    public static final int f59555d;

    /* renamed from: a */
    public final ExecutorC8284v9 f59556a = new ExecutorC8284v9(0);

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f59554c = availableProcessors + 1;
        f59555d = (availableProcessors * 2) + 1;
    }
}
