package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: iH1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11409iH1 {

    /* renamed from: b */
    public static final EnumC11409iH1 f47025b;

    /* renamed from: c */
    public static final EnumC11409iH1 f47026c;

    /* renamed from: d */
    public static final EnumC11409iH1 f47027d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC11409iH1[] f47028e;

    /* renamed from: a */
    public final String f47029a;

    static {
        EnumC11409iH1 enumC11409iH1 = new EnumC11409iH1("IGNORE", 0, "ignore");
        f47025b = enumC11409iH1;
        EnumC11409iH1 enumC11409iH12 = new EnumC11409iH1("WARN", 1, "warn");
        f47026c = enumC11409iH12;
        EnumC11409iH1 enumC11409iH13 = new EnumC11409iH1("STRICT", 2, "strict");
        f47027d = enumC11409iH13;
        EnumC11409iH1[] enumC11409iH1Arr = {enumC11409iH1, enumC11409iH12, enumC11409iH13};
        f47028e = enumC11409iH1Arr;
        LV1.m4405s(enumC11409iH1Arr);
    }

    public EnumC11409iH1(String str, int i, String str2) {
        this.f47029a = str2;
    }

    public static EnumC11409iH1 valueOf(String str) {
        return (EnumC11409iH1) Enum.valueOf(EnumC11409iH1.class, str);
    }

    public static EnumC11409iH1[] values() {
        return (EnumC11409iH1[]) f47028e.clone();
    }
}
