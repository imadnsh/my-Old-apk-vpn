package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: aY1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC10138aY1 {

    /* renamed from: a */
    public static final EnumC10138aY1 f20121a;

    /* renamed from: b */
    public static final EnumC10138aY1 f20122b;

    /* renamed from: c */
    public static final EnumC10138aY1 f20123c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC10138aY1[] f20124d;

    static {
        EnumC10138aY1 enumC10138aY1 = new EnumC10138aY1("ONE_COLLECTION_PARAMETER", 0);
        f20121a = enumC10138aY1;
        EnumC10138aY1 enumC10138aY12 = new EnumC10138aY1("OBJECT_PARAMETER_NON_GENERIC", 1);
        f20122b = enumC10138aY12;
        EnumC10138aY1 enumC10138aY13 = new EnumC10138aY1("OBJECT_PARAMETER_GENERIC", 2);
        f20123c = enumC10138aY13;
        EnumC10138aY1[] enumC10138aY1Arr = {enumC10138aY1, enumC10138aY12, enumC10138aY13};
        f20124d = enumC10138aY1Arr;
        LV1.m4405s(enumC10138aY1Arr);
    }

    public static EnumC10138aY1 valueOf(String str) {
        return (EnumC10138aY1) Enum.valueOf(EnumC10138aY1.class, str);
    }

    public static EnumC10138aY1[] values() {
        return (EnumC10138aY1[]) f20124d.clone();
    }
}
