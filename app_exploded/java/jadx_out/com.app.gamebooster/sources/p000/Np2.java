package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Np2 {

    /* renamed from: a */
    public static final Np2 f10459a;

    /* renamed from: b */
    public static final /* synthetic */ Np2[] f10460b;

    static {
        Np2 np2 = new Np2("Visible", 0);
        f10459a = np2;
        f10460b = new Np2[]{np2, new Np2("Invisible", 1), new Np2("Gone", 2)};
    }

    public static Np2 valueOf(String str) {
        return (Np2) Enum.valueOf(Np2.class, str);
    }

    public static Np2[] values() {
        return (Np2[]) f10460b.clone();
    }
}
