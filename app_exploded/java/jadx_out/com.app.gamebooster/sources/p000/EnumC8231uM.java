package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: uM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC8231uM {

    /* renamed from: a */
    public static final EnumC8231uM f58381a;

    /* renamed from: b */
    public static final EnumC8231uM f58382b;

    /* renamed from: c */
    public static final EnumC8231uM f58383c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC8231uM[] f58384d;

    static {
        EnumC8231uM enumC8231uM = new EnumC8231uM("PREFER_ARGB_8888", 0);
        f58381a = enumC8231uM;
        EnumC8231uM enumC8231uM2 = new EnumC8231uM("PREFER_RGB_565", 1);
        f58382b = enumC8231uM2;
        f58384d = new EnumC8231uM[]{enumC8231uM, enumC8231uM2};
        f58383c = enumC8231uM;
    }

    public static EnumC8231uM valueOf(String str) {
        return (EnumC8231uM) Enum.valueOf(EnumC8231uM.class, str);
    }

    public static EnumC8231uM[] values() {
        return (EnumC8231uM[]) f58384d.clone();
    }
}
