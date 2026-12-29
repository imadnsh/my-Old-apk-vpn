package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Zv2 {

    /* renamed from: a */
    public static final Zv2 f19704a;

    /* renamed from: b */
    public static final Zv2 f19705b;

    /* renamed from: c */
    public static final Zv2 f19706c;

    /* renamed from: d */
    public static final /* synthetic */ Zv2[] f19707d;

    static {
        Zv2 zv2 = new Zv2("INHERIT", 0);
        f19704a = zv2;
        Zv2 zv22 = new Zv2("LTR", 1);
        f19705b = zv22;
        Zv2 zv23 = new Zv2("RTL", 2);
        f19706c = zv23;
        f19707d = new Zv2[]{zv2, zv22, zv23};
    }

    public static Zv2 valueOf(String str) {
        return (Zv2) Enum.valueOf(Zv2.class, str);
    }

    public static Zv2[] values() {
        return (Zv2[]) f19707d.clone();
    }
}
