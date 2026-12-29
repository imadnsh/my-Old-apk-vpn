package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Yb1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC9952Yb1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC9952Yb1[] $VALUES;
    public static final EnumC9952Yb1 GROUP_REGROUP;
    public static final EnumC9952Yb1 SHADE_RESTORE;

    static {
        EnumC9952Yb1 enumC9952Yb1 = new EnumC9952Yb1("SHADE_RESTORE", 0);
        SHADE_RESTORE = enumC9952Yb1;
        EnumC9952Yb1 enumC9952Yb12 = new EnumC9952Yb1("GROUP_REGROUP", 1);
        GROUP_REGROUP = enumC9952Yb12;
        EnumC9952Yb1[] enumC9952Yb1Arr = {enumC9952Yb1, enumC9952Yb12};
        $VALUES = enumC9952Yb1Arr;
        $ENTRIES = LV1.m4405s(enumC9952Yb1Arr);
    }

    private EnumC9952Yb1(String str, int i) {
    }

    public static EnumC9952Yb1 valueOf(String str) {
        return (EnumC9952Yb1) Enum.valueOf(EnumC9952Yb1.class, str);
    }

    public static EnumC9952Yb1[] values() {
        return (EnumC9952Yb1[]) $VALUES.clone();
    }
}
