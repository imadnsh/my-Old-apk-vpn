package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: jo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11651jo0 {

    /* renamed from: a */
    public static final EnumC11651jo0 f50367a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC11651jo0[] f50368b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC11651jo0 EF0;

    static {
        EnumC11651jo0 enumC11651jo0 = new EnumC11651jo0("NUMERIC", 0);
        EnumC11651jo0 enumC11651jo02 = new EnumC11651jo0("DIGIT2", 1);
        EnumC11651jo0 enumC11651jo03 = new EnumC11651jo0("UNDEFINED", 2);
        f50367a = enumC11651jo03;
        f50368b = new EnumC11651jo0[]{enumC11651jo0, enumC11651jo02, enumC11651jo03};
    }

    public static EnumC11651jo0 valueOf(String str) {
        return (EnumC11651jo0) Enum.valueOf(EnumC11651jo0.class, str);
    }

    public static EnumC11651jo0[] values() {
        return (EnumC11651jo0[]) f50368b.clone();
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
