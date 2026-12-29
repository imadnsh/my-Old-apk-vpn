package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: tl1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC13276tl1 {

    /* renamed from: a */
    public static final EnumC13276tl1 f57979a;

    /* renamed from: b */
    public static final EnumC13276tl1 f57980b;

    /* renamed from: c */
    public static final EnumC13276tl1 f57981c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC13276tl1[] f57982d;

    static {
        EnumC13276tl1 enumC13276tl1 = new EnumC13276tl1("ALL", 0);
        f57979a = enumC13276tl1;
        EnumC13276tl1 enumC13276tl12 = new EnumC13276tl1("ONLY_NON_SYNTHESIZED", 1);
        f57980b = enumC13276tl12;
        EnumC13276tl1 enumC13276tl13 = new EnumC13276tl1("NONE", 2);
        f57981c = enumC13276tl13;
        EnumC13276tl1[] enumC13276tl1Arr = {enumC13276tl1, enumC13276tl12, enumC13276tl13};
        f57982d = enumC13276tl1Arr;
        LV1.m4405s(enumC13276tl1Arr);
    }

    public static EnumC13276tl1 valueOf(String str) {
        return (EnumC13276tl1) Enum.valueOf(EnumC13276tl1.class, str);
    }

    public static EnumC13276tl1[] values() {
        return (EnumC13276tl1[]) f57982d.clone();
    }
}
