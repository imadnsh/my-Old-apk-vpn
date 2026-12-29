package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kc2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC11780kc2 {

    /* renamed from: a */
    public static final EnumC11780kc2 f51024a;

    /* renamed from: b */
    public static final EnumC11780kc2 f51025b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC11780kc2[] f51026c;

    static {
        EnumC11780kc2 enumC11780kc2 = new EnumC11780kc2("On", 0);
        f51024a = enumC11780kc2;
        EnumC11780kc2 enumC11780kc22 = new EnumC11780kc2("Off", 1);
        f51025b = enumC11780kc22;
        EnumC11780kc2[] enumC11780kc2Arr = {enumC11780kc2, enumC11780kc22, new EnumC11780kc2("Indeterminate", 2)};
        f51026c = enumC11780kc2Arr;
        LV1.m4405s(enumC11780kc2Arr);
    }

    public static EnumC11780kc2 valueOf(String str) {
        return (EnumC11780kc2) Enum.valueOf(EnumC11780kc2.class, str);
    }

    public static EnumC11780kc2[] values() {
        return (EnumC11780kc2[]) f51026c.clone();
    }
}
