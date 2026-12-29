package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bH0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC10266bH0 {

    /* renamed from: a */
    public static final EnumC10266bH0 f21730a;

    /* renamed from: b */
    public static final EnumC10266bH0 f21731b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC10266bH0[] f21732c;

    static {
        EnumC10266bH0 enumC10266bH0 = new EnumC10266bH0("Singleton", 0);
        f21730a = enumC10266bH0;
        EnumC10266bH0 enumC10266bH02 = new EnumC10266bH0("Factory", 1);
        f21731b = enumC10266bH02;
        EnumC10266bH0[] enumC10266bH0Arr = {enumC10266bH0, enumC10266bH02, new EnumC10266bH0("Scoped", 2)};
        f21732c = enumC10266bH0Arr;
        LV1.m4405s(enumC10266bH0Arr);
    }

    public static EnumC10266bH0 valueOf(String str) {
        return (EnumC10266bH0) Enum.valueOf(EnumC10266bH0.class, str);
    }

    public static EnumC10266bH0[] values() {
        return (EnumC10266bH0[]) f21732c.clone();
    }
}
