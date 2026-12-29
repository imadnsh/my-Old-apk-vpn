package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: yH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC8491yH {

    /* renamed from: a */
    public static final EnumC8491yH f60992a;

    /* renamed from: b */
    public static final EnumC8491yH f60993b;

    /* renamed from: c */
    public static final EnumC8491yH f60994c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC8491yH[] f60995d;

    static {
        EnumC8491yH enumC8491yH = new EnumC8491yH("CROSSED", 0);
        f60992a = enumC8491yH;
        EnumC8491yH enumC8491yH2 = new EnumC8491yH("NOT_CROSSED", 1);
        f60993b = enumC8491yH2;
        EnumC8491yH enumC8491yH3 = new EnumC8491yH("COLLAPSED", 2);
        f60994c = enumC8491yH3;
        EnumC8491yH[] enumC8491yHArr = {enumC8491yH, enumC8491yH2, enumC8491yH3};
        f60995d = enumC8491yHArr;
        LV1.m4405s(enumC8491yHArr);
    }

    public static EnumC8491yH valueOf(String str) {
        return (EnumC8491yH) Enum.valueOf(EnumC8491yH.class, str);
    }

    public static EnumC8491yH[] values() {
        return (EnumC8491yH[]) f60995d.clone();
    }
}
