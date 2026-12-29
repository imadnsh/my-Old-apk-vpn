package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: to0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC13284to0 {

    /* renamed from: a */
    public static final EnumC13284to0 f58006a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC13284to0[] f58007b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC13284to0 EF0;

    static {
        EnumC13284to0 enumC13284to0 = new EnumC13284to0("LONG", 0);
        EnumC13284to0 enumC13284to02 = new EnumC13284to0("SHORT", 1);
        EnumC13284to0 enumC13284to03 = new EnumC13284to0("NARROW", 2);
        EnumC13284to0 enumC13284to04 = new EnumC13284to0("UNDEFINED", 3);
        f58006a = enumC13284to04;
        f58007b = new EnumC13284to0[]{enumC13284to0, enumC13284to02, enumC13284to03, enumC13284to04};
    }

    public static EnumC13284to0 valueOf(String str) {
        return (EnumC13284to0) Enum.valueOf(EnumC13284to0.class, str);
    }

    public static EnumC13284to0[] values() {
        return (EnumC13284to0[]) f58007b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return Constants.LONG;
        }
        if (ordinal == 1) {
            return "short";
        }
        if (ordinal == 2) {
            return "narrow";
        }
        if (ordinal == 3) {
            return "";
        }
        throw new IllegalArgumentException();
    }
}
