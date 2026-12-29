package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: so0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC13121so0 {

    /* renamed from: a */
    public static final EnumC13121so0 f57229a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC13121so0[] f57230b;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC13121so0 EF0;

    static {
        EnumC13121so0 enumC13121so0 = new EnumC13121so0("LONG", 0);
        EnumC13121so0 enumC13121so02 = new EnumC13121so0("LONGOFFSET", 1);
        EnumC13121so0 enumC13121so03 = new EnumC13121so0("LONGGENERIC", 2);
        EnumC13121so0 enumC13121so04 = new EnumC13121so0("SHORT", 3);
        EnumC13121so0 enumC13121so05 = new EnumC13121so0("SHORTOFFSET", 4);
        EnumC13121so0 enumC13121so06 = new EnumC13121so0("SHORTGENERIC", 5);
        EnumC13121so0 enumC13121so07 = new EnumC13121so0("UNDEFINED", 6);
        f57229a = enumC13121so07;
        f57230b = new EnumC13121so0[]{enumC13121so0, enumC13121so02, enumC13121so03, enumC13121so04, enumC13121so05, enumC13121so06, enumC13121so07};
    }

    public static EnumC13121so0 valueOf(String str) {
        return (EnumC13121so0) Enum.valueOf(EnumC13121so0.class, str);
    }

    public static EnumC13121so0[] values() {
        return (EnumC13121so0[]) f57230b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (ordinal()) {
            case 0:
                return Constants.LONG;
            case 1:
                return "longOffset";
            case 2:
                return "longGeneric";
            case 3:
                return "short";
            case 4:
                return "shortOffset";
            case 5:
                return "shortGeneric";
            case 6:
                return "";
            default:
                throw new IllegalArgumentException();
        }
    }
}
