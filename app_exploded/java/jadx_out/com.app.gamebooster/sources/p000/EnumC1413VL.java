package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: VL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1413VL {

    /* renamed from: a */
    public static final EnumC1413VL f16209a;

    /* renamed from: b */
    public static final EnumC1413VL f16210b;

    /* renamed from: c */
    public static final EnumC1413VL f16211c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC1413VL[] f16212d;

    static {
        EnumC1413VL enumC1413VL = new EnumC1413VL("COMPLETED", 0);
        f16209a = enumC1413VL;
        EnumC1413VL enumC1413VL2 = new EnumC1413VL("TODAY", 1);
        f16210b = enumC1413VL2;
        EnumC1413VL enumC1413VL3 = new EnumC1413VL("EMPTY", 2);
        f16211c = enumC1413VL3;
        EnumC1413VL[] enumC1413VLArr = {enumC1413VL, enumC1413VL2, enumC1413VL3};
        f16212d = enumC1413VLArr;
        LV1.m4405s(enumC1413VLArr);
    }

    public static EnumC1413VL valueOf(String str) {
        return (EnumC1413VL) Enum.valueOf(EnumC1413VL.class, str);
    }

    public static EnumC1413VL[] values() {
        return (EnumC1413VL[]) f16212d.clone();
    }
}
