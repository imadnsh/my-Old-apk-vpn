package p000;

import java.util.Set;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Z50 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Z50[] $VALUES;
    public static final Z50 SDK_CUSTOM_LOGGING;
    public static final Z50 SDK_DEVICE_GESTURE_DISABLED;
    public static final Z50 SDK_EVENT_DEVICE_GESTURE;
    public static final Z50 SDK_IDENTITY_VERIFICATION;
    private final Y50 activationMode;
    private final String key;

    static {
        Y50 y50 = Y50.IMMEDIATE;
        Z50 z50 = new Z50("SDK_IDENTITY_VERIFICATION", 0, "sdk_identity_verification", y50);
        SDK_IDENTITY_VERIFICATION = z50;
        Z50 z502 = new Z50("SDK_CUSTOM_LOGGING", 1, "sdk_custom_logging", Y50.APP_STARTUP);
        SDK_CUSTOM_LOGGING = z502;
        Z50 z503 = new Z50("SDK_EVENT_DEVICE_GESTURE", 2, "sdk_event_device_gesture", y50);
        SDK_EVENT_DEVICE_GESTURE = z503;
        Z50 z504 = new Z50("SDK_DEVICE_GESTURE_DISABLED", 3, "sdk_device_gesture_disabled", y50);
        SDK_DEVICE_GESTURE_DISABLED = z504;
        Z50[] z50Arr = {z50, z502, z503, z504};
        $VALUES = z50Arr;
        $ENTRIES = LV1.m4405s(z50Arr);
    }

    private Z50(String str, int i, String str2, Y50 y50) {
        this.key = str2;
        this.activationMode = y50;
    }

    /* renamed from: b */
    public static EnumEntries m8812b() {
        return $ENTRIES;
    }

    public static Z50 valueOf(String str) {
        return (Z50) Enum.valueOf(Z50.class, str);
    }

    public static Z50[] values() {
        return (Z50[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final Y50 m8813a() {
        return this.activationMode;
    }

    /* renamed from: c */
    public final String m8814c() {
        return this.key;
    }

    /* renamed from: d */
    public final boolean m8815d(Set set) {
        return set.contains(this.key);
    }
}
