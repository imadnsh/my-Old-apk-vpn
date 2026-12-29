package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Dd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC0240Dd {

    /* renamed from: a */
    public static final EnumC0240Dd f2791a;

    /* renamed from: b */
    public static final EnumC0240Dd f2792b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC0240Dd[] f2793c;

    static {
        EnumC0240Dd enumC0240Dd = new EnumC0240Dd("CALL_BY_NAME", 0);
        f2791a = enumC0240Dd;
        EnumC0240Dd enumC0240Dd2 = new EnumC0240Dd("POSITIONAL_CALL", 1);
        f2792b = enumC0240Dd2;
        EnumC0240Dd[] enumC0240DdArr = {enumC0240Dd, enumC0240Dd2};
        f2793c = enumC0240DdArr;
        LV1.m4405s(enumC0240DdArr);
    }

    public static EnumC0240Dd valueOf(String str) {
        return (EnumC0240Dd) Enum.valueOf(EnumC0240Dd.class, str);
    }

    public static EnumC0240Dd[] values() {
        return (EnumC0240Dd[]) f2793c.clone();
    }
}
