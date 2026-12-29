package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: no0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC12303no0 {

    /* renamed from: a */
    public static final EnumC12303no0 f53456a;

    /* renamed from: b */
    public static final EnumC12303no0 f53457b;

    /* renamed from: c */
    public static final EnumC12303no0 f53458c;

    /* renamed from: d */
    public static final EnumC12303no0 f53459d;

    /* renamed from: e */
    public static final EnumC12303no0 f53460e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC12303no0[] f53461f;

    static {
        EnumC12303no0 enumC12303no0 = new EnumC12303no0("H11", 0);
        f53456a = enumC12303no0;
        EnumC12303no0 enumC12303no02 = new EnumC12303no0("H12", 1);
        f53457b = enumC12303no02;
        EnumC12303no0 enumC12303no03 = new EnumC12303no0("H23", 2);
        f53458c = enumC12303no03;
        EnumC12303no0 enumC12303no04 = new EnumC12303no0("H24", 3);
        f53459d = enumC12303no04;
        EnumC12303no0 enumC12303no05 = new EnumC12303no0("UNDEFINED", 4);
        f53460e = enumC12303no05;
        f53461f = new EnumC12303no0[]{enumC12303no0, enumC12303no02, enumC12303no03, enumC12303no04, enumC12303no05};
    }

    public static EnumC12303no0 valueOf(String str) {
        return (EnumC12303no0) Enum.valueOf(EnumC12303no0.class, str);
    }

    public static EnumC12303no0[] values() {
        return (EnumC12303no0[]) f53461f.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "h11";
        }
        if (ordinal == 1) {
            return "h12";
        }
        if (ordinal == 2) {
            return "h23";
        }
        if (ordinal == 3) {
            return "h24";
        }
        if (ordinal == 4) {
            return "";
        }
        throw new IllegalArgumentException();
    }
}
