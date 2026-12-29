package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: up2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC13452up2 {

    /* renamed from: b */
    public static final EnumC13452up2 f58670b;

    /* renamed from: c */
    public static final EnumC13452up2 f58671c;

    /* renamed from: d */
    public static final EnumC13452up2 f58672d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC13452up2[] f58673e;

    /* renamed from: a */
    public final int f58674a;

    static {
        EnumC13452up2 enumC13452up2 = new EnumC13452up2("Visible", 0, 0);
        f58670b = enumC13452up2;
        EnumC13452up2 enumC13452up22 = new EnumC13452up2("Prerender", 1, 1);
        f58671c = enumC13452up22;
        EnumC13452up2 enumC13452up23 = new EnumC13452up2("Hidden", 2, 2);
        f58672d = enumC13452up23;
        EnumC13452up2[] enumC13452up2Arr = {enumC13452up2, enumC13452up22, enumC13452up23};
        f58673e = enumC13452up2Arr;
        LV1.m4405s(enumC13452up2Arr);
    }

    public EnumC13452up2(String str, int i, int i2) {
        this.f58674a = i2;
    }

    public static EnumC13452up2 valueOf(String str) {
        return (EnumC13452up2) Enum.valueOf(EnumC13452up2.class, str);
    }

    public static EnumC13452up2[] values() {
        return (EnumC13452up2[]) f58673e.clone();
    }
}
