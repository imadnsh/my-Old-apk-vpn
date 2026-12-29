package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Yx1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC9997Yx1 {

    /* renamed from: b */
    public static final C13750wg1 f18925b;

    /* renamed from: c */
    public static final EnumC9997Yx1 f18926c;

    /* renamed from: d */
    public static final EnumC9997Yx1 f18927d;

    /* renamed from: e */
    public static final EnumC9997Yx1 f18928e;

    /* renamed from: f */
    public static final EnumC9997Yx1 f18929f;

    /* renamed from: g */
    public static final /* synthetic */ EnumC9997Yx1[] f18930g;

    /* renamed from: a */
    public final String f18931a;

    static {
        EnumC9997Yx1 enumC9997Yx1 = new EnumC9997Yx1("CLOSEST_SIDE", 0, "closest-side");
        f18926c = enumC9997Yx1;
        EnumC9997Yx1 enumC9997Yx12 = new EnumC9997Yx1("FARTHEST_SIDE", 1, "farthest-side");
        f18927d = enumC9997Yx12;
        EnumC9997Yx1 enumC9997Yx13 = new EnumC9997Yx1("CLOSEST_CORNER", 2, "closest-corner");
        f18928e = enumC9997Yx13;
        EnumC9997Yx1 enumC9997Yx14 = new EnumC9997Yx1("FARTHEST_CORNER", 3, "farthest-corner");
        f18929f = enumC9997Yx14;
        EnumC9997Yx1[] enumC9997Yx1Arr = {enumC9997Yx1, enumC9997Yx12, enumC9997Yx13, enumC9997Yx14};
        f18930g = enumC9997Yx1Arr;
        LV1.m4405s(enumC9997Yx1Arr);
        f18925b = new C13750wg1();
    }

    public EnumC9997Yx1(String str, int i, String str2) {
        this.f18931a = str2;
    }

    public static EnumC9997Yx1 valueOf(String str) {
        return (EnumC9997Yx1) Enum.valueOf(EnumC9997Yx1.class, str);
    }

    public static EnumC9997Yx1[] values() {
        return (EnumC9997Yx1[]) f18930g.clone();
    }
}
