package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: go0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC11162go0 {

    /* renamed from: a */
    public static final EnumC11162go0 f45843a;

    /* renamed from: b */
    public static final EnumC11162go0 f45844b;

    /* renamed from: c */
    public static final EnumC11162go0 f45845c;

    /* renamed from: d */
    public static final EnumC11162go0 f45846d;

    /* renamed from: e */
    public static final EnumC11162go0 f45847e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC11162go0[] f45848f;

    static {
        EnumC11162go0 enumC11162go0 = new EnumC11162go0("BASE", 0);
        f45843a = enumC11162go0;
        EnumC11162go0 enumC11162go02 = new EnumC11162go0("ACCENT", 1);
        f45844b = enumC11162go02;
        EnumC11162go0 enumC11162go03 = new EnumC11162go0("CASE", 2);
        f45845c = enumC11162go03;
        EnumC11162go0 enumC11162go04 = new EnumC11162go0("VARIANT", 3);
        f45846d = enumC11162go04;
        EnumC11162go0 enumC11162go05 = new EnumC11162go0("LOCALE", 4);
        f45847e = enumC11162go05;
        f45848f = new EnumC11162go0[]{enumC11162go0, enumC11162go02, enumC11162go03, enumC11162go04, enumC11162go05};
    }

    public static EnumC11162go0 valueOf(String str) {
        return (EnumC11162go0) Enum.valueOf(EnumC11162go0.class, str);
    }

    public static EnumC11162go0[] values() {
        return (EnumC11162go0[]) f45848f.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "base";
        }
        if (ordinal == 1) {
            return "accent";
        }
        if (ordinal == 2) {
            return "case";
        }
        if (ordinal == 3) {
            return "variant";
        }
        if (ordinal == 4) {
            return "";
        }
        throw new IllegalArgumentException();
    }
}
