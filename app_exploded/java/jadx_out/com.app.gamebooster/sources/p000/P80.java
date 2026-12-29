package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P80 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ P80[] $VALUES;
    public static final P80 DISABLES;
    public static final P80 ENABLES;

    static {
        P80 p80 = new P80("ENABLES", 0);
        ENABLES = p80;
        P80 p802 = new P80("DISABLES", 1);
        DISABLES = p802;
        P80[] p80Arr = {p80, p802};
        $VALUES = p80Arr;
        $ENTRIES = LV1.m4405s(p80Arr);
    }

    private P80(String str, int i) {
    }

    public static P80 valueOf(String str) {
        return (P80) Enum.valueOf(P80.class, str);
    }

    public static P80[] values() {
        return (P80[]) $VALUES.clone();
    }
}
