package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: sv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class EnumC13142sv0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13142sv0[] $VALUES;
    public static final EnumC13142sv0 FAILED;
    public static final EnumC13142sv0 IN_PROGRESS;
    public static final EnumC13142sv0 NOT_STARTED;
    public static final EnumC13142sv0 SUCCESS;

    static {
        EnumC13142sv0 enumC13142sv0 = new EnumC13142sv0("NOT_STARTED", 0);
        NOT_STARTED = enumC13142sv0;
        EnumC13142sv0 enumC13142sv02 = new EnumC13142sv0("IN_PROGRESS", 1);
        IN_PROGRESS = enumC13142sv02;
        EnumC13142sv0 enumC13142sv03 = new EnumC13142sv0("SUCCESS", 2);
        SUCCESS = enumC13142sv03;
        EnumC13142sv0 enumC13142sv04 = new EnumC13142sv0("FAILED", 3);
        FAILED = enumC13142sv04;
        EnumC13142sv0[] enumC13142sv0Arr = {enumC13142sv0, enumC13142sv02, enumC13142sv03, enumC13142sv04};
        $VALUES = enumC13142sv0Arr;
        $ENTRIES = LV1.m4405s(enumC13142sv0Arr);
    }

    private EnumC13142sv0(String str, int i) {
    }

    public static EnumC13142sv0 valueOf(String str) {
        return (EnumC13142sv0) Enum.valueOf(EnumC13142sv0.class, str);
    }

    public static EnumC13142sv0[] values() {
        return (EnumC13142sv0[]) $VALUES.clone();
    }
}
