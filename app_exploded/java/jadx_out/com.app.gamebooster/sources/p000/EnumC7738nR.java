package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: nR */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7738nR {

    /* renamed from: a */
    public static final EnumC7738nR f53206a;

    /* renamed from: b */
    public static final EnumC7738nR f53207b;

    /* renamed from: c */
    public static final EnumC7738nR f53208c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC7738nR[] f53209d;

    static {
        EnumC7738nR enumC7738nR = new EnumC7738nR("WARNING", 0);
        f53206a = enumC7738nR;
        EnumC7738nR enumC7738nR2 = new EnumC7738nR("ERROR", 1);
        f53207b = enumC7738nR2;
        EnumC7738nR enumC7738nR3 = new EnumC7738nR("HIDDEN", 2);
        f53208c = enumC7738nR3;
        EnumC7738nR[] enumC7738nRArr = {enumC7738nR, enumC7738nR2, enumC7738nR3};
        f53209d = enumC7738nRArr;
        LV1.m4405s(enumC7738nRArr);
    }

    public static EnumC7738nR valueOf(String str) {
        return (EnumC7738nR) Enum.valueOf(EnumC7738nR.class, str);
    }

    public static EnumC7738nR[] values() {
        return (EnumC7738nR[]) f53209d.clone();
    }
}
