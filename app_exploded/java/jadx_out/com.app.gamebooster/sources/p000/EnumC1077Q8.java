package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Q8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1077Q8 {

    /* renamed from: a */
    public static final EnumC1077Q8 f12259a;

    /* renamed from: b */
    public static final EnumC1077Q8 f12260b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC1077Q8[] f12261c;

    static {
        EnumC1077Q8 enumC1077Q8 = new EnumC1077Q8("SHOW_ORIGINAL", 0);
        f12259a = enumC1077Q8;
        EnumC1077Q8 enumC1077Q82 = new EnumC1077Q8("SHOW_TRANSLATED", 1);
        f12260b = enumC1077Q82;
        EnumC1077Q8[] enumC1077Q8Arr = {enumC1077Q8, enumC1077Q82};
        f12261c = enumC1077Q8Arr;
        LV1.m4405s(enumC1077Q8Arr);
    }

    public static EnumC1077Q8 valueOf(String str) {
        return (EnumC1077Q8) Enum.valueOf(EnumC1077Q8.class, str);
    }

    public static EnumC1077Q8[] values() {
        return (EnumC1077Q8[]) f12261c.clone();
    }
}
