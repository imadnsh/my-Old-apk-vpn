package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: vt1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC13626vt1 {

    /* renamed from: a */
    public static final EnumC13626vt1 f59382a;

    /* renamed from: b */
    public static final EnumC13626vt1 f59383b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC13626vt1[] f59384c;

    static {
        EnumC13626vt1 enumC13626vt1 = new EnumC13626vt1("PRETTY", 0);
        EnumC13626vt1 enumC13626vt12 = new EnumC13626vt1("DEBUG", 1);
        f59382a = enumC13626vt12;
        EnumC13626vt1 enumC13626vt13 = new EnumC13626vt1("NONE", 2);
        f59383b = enumC13626vt13;
        EnumC13626vt1[] enumC13626vt1Arr = {enumC13626vt1, enumC13626vt12, enumC13626vt13};
        f59384c = enumC13626vt1Arr;
        LV1.m4405s(enumC13626vt1Arr);
    }

    public static EnumC13626vt1 valueOf(String str) {
        return (EnumC13626vt1) Enum.valueOf(EnumC13626vt1.class, str);
    }

    public static EnumC13626vt1[] values() {
        return (EnumC13626vt1[]) f59384c.clone();
    }
}
