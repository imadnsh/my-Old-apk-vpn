package io.sentry.android.replay;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: io.sentry.android.replay.t */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC7091t {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7091t[] $VALUES;
    public static final EnumC7091t INITIAL = new EnumC7091t("INITIAL", 0);
    public static final EnumC7091t STARTED = new EnumC7091t("STARTED", 1);
    public static final EnumC7091t RESUMED = new EnumC7091t("RESUMED", 2);
    public static final EnumC7091t PAUSED = new EnumC7091t("PAUSED", 3);
    public static final EnumC7091t STOPPED = new EnumC7091t("STOPPED", 4);
    public static final EnumC7091t CLOSED = new EnumC7091t("CLOSED", 5);

    private static final /* synthetic */ EnumC7091t[] $values() {
        return new EnumC7091t[]{INITIAL, STARTED, RESUMED, PAUSED, STOPPED, CLOSED};
    }

    static {
        EnumC7091t[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private EnumC7091t(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EnumC7091t valueOf(String str) {
        return (EnumC7091t) Enum.valueOf(EnumC7091t.class, str);
    }

    public static EnumC7091t[] values() {
        return (EnumC7091t[]) $VALUES.clone();
    }
}
