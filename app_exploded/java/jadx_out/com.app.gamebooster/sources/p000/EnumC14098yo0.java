package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: yo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC14098yo0 {

    /* renamed from: a */
    public static final EnumC14098yo0 f61423a;

    /* renamed from: b */
    public static final EnumC14098yo0 f61424b;

    /* renamed from: c */
    public static final EnumC14098yo0 f61425c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC14098yo0[] f61426d;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC14098yo0 EF0;

    static {
        EnumC14098yo0 enumC14098yo0 = new EnumC14098yo0("STANDARD", 0);
        EnumC14098yo0 enumC14098yo02 = new EnumC14098yo0("SCIENTIFIC", 1);
        f61423a = enumC14098yo02;
        EnumC14098yo0 enumC14098yo03 = new EnumC14098yo0("ENGINEERING", 2);
        f61424b = enumC14098yo03;
        EnumC14098yo0 enumC14098yo04 = new EnumC14098yo0("COMPACT", 3);
        f61425c = enumC14098yo04;
        f61426d = new EnumC14098yo0[]{enumC14098yo0, enumC14098yo02, enumC14098yo03, enumC14098yo04};
    }

    public static EnumC14098yo0 valueOf(String str) {
        return (EnumC14098yo0) Enum.valueOf(EnumC14098yo0.class, str);
    }

    public static EnumC14098yo0[] values() {
        return (EnumC14098yo0[]) f61426d.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "standard";
        }
        if (ordinal == 1) {
            return "scientific";
        }
        if (ordinal == 2) {
            return "engineering";
        }
        if (ordinal == 3) {
            return "compact";
        }
        throw new IllegalArgumentException();
    }
}
