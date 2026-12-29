package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class I40 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ I40[] $VALUES;
    public static final I40 PERMANENT;
    public static final I40 RETRYABLE;
    public static final I40 SUCCESS;

    static {
        I40 i40 = new I40("SUCCESS", 0);
        SUCCESS = i40;
        I40 i402 = new I40("RETRYABLE", 1);
        RETRYABLE = i402;
        I40 i403 = new I40("PERMANENT", 2);
        PERMANENT = i403;
        I40[] i40Arr = {i40, i402, i403};
        $VALUES = i40Arr;
        $ENTRIES = LV1.m4405s(i40Arr);
    }

    private I40(String str, int i) {
    }

    public static I40 valueOf(String str) {
        return (I40) Enum.valueOf(I40.class, str);
    }

    public static I40[] values() {
        return (I40[]) $VALUES.clone();
    }
}
