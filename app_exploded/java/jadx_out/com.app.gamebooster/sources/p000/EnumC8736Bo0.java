package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Bo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC8736Bo0 {

    /* renamed from: a */
    public static final /* synthetic */ EnumC8736Bo0[] f1299a = {new EnumC8736Bo0("SHORT", 0), new EnumC8736Bo0("NARROW", 1), new EnumC8736Bo0("LONG", 2)};

    /* JADX INFO: Fake field, exist only in values array */
    EnumC8736Bo0 EF5;

    public static EnumC8736Bo0 valueOf(String str) {
        return (EnumC8736Bo0) Enum.valueOf(EnumC8736Bo0.class, str);
    }

    public static EnumC8736Bo0[] values() {
        return (EnumC8736Bo0[]) f1299a.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "short";
        }
        if (ordinal == 1) {
            return "narrow";
        }
        if (ordinal == 2) {
            return Constants.LONG;
        }
        throw new IllegalArgumentException();
    }
}
