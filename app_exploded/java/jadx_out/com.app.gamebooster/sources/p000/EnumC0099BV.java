package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: BV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC0099BV {

    /* renamed from: a */
    public static final EnumC0099BV f1105a;

    /* renamed from: b */
    public static final EnumC0099BV f1106b;

    /* renamed from: c */
    public static final EnumC0099BV f1107c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC0099BV[] f1108d;

    static {
        EnumC0099BV enumC0099BV = new EnumC0099BV("ALWAYS", 0);
        f1105a = enumC0099BV;
        EnumC0099BV enumC0099BV2 = new EnumC0099BV("AUTO", 1);
        f1106b = enumC0099BV2;
        EnumC0099BV enumC0099BV3 = new EnumC0099BV("NEVER", 2);
        f1107c = enumC0099BV3;
        EnumC0099BV[] enumC0099BVArr = {enumC0099BV, enumC0099BV2, enumC0099BV3};
        f1108d = enumC0099BVArr;
        LV1.m4405s(enumC0099BVArr);
    }

    public static EnumC0099BV valueOf(String str) {
        return (EnumC0099BV) Enum.valueOf(EnumC0099BV.class, str);
    }

    public static EnumC0099BV[] values() {
        return (EnumC0099BV[]) f1108d.clone();
    }
}
