package p000;

import com.adjust.sdk.Constants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: vo0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC13610vo0 {

    /* renamed from: a */
    public static final EnumC13610vo0 f59346a;

    /* renamed from: b */
    public static final /* synthetic */ EnumC13610vo0[] f59347b;

    static {
        EnumC13610vo0 enumC13610vo0 = new EnumC13610vo0("SHORT", 0);
        f59346a = enumC13610vo0;
        f59347b = new EnumC13610vo0[]{enumC13610vo0, new EnumC13610vo0("LONG", 1)};
    }

    public static EnumC13610vo0 valueOf(String str) {
        return (EnumC13610vo0) Enum.valueOf(EnumC13610vo0.class, str);
    }

    public static EnumC13610vo0[] values() {
        return (EnumC13610vo0[]) f59347b.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "short";
        }
        if (ordinal == 1) {
            return Constants.LONG;
        }
        throw new IllegalArgumentException();
    }
}
