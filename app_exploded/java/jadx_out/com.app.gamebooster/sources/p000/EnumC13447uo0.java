package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: uo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC13447uo0 {

    /* renamed from: a */
    public static final EnumC13447uo0 f58658a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC13447uo0[] f58659b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC13447uo0 EF0;

    static {
        EnumC13447uo0 enumC13447uo0 = new EnumC13447uo0("NUMERIC", 0);
        EnumC13447uo0 enumC13447uo02 = new EnumC13447uo0("DIGIT2", 1);
        EnumC13447uo0 enumC13447uo03 = new EnumC13447uo0("UNDEFINED", 2);
        f58658a = enumC13447uo03;
        f58659b = new EnumC13447uo0[]{enumC13447uo0, enumC13447uo02, enumC13447uo03};
    }

    public static EnumC13447uo0 valueOf(String str) {
        return (EnumC13447uo0) Enum.valueOf(EnumC13447uo0.class, str);
    }

    public static EnumC13447uo0[] values() {
        return (EnumC13447uo0[]) f58659b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "numeric";
        }
        if (ordinal == 1) {
            return "2-digit";
        }
        if (ordinal == 2) {
            return "";
        }
        throw new IllegalArgumentException();
    }
}
