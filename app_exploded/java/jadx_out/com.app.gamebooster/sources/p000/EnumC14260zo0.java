package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: zo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC14260zo0 {

    /* renamed from: a */
    public static final EnumC14260zo0 f62032a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC14260zo0[] f62033b;

    static {
        EnumC14260zo0 enumC14260zo0 = new EnumC14260zo0("AUTO", 0);
        f62032a = enumC14260zo0;
        f62033b = new EnumC14260zo0[]{enumC14260zo0, new EnumC14260zo0("ALWAYS", 1), new EnumC14260zo0("NEVER", 2), new EnumC14260zo0("EXCEPTZERO", 3)};
    }

    public static EnumC14260zo0 valueOf(String str) {
        return (EnumC14260zo0) Enum.valueOf(EnumC14260zo0.class, str);
    }

    public static EnumC14260zo0[] values() {
        return (EnumC14260zo0[]) f62033b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "auto";
        }
        if (ordinal == 1) {
            return "always";
        }
        if (ordinal == 2) {
            return "never";
        }
        if (ordinal == 3) {
            return "exceptZero";
        }
        throw new IllegalArgumentException();
    }
}
