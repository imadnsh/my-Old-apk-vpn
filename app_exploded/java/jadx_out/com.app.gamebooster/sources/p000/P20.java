package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class P20 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ P20[] $VALUES;
    public static final P20 FAIL_CONFLICT;
    public static final P20 FAIL_NORETRY;
    public static final P20 FAIL_PAUSE_OPREPO;
    public static final P20 FAIL_RETRY;
    public static final P20 FAIL_UNAUTHORIZED;
    public static final P20 SUCCESS;
    public static final P20 SUCCESS_STARTING_ONLY;

    static {
        P20 p20 = new P20("SUCCESS", 0);
        SUCCESS = p20;
        P20 p202 = new P20("SUCCESS_STARTING_ONLY", 1);
        SUCCESS_STARTING_ONLY = p202;
        P20 p203 = new P20("FAIL_RETRY", 2);
        FAIL_RETRY = p203;
        P20 p204 = new P20("FAIL_NORETRY", 3);
        FAIL_NORETRY = p204;
        P20 p205 = new P20("FAIL_UNAUTHORIZED", 4);
        FAIL_UNAUTHORIZED = p205;
        P20 p206 = new P20("FAIL_CONFLICT", 5);
        FAIL_CONFLICT = p206;
        P20 p207 = new P20("FAIL_PAUSE_OPREPO", 6);
        FAIL_PAUSE_OPREPO = p207;
        P20[] p20Arr = {p20, p202, p203, p204, p205, p206, p207};
        $VALUES = p20Arr;
        $ENTRIES = LV1.m4405s(p20Arr);
    }

    private P20(String str, int i) {
    }

    public static P20 valueOf(String str) {
        return (P20) Enum.valueOf(P20.class, str);
    }

    public static P20[] values() {
        return (P20[]) $VALUES.clone();
    }
}
