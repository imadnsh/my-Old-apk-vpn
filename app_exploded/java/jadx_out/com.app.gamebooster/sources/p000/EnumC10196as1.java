package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: as1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC10196as1 {

    /* renamed from: a */
    public static final EnumC10196as1 f21551a;

    /* renamed from: b */
    public static final EnumC10196as1 f21552b;

    /* renamed from: c */
    public static final EnumC10196as1 f21553c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC10196as1[] f21554d;

    static {
        EnumC10196as1 enumC10196as1 = new EnumC10196as1("DEFAULT", 0);
        f21551a = enumC10196as1;
        EnumC10196as1 enumC10196as12 = new EnumC10196as1("VERY_LOW", 1);
        f21552b = enumC10196as12;
        EnumC10196as1 enumC10196as13 = new EnumC10196as1("HIGHEST", 2);
        f21553c = enumC10196as13;
        f21554d = new EnumC10196as1[]{enumC10196as1, enumC10196as12, enumC10196as13};
    }

    public static EnumC10196as1 valueOf(String str) {
        return (EnumC10196as1) Enum.valueOf(EnumC10196as1.class, str);
    }

    public static EnumC10196as1[] values() {
        return (EnumC10196as1[]) f21554d.clone();
    }
}
