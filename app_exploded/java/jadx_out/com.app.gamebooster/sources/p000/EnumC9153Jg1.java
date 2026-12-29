package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Jg1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC9153Jg1 {

    /* renamed from: a */
    public static final EnumC9153Jg1 f7331a;

    /* renamed from: b */
    public static final EnumC9153Jg1 f7332b;

    /* renamed from: c */
    public static final EnumC9153Jg1 f7333c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC9153Jg1[] f7334d;

    static {
        EnumC9153Jg1 enumC9153Jg1 = new EnumC9153Jg1("PORTRAIT", 0);
        f7331a = enumC9153Jg1;
        EnumC9153Jg1 enumC9153Jg12 = new EnumC9153Jg1("LANDSCAPE", 1);
        f7332b = enumC9153Jg12;
        EnumC9153Jg1 enumC9153Jg13 = new EnumC9153Jg1("AUTO", 2);
        f7333c = enumC9153Jg13;
        EnumC9153Jg1[] enumC9153Jg1Arr = {enumC9153Jg1, enumC9153Jg12, enumC9153Jg13};
        f7334d = enumC9153Jg1Arr;
        LV1.m4405s(enumC9153Jg1Arr);
    }

    public static EnumC9153Jg1 valueOf(String str) {
        return (EnumC9153Jg1) Enum.valueOf(EnumC9153Jg1.class, str);
    }

    public static EnumC9153Jg1[] values() {
        return (EnumC9153Jg1[]) f7334d.clone();
    }
}
