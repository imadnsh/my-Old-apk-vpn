package p000;

import com.adapty.internal.data.serialization.BackendInternalErrorDeserializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: wo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC13773wo0 {

    /* renamed from: a */
    public static final EnumC13773wo0 f59976a;

    /* renamed from: b */
    public static final EnumC13773wo0 f59977b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC13773wo0[] f59978c;

    static {
        EnumC13773wo0 enumC13773wo0 = new EnumC13773wo0("SYMBOL", 0);
        f59976a = enumC13773wo0;
        EnumC13773wo0 enumC13773wo02 = new EnumC13773wo0("NARROWSYMBOL", 1);
        EnumC13773wo0 enumC13773wo03 = new EnumC13773wo0("CODE", 2);
        f59977b = enumC13773wo03;
        f59978c = new EnumC13773wo0[]{enumC13773wo0, enumC13773wo02, enumC13773wo03, new EnumC13773wo0("NAME", 3)};
    }

    public static EnumC13773wo0 valueOf(String str) {
        return (EnumC13773wo0) Enum.valueOf(EnumC13773wo0.class, str);
    }

    public static EnumC13773wo0[] values() {
        return (EnumC13773wo0[]) f59978c.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "symbol";
        }
        if (ordinal == 1) {
            return "narrowSymbol";
        }
        if (ordinal == 2) {
            return BackendInternalErrorDeserializer.CODE;
        }
        if (ordinal == 3) {
            return "name";
        }
        throw new IllegalArgumentException();
    }
}
