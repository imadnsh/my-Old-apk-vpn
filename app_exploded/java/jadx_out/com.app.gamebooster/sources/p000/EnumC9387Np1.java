package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Np1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC9387Np1 {

    /* renamed from: a */
    public static final EnumC9387Np1 f10455a;

    /* renamed from: b */
    public static final EnumC9387Np1 f10456b;

    /* renamed from: c */
    public static final EnumC9387Np1 f10457c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC9387Np1[] f10458d;

    static {
        EnumC9387Np1 enumC9387Np1 = new EnumC9387Np1("Initial", 0);
        f10455a = enumC9387Np1;
        EnumC9387Np1 enumC9387Np12 = new EnumC9387Np1("Main", 1);
        f10456b = enumC9387Np12;
        EnumC9387Np1 enumC9387Np13 = new EnumC9387Np1("Final", 2);
        f10457c = enumC9387Np13;
        EnumC9387Np1[] enumC9387Np1Arr = {enumC9387Np1, enumC9387Np12, enumC9387Np13};
        f10458d = enumC9387Np1Arr;
        LV1.m4405s(enumC9387Np1Arr);
    }

    public static EnumC9387Np1 valueOf(String str) {
        return (EnumC9387Np1) Enum.valueOf(EnumC9387Np1.class, str);
    }

    public static EnumC9387Np1[] values() {
        return (EnumC9387Np1[]) f10458d.clone();
    }
}
