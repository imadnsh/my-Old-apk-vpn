package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: VG */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1408VG {

    /* renamed from: a */
    public static final EnumC1408VG f16167a;

    /* renamed from: b */
    public static final EnumC1408VG f16168b;

    /* renamed from: c */
    public static final EnumC1408VG f16169c;

    /* renamed from: d */
    public static final EnumC1408VG f16170d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC1408VG[] f16171e;

    static {
        EnumC1408VG enumC1408VG = new EnumC1408VG("DEFAULT", 0);
        f16167a = enumC1408VG;
        EnumC1408VG enumC1408VG2 = new EnumC1408VG("LAZY", 1);
        f16168b = enumC1408VG2;
        EnumC1408VG enumC1408VG3 = new EnumC1408VG("ATOMIC", 2);
        f16169c = enumC1408VG3;
        EnumC1408VG enumC1408VG4 = new EnumC1408VG("UNDISPATCHED", 3);
        f16170d = enumC1408VG4;
        EnumC1408VG[] enumC1408VGArr = {enumC1408VG, enumC1408VG2, enumC1408VG3, enumC1408VG4};
        f16171e = enumC1408VGArr;
        LV1.m4405s(enumC1408VGArr);
    }

    public static EnumC1408VG valueOf(String str) {
        return (EnumC1408VG) Enum.valueOf(EnumC1408VG.class, str);
    }

    public static EnumC1408VG[] values() {
        return (EnumC1408VG[]) f16171e.clone();
    }
}
