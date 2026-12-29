package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jM1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC11582jM1 {

    /* renamed from: a */
    public static final EnumC11582jM1 f49962a;

    /* renamed from: b */
    public static final EnumC11582jM1 f49963b;

    /* renamed from: c */
    public static final EnumC11582jM1 f49964c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC11582jM1[] f49965d;

    static {
        EnumC11582jM1 enumC11582jM1 = new EnumC11582jM1("NETWORK_UNMETERED", 0);
        f49962a = enumC11582jM1;
        EnumC11582jM1 enumC11582jM12 = new EnumC11582jM1("DEVICE_IDLE", 1);
        f49963b = enumC11582jM12;
        EnumC11582jM1 enumC11582jM13 = new EnumC11582jM1("DEVICE_CHARGING", 2);
        f49964c = enumC11582jM13;
        f49965d = new EnumC11582jM1[]{enumC11582jM1, enumC11582jM12, enumC11582jM13};
    }

    public static EnumC11582jM1 valueOf(String str) {
        return (EnumC11582jM1) Enum.valueOf(EnumC11582jM1.class, str);
    }

    public static EnumC11582jM1[] values() {
        return (EnumC11582jM1[]) f49965d.clone();
    }
}
