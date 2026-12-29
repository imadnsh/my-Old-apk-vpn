package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: io0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC11488io0 {

    /* renamed from: a */
    public static final EnumC11488io0 f49538a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC11488io0[] f49539b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC11488io0 EF0;

    static {
        EnumC11488io0 enumC11488io0 = new EnumC11488io0("FULL", 0);
        EnumC11488io0 enumC11488io02 = new EnumC11488io0("LONG", 1);
        EnumC11488io0 enumC11488io03 = new EnumC11488io0("MEDIUM", 2);
        EnumC11488io0 enumC11488io04 = new EnumC11488io0("SHORT", 3);
        EnumC11488io0 enumC11488io05 = new EnumC11488io0("UNDEFINED", 4);
        f49538a = enumC11488io05;
        f49539b = new EnumC11488io0[]{enumC11488io0, enumC11488io02, enumC11488io03, enumC11488io04, enumC11488io05};
    }

    public static EnumC11488io0 valueOf(String str) {
        return (EnumC11488io0) Enum.valueOf(EnumC11488io0.class, str);
    }

    public static EnumC11488io0[] values() {
        return (EnumC11488io0[]) f49539b.clone();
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
