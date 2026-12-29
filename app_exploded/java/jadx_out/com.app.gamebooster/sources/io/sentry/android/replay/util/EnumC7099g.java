package io.sentry.android.replay.util;

import kotlin.enums.EnumEntries;
import p000.LV1;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: io.sentry.android.replay.util.g */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC7099g {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC7099g[] $VALUES;
    public static final EnumC7099g SOC_MODEL = new EnumC7099g("SOC_MODEL", 0);
    public static final EnumC7099g SOC_MANUFACTURER = new EnumC7099g("SOC_MANUFACTURER", 1);

    private static final /* synthetic */ EnumC7099g[] $values() {
        return new EnumC7099g[]{SOC_MODEL, SOC_MANUFACTURER};
    }

    static {
        EnumC7099g[] $values = $values();
        $VALUES = $values;
        $ENTRIES = LV1.m4405s($values);
    }

    private EnumC7099g(String str, int i) {
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static EnumC7099g valueOf(String str) {
        return (EnumC7099g) Enum.valueOf(EnumC7099g.class, str);
    }

    public static EnumC7099g[] values() {
        return (EnumC7099g[]) $VALUES.clone();
    }
}
