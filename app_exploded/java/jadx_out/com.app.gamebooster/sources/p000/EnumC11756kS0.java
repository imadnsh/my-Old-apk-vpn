package p000;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC11756kS0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11756kS0[] $VALUES;
    public static final C7536a Companion;
    public static final EnumC11756kS0 DEBUG;
    public static final EnumC11756kS0 ERROR;
    public static final EnumC11756kS0 FATAL;
    public static final EnumC11756kS0 INFO;
    public static final EnumC11756kS0 TRACE;
    public static final EnumC11756kS0 WARN;
    private final int severityNumber;
    private final String severityText;

    /* renamed from: kS0$a */
    public static final class C7536a {
        public /* synthetic */ C7536a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C7536a() {
        }
    }

    static {
        EnumC11756kS0 enumC11756kS0 = new EnumC11756kS0("TRACE", 0, 1, "TRACE");
        TRACE = enumC11756kS0;
        EnumC11756kS0 enumC11756kS02 = new EnumC11756kS0("DEBUG", 1, 5, "DEBUG");
        DEBUG = enumC11756kS02;
        EnumC11756kS0 enumC11756kS03 = new EnumC11756kS0("INFO", 2, 9, "INFO");
        INFO = enumC11756kS03;
        EnumC11756kS0 enumC11756kS04 = new EnumC11756kS0("WARN", 3, 13, "WARN");
        WARN = enumC11756kS04;
        EnumC11756kS0 enumC11756kS05 = new EnumC11756kS0("ERROR", 4, 17, "ERROR");
        ERROR = enumC11756kS05;
        EnumC11756kS0 enumC11756kS06 = new EnumC11756kS0("FATAL", 5, 21, "FATAL");
        FATAL = enumC11756kS06;
        EnumC11756kS0[] enumC11756kS0Arr = {enumC11756kS0, enumC11756kS02, enumC11756kS03, enumC11756kS04, enumC11756kS05, enumC11756kS06};
        $VALUES = enumC11756kS0Arr;
        $ENTRIES = LV1.m4405s(enumC11756kS0Arr);
        Companion = new C7536a(null);
    }

    private EnumC11756kS0(String str, int i, int i2, String str2) {
        this.severityNumber = i2;
        this.severityText = str2;
    }

    public static EnumC11756kS0 valueOf(String str) {
        return (EnumC11756kS0) Enum.valueOf(EnumC11756kS0.class, str);
    }

    public static EnumC11756kS0[] values() {
        return (EnumC11756kS0[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final int m31947a() {
        return this.severityNumber;
    }

    /* renamed from: b */
    public final String m31948b() {
        return this.severityText;
    }
}
