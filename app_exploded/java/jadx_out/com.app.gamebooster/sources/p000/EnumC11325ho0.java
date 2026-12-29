package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ho0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11325ho0 {

    /* renamed from: a */
    public static final EnumC11325ho0 f46606a;

    /* renamed from: b */
    public static final EnumC11325ho0 f46607b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC11325ho0[] f46608c;

    static {
        EnumC11325ho0 enumC11325ho0 = new EnumC11325ho0("SORT", 0);
        f46606a = enumC11325ho0;
        EnumC11325ho0 enumC11325ho02 = new EnumC11325ho0("SEARCH", 1);
        f46607b = enumC11325ho02;
        f46608c = new EnumC11325ho0[]{enumC11325ho0, enumC11325ho02};
    }

    public static EnumC11325ho0 valueOf(String str) {
        return (EnumC11325ho0) Enum.valueOf(EnumC11325ho0.class, str);
    }

    public static EnumC11325ho0[] values() {
        return (EnumC11325ho0[]) f46608c.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "sort";
        }
        if (ordinal == 1) {
            return "search";
        }
        throw new IllegalArgumentException();
    }
}
