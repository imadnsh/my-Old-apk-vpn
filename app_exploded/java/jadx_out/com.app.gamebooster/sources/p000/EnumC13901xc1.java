package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xc1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC13901xc1 {

    /* renamed from: a */
    public static final EnumC13901xc1 f60467a;

    /* renamed from: b */
    public static final EnumC13901xc1 f60468b;

    /* renamed from: c */
    public static final EnumC13901xc1 f60469c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC13901xc1[] f60470d;

    static {
        EnumC13901xc1 enumC13901xc1 = new EnumC13901xc1("FORCE_FLEXIBILITY", 0);
        f60467a = enumC13901xc1;
        EnumC13901xc1 enumC13901xc12 = new EnumC13901xc1("NULLABLE", 1);
        f60468b = enumC13901xc12;
        EnumC13901xc1 enumC13901xc13 = new EnumC13901xc1("NOT_NULL", 2);
        f60469c = enumC13901xc13;
        EnumC13901xc1[] enumC13901xc1Arr = {enumC13901xc1, enumC13901xc12, enumC13901xc13};
        f60470d = enumC13901xc1Arr;
        LV1.m4405s(enumC13901xc1Arr);
    }

    public static EnumC13901xc1 valueOf(String str) {
        return (EnumC13901xc1) Enum.valueOf(EnumC13901xc1.class, str);
    }

    public static EnumC13901xc1[] values() {
        return (EnumC13901xc1[]) f60470d.clone();
    }
}
