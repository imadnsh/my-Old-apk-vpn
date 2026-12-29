package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: oo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC12469oo0 {

    /* renamed from: a */
    public static final EnumC12469oo0 f54279a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC12469oo0[] f54280b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC12469oo0 EF0;

    static {
        EnumC12469oo0 enumC12469oo0 = new EnumC12469oo0("NUMERIC", 0);
        EnumC12469oo0 enumC12469oo02 = new EnumC12469oo0("DIGIT2", 1);
        EnumC12469oo0 enumC12469oo03 = new EnumC12469oo0("UNDEFINED", 2);
        f54279a = enumC12469oo03;
        f54280b = new EnumC12469oo0[]{enumC12469oo0, enumC12469oo02, enumC12469oo03};
    }

    public static EnumC12469oo0 valueOf(String str) {
        return (EnumC12469oo0) Enum.valueOf(EnumC12469oo0.class, str);
    }

    public static EnumC12469oo0[] values() {
        return (EnumC12469oo0[]) f54280b.clone();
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
