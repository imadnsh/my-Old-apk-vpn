package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Cd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC0174Cd {

    /* renamed from: c */
    public static final EnumC0174Cd f2093c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC0174Cd[] f2094d;

    /* renamed from: a */
    public final boolean f2095a;

    /* renamed from: b */
    public final boolean f2096b;

    static {
        EnumC0174Cd enumC0174Cd = new EnumC0174Cd("NO_ARGUMENTS", 0, 3);
        f2093c = enumC0174Cd;
        EnumC0174Cd[] enumC0174CdArr = {enumC0174Cd, new EnumC0174Cd("UNLESS_EMPTY", 1, 2), new EnumC0174Cd("ALWAYS_PARENTHESIZED", 2, true, true)};
        f2094d = enumC0174CdArr;
        LV1.m4405s(enumC0174CdArr);
    }

    public /* synthetic */ EnumC0174Cd(String str, int i, int i2) {
        this(str, i, (i2 & 1) == 0, false);
    }

    public static EnumC0174Cd valueOf(String str) {
        return (EnumC0174Cd) Enum.valueOf(EnumC0174Cd.class, str);
    }

    public static EnumC0174Cd[] values() {
        return (EnumC0174Cd[]) f2094d.clone();
    }

    public EnumC0174Cd(String str, int i, boolean z, boolean z2) {
        this.f2095a = z;
        this.f2096b = z2;
    }
}
