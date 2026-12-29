package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: dG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC10592dG1 {

    /* renamed from: a */
    public static final /* synthetic */ EnumC10592dG1[] f43272a;

    static {
        EnumC10592dG1[] enumC10592dG1Arr = {new EnumC10592dG1("IGNORE_CASE", 0, 2), new EnumC10592dG1("MULTILINE", 1, 8), new EnumC10592dG1("LITERAL", 2, 16), new EnumC10592dG1("UNIX_LINES", 3, 1), new EnumC10592dG1("COMMENTS", 4, 4), new EnumC10592dG1("DOT_MATCHES_ALL", 5, 32), new EnumC10592dG1("CANON_EQ", 6, 128)};
        f43272a = enumC10592dG1Arr;
        LV1.m4405s(enumC10592dG1Arr);
    }

    public EnumC10592dG1(String str, int i, int i2) {
    }

    public static EnumC10592dG1 valueOf(String str) {
        return (EnumC10592dG1) Enum.valueOf(EnumC10592dG1.class, str);
    }

    public static EnumC10592dG1[] values() {
        return (EnumC10592dG1[]) f43272a.clone();
    }
}
