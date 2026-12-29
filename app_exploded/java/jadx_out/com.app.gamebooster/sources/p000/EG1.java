package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EG1 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EG1[] $VALUES;
    public static final EG1 EMPTY_BODY;
    public static final EG1 INVALID_APP_ID;
    public static final EG1 INVALID_JSON;
    public static final EG1 INVALID_SDK_VERSION;
    public static final EG1 NON_SUCCESS_HTTP;

    static {
        EG1 eg1 = new EG1("INVALID_APP_ID", 0);
        INVALID_APP_ID = eg1;
        EG1 eg12 = new EG1("INVALID_SDK_VERSION", 1);
        INVALID_SDK_VERSION = eg12;
        EG1 eg13 = new EG1("NON_SUCCESS_HTTP", 2);
        NON_SUCCESS_HTTP = eg13;
        EG1 eg14 = new EG1("EMPTY_BODY", 3);
        EMPTY_BODY = eg14;
        EG1 eg15 = new EG1("INVALID_JSON", 4);
        INVALID_JSON = eg15;
        EG1[] eg1Arr = {eg1, eg12, eg13, eg14, eg15};
        $VALUES = eg1Arr;
        $ENTRIES = LV1.m4405s(eg1Arr);
    }

    private EG1(String str, int i) {
    }

    public static EG1 valueOf(String str) {
        return (EG1) Enum.valueOf(EG1.class, str);
    }

    public static EG1[] values() {
        return (EG1[]) $VALUES.clone();
    }
}
