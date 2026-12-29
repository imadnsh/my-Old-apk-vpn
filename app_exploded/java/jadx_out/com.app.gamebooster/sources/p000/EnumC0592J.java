package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: J */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC0592J {

    /* renamed from: a */
    public static final EnumC0592J f6789a;

    /* renamed from: b */
    public static final EnumC0592J f6790b;

    /* renamed from: c */
    public static final EnumC0592J f6791c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC0592J[] f6792d;

    static {
        EnumC0592J enumC0592J = new EnumC0592J("PROPERTY", 0);
        f6789a = enumC0592J;
        EnumC0592J enumC0592J2 = new EnumC0592J("BACKING_FIELD", 1);
        f6790b = enumC0592J2;
        EnumC0592J enumC0592J3 = new EnumC0592J("DELEGATE_FIELD", 2);
        f6791c = enumC0592J3;
        EnumC0592J[] enumC0592JArr = {enumC0592J, enumC0592J2, enumC0592J3};
        f6792d = enumC0592JArr;
        LV1.m4405s(enumC0592JArr);
    }

    public static EnumC0592J valueOf(String str) {
        return (EnumC0592J) Enum.valueOf(EnumC0592J.class, str);
    }

    public static EnumC0592J[] values() {
        return (EnumC0592J[]) f6792d.clone();
    }
}
