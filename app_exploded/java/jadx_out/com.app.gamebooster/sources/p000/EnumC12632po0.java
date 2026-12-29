package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: po0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC12632po0 {

    /* renamed from: a */
    public static final EnumC12632po0 f55106a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC12632po0[] f55107b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC12632po0 EF0;

    static {
        EnumC12632po0 enumC12632po0 = new EnumC12632po0("NUMERIC", 0);
        EnumC12632po0 enumC12632po02 = new EnumC12632po0("DIGIT2", 1);
        EnumC12632po0 enumC12632po03 = new EnumC12632po0("LONG", 2);
        EnumC12632po0 enumC12632po04 = new EnumC12632po0("SHORT", 3);
        EnumC12632po0 enumC12632po05 = new EnumC12632po0("NARROW", 4);
        EnumC12632po0 enumC12632po06 = new EnumC12632po0("UNDEFINED", 5);
        f55106a = enumC12632po06;
        f55107b = new EnumC12632po0[]{enumC12632po0, enumC12632po02, enumC12632po03, enumC12632po04, enumC12632po05, enumC12632po06};
    }

    public static EnumC12632po0 valueOf(String str) {
        return (EnumC12632po0) Enum.valueOf(EnumC12632po0.class, str);
    }

    public static EnumC12632po0[] values() {
        return (EnumC12632po0[]) f55107b.clone();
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
            return Constants.LONG;
        }
        if (ordinal == 3) {
            return "short";
        }
        if (ordinal == 4) {
            return "narrow";
        }
        if (ordinal == 5) {
            return "";
        }
        throw new IllegalArgumentException();
    }
}
