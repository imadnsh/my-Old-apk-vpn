package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bs1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC10359bs1 {

    /* renamed from: a */
    public static final EnumC10359bs1 f22067a;

    /* renamed from: b */
    public static final EnumC10359bs1 f22068b;

    /* renamed from: c */
    public static final EnumC10359bs1 f22069c;

    /* renamed from: d */
    public static final EnumC10359bs1 f22070d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC10359bs1[] f22071e;

    static {
        EnumC10359bs1 enumC10359bs1 = new EnumC10359bs1("IMMEDIATE", 0);
        f22067a = enumC10359bs1;
        EnumC10359bs1 enumC10359bs12 = new EnumC10359bs1("HIGH", 1);
        f22068b = enumC10359bs12;
        EnumC10359bs1 enumC10359bs13 = new EnumC10359bs1("NORMAL", 2);
        f22069c = enumC10359bs13;
        EnumC10359bs1 enumC10359bs14 = new EnumC10359bs1("LOW", 3);
        f22070d = enumC10359bs14;
        f22071e = new EnumC10359bs1[]{enumC10359bs1, enumC10359bs12, enumC10359bs13, enumC10359bs14};
    }

    public static EnumC10359bs1 valueOf(String str) {
        return (EnumC10359bs1) Enum.valueOf(EnumC10359bs1.class, str);
    }

    public static EnumC10359bs1[] values() {
        return (EnumC10359bs1[]) f22071e.clone();
    }
}
