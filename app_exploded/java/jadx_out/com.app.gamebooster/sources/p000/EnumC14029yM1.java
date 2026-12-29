package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: yM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC14029yM1 {

    /* renamed from: a */
    public static final EnumC14029yM1 f61083a;

    /* renamed from: b */
    public static final EnumC14029yM1 f61084b;

    /* renamed from: c */
    public static final EnumC14029yM1 f61085c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC14029yM1[] f61086d;

    static {
        EnumC14029yM1 enumC14029yM1 = new EnumC14029yM1("INACTIVE", 0);
        f61083a = enumC14029yM1;
        EnumC14029yM1 enumC14029yM12 = new EnumC14029yM1("TRANSITIONING_OR_BELOW_TOP", 1);
        f61084b = enumC14029yM12;
        EnumC14029yM1 enumC14029yM13 = new EnumC14029yM1("ON_TOP", 2);
        f61085c = enumC14029yM13;
        EnumC14029yM1[] enumC14029yM1Arr = {enumC14029yM1, enumC14029yM12, enumC14029yM13};
        f61086d = enumC14029yM1Arr;
        LV1.m4405s(enumC14029yM1Arr);
    }

    public static EnumC14029yM1 valueOf(String str) {
        return (EnumC14029yM1) Enum.valueOf(EnumC14029yM1.class, str);
    }

    public static EnumC14029yM1[] values() {
        return (EnumC14029yM1[]) f61086d.clone();
    }
}
