package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ro0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC12958ro0 {

    /* renamed from: a */
    public static final EnumC12958ro0 f56470a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC12958ro0[] f56471b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC12958ro0 EF0;

    static {
        EnumC12958ro0 enumC12958ro0 = new EnumC12958ro0("FULL", 0);
        EnumC12958ro0 enumC12958ro02 = new EnumC12958ro0("LONG", 1);
        EnumC12958ro0 enumC12958ro03 = new EnumC12958ro0("MEDIUM", 2);
        EnumC12958ro0 enumC12958ro04 = new EnumC12958ro0("SHORT", 3);
        EnumC12958ro0 enumC12958ro05 = new EnumC12958ro0("UNDEFINED", 4);
        f56470a = enumC12958ro05;
        f56471b = new EnumC12958ro0[]{enumC12958ro0, enumC12958ro02, enumC12958ro03, enumC12958ro04, enumC12958ro05};
    }

    public static EnumC12958ro0 valueOf(String str) {
        return (EnumC12958ro0) Enum.valueOf(EnumC12958ro0.class, str);
    }

    public static EnumC12958ro0[] values() {
        return (EnumC12958ro0[]) f56471b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "full";
        }
        if (ordinal == 1) {
            return Constants.LONG;
        }
        if (ordinal == 2) {
            return "medium";
        }
        if (ordinal == 3) {
            return "short";
        }
        if (ordinal == 4) {
            return "";
        }
        throw new IllegalArgumentException();
    }
}
