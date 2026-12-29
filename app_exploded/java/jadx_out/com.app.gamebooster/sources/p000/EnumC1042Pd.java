package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Pd */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1042Pd {

    /* renamed from: b */
    public static final EnumC1042Pd f11710b;

    /* renamed from: c */
    public static final EnumC1042Pd f11711c;

    /* renamed from: d */
    public static final EnumC1042Pd f11712d;

    /* renamed from: e */
    public static final EnumC1042Pd f11713e;

    /* renamed from: f */
    public static final EnumC1042Pd f11714f;

    /* renamed from: g */
    public static final EnumC1042Pd f11715g;

    /* renamed from: h */
    public static final EnumC1042Pd f11716h;

    /* renamed from: i */
    public static final EnumC1042Pd f11717i;

    /* renamed from: j */
    public static final EnumC1042Pd f11718j;

    /* renamed from: k */
    public static final /* synthetic */ EnumC1042Pd[] f11719k;

    /* renamed from: a */
    public final String f11720a;

    static {
        EnumC1042Pd enumC1042Pd = new EnumC1042Pd("ALL", 0, null);
        EnumC1042Pd enumC1042Pd2 = new EnumC1042Pd("FIELD", 1, null);
        f11710b = enumC1042Pd2;
        EnumC1042Pd enumC1042Pd3 = new EnumC1042Pd("FILE", 2, null);
        f11711c = enumC1042Pd3;
        EnumC1042Pd enumC1042Pd4 = new EnumC1042Pd("PROPERTY", 3, null);
        f11712d = enumC1042Pd4;
        EnumC1042Pd enumC1042Pd5 = new EnumC1042Pd("PROPERTY_GETTER", 4, "get");
        f11713e = enumC1042Pd5;
        EnumC1042Pd enumC1042Pd6 = new EnumC1042Pd("PROPERTY_SETTER", 5, "set");
        f11714f = enumC1042Pd6;
        EnumC1042Pd enumC1042Pd7 = new EnumC1042Pd("RECEIVER", 6, null);
        f11715g = enumC1042Pd7;
        EnumC1042Pd enumC1042Pd8 = new EnumC1042Pd("CONSTRUCTOR_PARAMETER", 7, "param");
        f11716h = enumC1042Pd8;
        EnumC1042Pd enumC1042Pd9 = new EnumC1042Pd("SETTER_PARAMETER", 8, "setparam");
        f11717i = enumC1042Pd9;
        EnumC1042Pd enumC1042Pd10 = new EnumC1042Pd("PROPERTY_DELEGATE_FIELD", 9, "delegate");
        f11718j = enumC1042Pd10;
        EnumC1042Pd[] enumC1042PdArr = {enumC1042Pd, enumC1042Pd2, enumC1042Pd3, enumC1042Pd4, enumC1042Pd5, enumC1042Pd6, enumC1042Pd7, enumC1042Pd8, enumC1042Pd9, enumC1042Pd10};
        f11719k = enumC1042PdArr;
        LV1.m4405s(enumC1042PdArr);
    }

    public EnumC1042Pd(String str, int i, String str2) {
        this.f11720a = str2 == null ? AbstractC0492HP.m3116T(name()) : str2;
    }

    public static EnumC1042Pd valueOf(String str) {
        return (EnumC1042Pd) Enum.valueOf(EnumC1042Pd.class, str);
    }

    public static EnumC1042Pd[] values() {
        return (EnumC1042Pd[]) f11719k.clone();
    }
}
