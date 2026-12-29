package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: p12, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC12510p12 {

    /* renamed from: a */
    public static final EnumC12510p12 f54528a;

    /* renamed from: b */
    public static final EnumC12510p12 f54529b;

    /* renamed from: c */
    public static final EnumC12510p12 f54530c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC12510p12[] f54531d;

    static {
        EnumC12510p12 enumC12510p12 = new EnumC12510p12("LENIENT", 0);
        f54528a = enumC12510p12;
        EnumC12510p12 enumC12510p122 = new EnumC12510p12("LEGACY_STRICT", 1);
        f54529b = enumC12510p122;
        EnumC12510p12 enumC12510p123 = new EnumC12510p12("STRICT", 2);
        f54530c = enumC12510p123;
        f54531d = new EnumC12510p12[]{enumC12510p12, enumC12510p122, enumC12510p123};
    }

    public static EnumC12510p12 valueOf(String str) {
        return (EnumC12510p12) Enum.valueOf(EnumC12510p12.class, str);
    }

    public static EnumC12510p12[] values() {
        return (EnumC12510p12[]) f54531d.clone();
    }
}
