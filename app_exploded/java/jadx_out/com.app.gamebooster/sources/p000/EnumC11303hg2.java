package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: hg2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11303hg2 {

    /* renamed from: a */
    public static final EnumC11303hg2 f46466a;

    /* renamed from: b */
    public static final EnumC11303hg2 f46467b;

    /* renamed from: c */
    public static final EnumC11303hg2 f46468c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC11303hg2[] f46469d;

    static {
        EnumC11303hg2 enumC11303hg2 = new EnumC11303hg2("FLEXIBLE_LOWER", 0);
        f46466a = enumC11303hg2;
        EnumC11303hg2 enumC11303hg22 = new EnumC11303hg2("FLEXIBLE_UPPER", 1);
        f46467b = enumC11303hg22;
        EnumC11303hg2 enumC11303hg23 = new EnumC11303hg2("INFLEXIBLE", 2);
        f46468c = enumC11303hg23;
        EnumC11303hg2[] enumC11303hg2Arr = {enumC11303hg2, enumC11303hg22, enumC11303hg23};
        f46469d = enumC11303hg2Arr;
        LV1.m4405s(enumC11303hg2Arr);
    }

    public static EnumC11303hg2 valueOf(String str) {
        return (EnumC11303hg2) Enum.valueOf(EnumC11303hg2.class, str);
    }

    public static EnumC11303hg2[] values() {
        return (EnumC11303hg2[]) f46469d.clone();
    }
}
