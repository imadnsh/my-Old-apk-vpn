package p000;

import com.adapty.p007ui.internal.p008ui.element.TextProgressElementKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ao0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC8682Ao0 {

    /* renamed from: a */
    public static final EnumC8682Ao0 f517a;

    /* renamed from: b */
    public static final EnumC8682Ao0 f518b;

    /* renamed from: c */
    public static final EnumC8682Ao0 f519c;

    /* renamed from: d */
    public static final EnumC8682Ao0 f520d;

    /* renamed from: e */
    public static final /* synthetic */ EnumC8682Ao0[] f521e;

    static {
        EnumC8682Ao0 enumC8682Ao0 = new EnumC8682Ao0("DECIMAL", 0);
        f517a = enumC8682Ao0;
        EnumC8682Ao0 enumC8682Ao02 = new EnumC8682Ao0(TextProgressElementKt.PERCENT_TAG, 1);
        f518b = enumC8682Ao02;
        EnumC8682Ao0 enumC8682Ao03 = new EnumC8682Ao0("CURRENCY", 2);
        f519c = enumC8682Ao03;
        EnumC8682Ao0 enumC8682Ao04 = new EnumC8682Ao0("UNIT", 3);
        f520d = enumC8682Ao04;
        f521e = new EnumC8682Ao0[]{enumC8682Ao0, enumC8682Ao02, enumC8682Ao03, enumC8682Ao04};
    }

    public static EnumC8682Ao0 valueOf(String str) {
        return (EnumC8682Ao0) Enum.valueOf(EnumC8682Ao0.class, str);
    }

    public static EnumC8682Ao0[] values() {
        return (EnumC8682Ao0[]) f521e.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        int ordinal = ordinal();
        if (ordinal == 0) {
            return "decimal";
        }
        if (ordinal == 1) {
            return "percent";
        }
        if (ordinal == 2) {
            return "currency";
        }
        if (ordinal == 3) {
            return "unit";
        }
        throw new IllegalArgumentException();
    }
}
