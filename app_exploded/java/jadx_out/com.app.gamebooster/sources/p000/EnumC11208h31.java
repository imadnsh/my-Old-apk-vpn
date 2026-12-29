package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: h31, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC11208h31 {

    /* renamed from: a */
    public static final EnumC11208h31 f46008a;

    /* renamed from: b */
    public static final EnumC11208h31 f46009b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC11208h31[] f46010c;

    static {
        EnumC11208h31 enumC11208h31 = new EnumC11208h31("READ_ONLY", 0);
        f46008a = enumC11208h31;
        EnumC11208h31 enumC11208h312 = new EnumC11208h31("MUTABLE", 1);
        f46009b = enumC11208h312;
        EnumC11208h31[] enumC11208h31Arr = {enumC11208h31, enumC11208h312};
        f46010c = enumC11208h31Arr;
        LV1.m4405s(enumC11208h31Arr);
    }

    public static EnumC11208h31 valueOf(String str) {
        return (EnumC11208h31) Enum.valueOf(EnumC11208h31.class, str);
    }

    public static EnumC11208h31[] values() {
        return (EnumC11208h31[]) f46010c.clone();
    }
}
