package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC10999fo0 {

    /* renamed from: a */
    public static final /* synthetic */ EnumC10999fo0[] f45210a = {new EnumC10999fo0("UPPER", 0), new EnumC10999fo0("LOWER", 1), new EnumC10999fo0("FALSE", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC10999fo0 EF5;

    public static EnumC10999fo0 valueOf(String str) {
        return (EnumC10999fo0) Enum.valueOf(EnumC10999fo0.class, str);
    }

    public static EnumC10999fo0[] values() {
        return (EnumC10999fo0[]) f45210a.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "upper";
        }
        if (ordinal == 1) {
            return "lower";
        }
        if (ordinal == 2) {
            return "false";
        }
        throw new IllegalArgumentException();
    }
}
