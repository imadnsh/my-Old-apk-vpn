package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class L22 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ L22[] $VALUES;
    public static final L22 EMAIL;
    public static final L22 PUSH;
    public static final L22 SMS;

    static {
        L22 l22 = new L22("EMAIL", 0);
        EMAIL = l22;
        L22 l222 = new L22("SMS", 1);
        SMS = l222;
        L22 l223 = new L22("PUSH", 2);
        PUSH = l223;
        L22[] l22Arr = {l22, l222, l223};
        $VALUES = l22Arr;
        $ENTRIES = LV1.m4405s(l22Arr);
    }

    private L22(String str, int i) {
    }

    public static L22 valueOf(String str) {
        return (L22) Enum.valueOf(L22.class, str);
    }

    public static L22[] values() {
        return (L22[]) $VALUES.clone();
    }
}
