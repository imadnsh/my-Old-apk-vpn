package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: PV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1034PV {

    /* renamed from: a */
    public static final EnumC1034PV f11597a;

    /* renamed from: b */
    public static final EnumC1034PV f11598b;

    /* renamed from: c */
    public static final EnumC1034PV f11599c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC1034PV[] f11600d;

    static {
        EnumC1034PV enumC1034PV = new EnumC1034PV("Yes", 0);
        f11597a = enumC1034PV;
        EnumC1034PV enumC1034PV2 = new EnumC1034PV("No", 1);
        f11598b = enumC1034PV2;
        EnumC1034PV enumC1034PV3 = new EnumC1034PV("NotInitialized", 2);
        f11599c = enumC1034PV3;
        EnumC1034PV[] enumC1034PVArr = {enumC1034PV, enumC1034PV2, enumC1034PV3};
        f11600d = enumC1034PVArr;
        LV1.m4405s(enumC1034PVArr);
    }

    public static EnumC1034PV valueOf(String str) {
        return (EnumC1034PV) Enum.valueOf(EnumC1034PV.class, str);
    }

    public static EnumC1034PV[] values() {
        return (EnumC1034PV[]) f11600d.clone();
    }
}
