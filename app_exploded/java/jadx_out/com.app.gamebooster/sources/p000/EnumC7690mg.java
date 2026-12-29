package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mg */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7690mg {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7690mg[] $VALUES;
    public static final EnumC7690mg APP_CLOSE;
    public static final EnumC7690mg APP_OPEN;
    public static final EnumC7690mg NOTIFICATION_CLICK;

    static {
        EnumC7690mg enumC7690mg = new EnumC7690mg("NOTIFICATION_CLICK", 0);
        NOTIFICATION_CLICK = enumC7690mg;
        EnumC7690mg enumC7690mg2 = new EnumC7690mg("APP_OPEN", 1);
        APP_OPEN = enumC7690mg2;
        EnumC7690mg enumC7690mg3 = new EnumC7690mg("APP_CLOSE", 2);
        APP_CLOSE = enumC7690mg3;
        EnumC7690mg[] enumC7690mgArr = {enumC7690mg, enumC7690mg2, enumC7690mg3};
        $VALUES = enumC7690mgArr;
        $ENTRIES = LV1.m4405s(enumC7690mgArr);
    }

    private EnumC7690mg(String str, int i) {
    }

    public static EnumC7690mg valueOf(String str) {
        return (EnumC7690mg) Enum.valueOf(EnumC7690mg.class, str);
    }

    public static EnumC7690mg[] values() {
        return (EnumC7690mg[]) $VALUES.clone();
    }
}
