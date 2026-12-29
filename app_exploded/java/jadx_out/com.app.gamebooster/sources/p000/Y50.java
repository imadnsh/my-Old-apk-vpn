package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Y50 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Y50[] $VALUES;
    public static final Y50 APP_STARTUP;
    public static final Y50 IMMEDIATE;

    static {
        Y50 y50 = new Y50("IMMEDIATE", 0);
        IMMEDIATE = y50;
        Y50 y502 = new Y50("APP_STARTUP", 1);
        APP_STARTUP = y502;
        Y50[] y50Arr = {y50, y502};
        $VALUES = y50Arr;
        $ENTRIES = LV1.m4405s(y50Arr);
    }

    private Y50(String str, int i) {
    }

    public static Y50 valueOf(String str) {
        return (Y50) Enum.valueOf(Y50.class, str);
    }

    public static Y50[] values() {
        return (Y50[]) $VALUES.clone();
    }
}
