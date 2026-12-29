package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Gr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC9012Gr0 {

    /* renamed from: a */
    public static final EnumC9012Gr0 f5309a;

    /* renamed from: b */
    public static final EnumC9012Gr0 f5310b;

    /* renamed from: c */
    public static final EnumC9012Gr0 f5311c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC9012Gr0[] f5312d;

    static {
        EnumC9012Gr0 enumC9012Gr0 = new EnumC9012Gr0("SMALL", 0);
        f5309a = enumC9012Gr0;
        EnumC9012Gr0 enumC9012Gr02 = new EnumC9012Gr0("DEFAULT", 1);
        f5310b = enumC9012Gr02;
        EnumC9012Gr0 enumC9012Gr03 = new EnumC9012Gr0("DYNAMIC", 2);
        f5311c = enumC9012Gr03;
        f5312d = new EnumC9012Gr0[]{enumC9012Gr0, enumC9012Gr02, enumC9012Gr03};
    }

    public static EnumC9012Gr0 valueOf(String str) {
        return (EnumC9012Gr0) Enum.valueOf(EnumC9012Gr0.class, str);
    }

    public static EnumC9012Gr0[] values() {
        return (EnumC9012Gr0[]) f5312d.clone();
    }
}
