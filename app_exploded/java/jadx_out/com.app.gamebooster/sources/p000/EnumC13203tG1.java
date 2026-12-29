package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: tG1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC13203tG1 {

    /* renamed from: a */
    public static final EnumC13203tG1 f57635a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC13203tG1[] f57636b;

    static {
        EnumC13203tG1 enumC13203tG1 = new EnumC13203tG1("EXPERIMENTAL", 0);
        EnumC13203tG1 enumC13203tG12 = new EnumC13203tG1("CANARY", 1);
        EnumC13203tG1 enumC13203tG13 = new EnumC13203tG1("STABLE", 2);
        f57635a = enumC13203tG13;
        EnumC13203tG1[] enumC13203tG1Arr = {enumC13203tG1, enumC13203tG12, enumC13203tG13};
        f57636b = enumC13203tG1Arr;
        LV1.m4405s(enumC13203tG1Arr);
    }

    public static EnumC13203tG1 valueOf(String str) {
        return (EnumC13203tG1) Enum.valueOf(EnumC13203tG1.class, str);
    }

    public static EnumC13203tG1[] values() {
        return (EnumC13203tG1[]) f57636b.clone();
    }
}
