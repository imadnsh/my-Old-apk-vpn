package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z51 {

    /* renamed from: a */
    public static final Z51 f18989a;

    /* renamed from: b */
    public static final Z51 f18990b;

    /* renamed from: c */
    public static final Z51 f18991c;

    /* renamed from: d */
    public static final /* synthetic */ Z51[] f18992d;

    static {
        Z51 z51 = new Z51("PARENT", 0);
        f18989a = z51;
        Z51 z512 = new Z51("LEAF", 1);
        f18990b = z512;
        Z51 z513 = new Z51("NONE", 2);
        f18991c = z513;
        Z51[] z51Arr = {z51, z512, z513};
        f18992d = z51Arr;
        LV1.m4405s(z51Arr);
    }

    public static Z51 valueOf(String str) {
        return (Z51) Enum.valueOf(Z51.class, str);
    }

    public static Z51[] values() {
        return (Z51[]) f18992d.clone();
    }
}
