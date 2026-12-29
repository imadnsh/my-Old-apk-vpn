package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ko0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC11814ko0 {

    /* renamed from: a */
    public static final EnumC11814ko0 f51149a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC11814ko0[] f51150b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC11814ko0 EF0;

    static {
        EnumC11814ko0 enumC11814ko0 = new EnumC11814ko0("LONG", 0);
        EnumC11814ko0 enumC11814ko02 = new EnumC11814ko0("SHORT", 1);
        EnumC11814ko0 enumC11814ko03 = new EnumC11814ko0("NARROW", 2);
        EnumC11814ko0 enumC11814ko04 = new EnumC11814ko0("UNDEFINED", 3);
        f51149a = enumC11814ko04;
        f51150b = new EnumC11814ko0[]{enumC11814ko0, enumC11814ko02, enumC11814ko03, enumC11814ko04};
    }

    public static EnumC11814ko0 valueOf(String str) {
        return (EnumC11814ko0) Enum.valueOf(EnumC11814ko0.class, str);
    }

    public static EnumC11814ko0[] values() {
        return (EnumC11814ko0[]) f51150b.clone();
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
