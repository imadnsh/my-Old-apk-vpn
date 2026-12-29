package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jI */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7461jI {

    /* renamed from: a */
    public static final EnumC7461jI f49908a;

    /* renamed from: b */
    public static final EnumC7461jI f49909b;

    /* renamed from: c */
    public static final EnumC7461jI f49910c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC7461jI[] f49911d;

    static {
        EnumC7461jI enumC7461jI = new EnumC7461jI("None", 0);
        f49908a = enumC7461jI;
        EnumC7461jI enumC7461jI2 = new EnumC7461jI("Cancelled", 1);
        f49909b = enumC7461jI2;
        EnumC7461jI enumC7461jI3 = new EnumC7461jI("Redirected", 2);
        f49910c = enumC7461jI3;
        EnumC7461jI[] enumC7461jIArr = {enumC7461jI, enumC7461jI2, enumC7461jI3, new EnumC7461jI("RedirectCancelled", 3)};
        f49911d = enumC7461jIArr;
        LV1.m4405s(enumC7461jIArr);
    }

    public static EnumC7461jI valueOf(String str) {
        return (EnumC7461jI) Enum.valueOf(EnumC7461jI.class, str);
    }

    public static EnumC7461jI[] values() {
        return (EnumC7461jI[]) f49911d.clone();
    }
}
