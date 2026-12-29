package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC12140mo0 {

    /* renamed from: a */
    public static final EnumC12140mo0 f52753a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC12140mo0[] f52754b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC12140mo0 EF0;

    static {
        EnumC12140mo0 enumC12140mo0 = new EnumC12140mo0("NUMERIC", 0);
        EnumC12140mo0 enumC12140mo02 = new EnumC12140mo0("DIGIT2", 1);
        EnumC12140mo0 enumC12140mo03 = new EnumC12140mo0("UNDEFINED", 2);
        f52753a = enumC12140mo03;
        f52754b = new EnumC12140mo0[]{enumC12140mo0, enumC12140mo02, enumC12140mo03};
    }

    public static EnumC12140mo0 valueOf(String str) {
        return (EnumC12140mo0) Enum.valueOf(EnumC12140mo0.class, str);
    }

    public static EnumC12140mo0[] values() {
        return (EnumC12140mo0[]) f52754b.clone();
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
