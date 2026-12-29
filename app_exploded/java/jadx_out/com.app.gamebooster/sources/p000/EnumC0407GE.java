package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: GE */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC0407GE {

    /* renamed from: a */
    public static final EnumC0407GE f4856a;

    /* renamed from: b */
    public static final EnumC0407GE f4857b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC0407GE[] f4858c;

    static {
        EnumC0407GE enumC0407GE = new EnumC0407GE("VIEW_APPEAR", 0);
        f4856a = enumC0407GE;
        EnumC0407GE enumC0407GE2 = new EnumC0407GE("VIEW_DISAPPEAR", 1);
        f4857b = enumC0407GE2;
        EnumC0407GE[] enumC0407GEArr = {enumC0407GE, enumC0407GE2};
        f4858c = enumC0407GEArr;
        LV1.m4405s(enumC0407GEArr);
    }

    public static EnumC0407GE valueOf(String str) {
        return (EnumC0407GE) Enum.valueOf(EnumC0407GE.class, str);
    }

    public static EnumC0407GE[] values() {
        return (EnumC0407GE[]) f4858c.clone();
    }
}
