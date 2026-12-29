package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: qo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC12795qo0 {

    /* renamed from: a */
    public static final EnumC12795qo0 f55777a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC12795qo0[] f55778b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC12795qo0 EF0;

    static {
        EnumC12795qo0 enumC12795qo0 = new EnumC12795qo0("NUMERIC", 0);
        EnumC12795qo0 enumC12795qo02 = new EnumC12795qo0("DIGIT2", 1);
        EnumC12795qo0 enumC12795qo03 = new EnumC12795qo0("UNDEFINED", 2);
        f55777a = enumC12795qo03;
        f55778b = new EnumC12795qo0[]{enumC12795qo0, enumC12795qo02, enumC12795qo03};
    }

    public static EnumC12795qo0 valueOf(String str) {
        return (EnumC12795qo0) Enum.valueOf(EnumC12795qo0.class, str);
    }

    public static EnumC12795qo0[] values() {
        return (EnumC12795qo0[]) f55778b.clone();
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
