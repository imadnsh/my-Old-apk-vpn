package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC13936xo0 {

    /* renamed from: a */
    public static final EnumC13936xo0 f60613a;

    /* renamed from: b */
    public static final EnumC13936xo0 f60614b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC13936xo0[] f60615c;

    static {
        EnumC13936xo0 enumC13936xo0 = new EnumC13936xo0("STANDARD", 0);
        f60613a = enumC13936xo0;
        EnumC13936xo0 enumC13936xo02 = new EnumC13936xo0("ACCOUNTING", 1);
        f60614b = enumC13936xo02;
        f60615c = new EnumC13936xo0[]{enumC13936xo0, enumC13936xo02};
    }

    public static EnumC13936xo0 valueOf(String str) {
        return (EnumC13936xo0) Enum.valueOf(EnumC13936xo0.class, str);
    }

    public static EnumC13936xo0[] values() {
        return (EnumC13936xo0[]) f60615c.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "standard";
        }
        if (ordinal == 1) {
            return "accounting";
        }
        throw new IllegalArgumentException();
    }
}
