package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a41, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC10069a41 {

    /* renamed from: a */
    public static final EnumC10069a41 f19800a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC10069a41[] f19801b;

    static {
        EnumC10069a41 enumC10069a41 = new EnumC10069a41("Default", 0);
        f19800a = enumC10069a41;
        EnumC10069a41[] enumC10069a41Arr = {enumC10069a41, new EnumC10069a41("UserInput", 1), new EnumC10069a41("PreventUserInput", 2)};
        f19801b = enumC10069a41Arr;
        LV1.m4405s(enumC10069a41Arr);
    }

    public static EnumC10069a41 valueOf(String str) {
        return (EnumC10069a41) Enum.valueOf(EnumC10069a41.class, str);
    }

    public static EnumC10069a41[] values() {
        return (EnumC10069a41[]) f19801b.clone();
    }
}
