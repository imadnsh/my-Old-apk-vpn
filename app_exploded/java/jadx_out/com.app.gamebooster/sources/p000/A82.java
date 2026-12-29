package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A82 {

    /* renamed from: a */
    public static final A82 f85a;

    /* renamed from: b */
    public static final /* synthetic */ A82[] f86b;

    /* JADX INFO: Fake field, exist only in values array */
    A82 EF0;

    static {
        A82 a82 = new A82("Filled", 0);
        A82 a822 = new A82("Outlined", 1);
        f85a = a822;
        f86b = new A82[]{a82, a822};
    }

    public static A82 valueOf(String str) {
        return (A82) Enum.valueOf(A82.class, str);
    }

    public static A82[] values() {
        return (A82[]) f86b.clone();
    }
}
