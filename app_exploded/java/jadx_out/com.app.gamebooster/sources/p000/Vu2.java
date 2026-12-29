package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Vu2 {

    /* renamed from: a */
    public static final Vu2 f16571a;

    /* renamed from: b */
    public static final Vu2 f16572b;

    /* renamed from: c */
    public static final Vu2 f16573c;

    /* renamed from: d */
    public static final Vu2 f16574d;

    /* renamed from: e */
    public static final Vu2 f16575e;

    /* renamed from: f */
    public static final Vu2 f16576f;

    /* renamed from: g */
    public static final /* synthetic */ Vu2[] f16577g;

    static {
        Vu2 vu2 = new Vu2("ENQUEUED", 0);
        f16571a = vu2;
        Vu2 vu22 = new Vu2("RUNNING", 1);
        f16572b = vu22;
        Vu2 vu23 = new Vu2("SUCCEEDED", 2);
        f16573c = vu23;
        Vu2 vu24 = new Vu2("FAILED", 3);
        f16574d = vu24;
        Vu2 vu25 = new Vu2("BLOCKED", 4);
        f16575e = vu25;
        Vu2 vu26 = new Vu2("CANCELLED", 5);
        f16576f = vu26;
        f16577g = new Vu2[]{vu2, vu22, vu23, vu24, vu25, vu26};
    }

    public static Vu2 valueOf(String str) {
        return (Vu2) Enum.valueOf(Vu2.class, str);
    }

    public static Vu2[] values() {
        return (Vu2[]) f16577g.clone();
    }

    /* renamed from: a */
    public final boolean m7782a() {
        return this == f16573c || this == f16574d || this == f16576f;
    }
}
