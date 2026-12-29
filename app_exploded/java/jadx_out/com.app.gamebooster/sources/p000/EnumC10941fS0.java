package p000;

import java.util.Locale;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fS0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC10941fS0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC10941fS0[] $VALUES;
    public static final C6565a Companion;
    public static final EnumC10941fS0 DEBUG;
    public static final EnumC10941fS0 ERROR;
    public static final EnumC10941fS0 FATAL;
    public static final EnumC10941fS0 INFO;
    public static final EnumC10941fS0 NONE;
    public static final EnumC10941fS0 VERBOSE;
    public static final EnumC10941fS0 WARN;

    /* renamed from: fS0$a */
    public static final class C6565a {
        public /* synthetic */ C6565a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static EnumC10941fS0 m29428a(String str) {
            if (str == null) {
                return null;
            }
            try {
                String upperCase = str.toUpperCase(Locale.ROOT);
                AbstractC10379bz0.m10864p(upperCase, "toUpperCase(...)");
                return EnumC10941fS0.valueOf(upperCase);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        private C6565a() {
        }
    }

    static {
        EnumC10941fS0 enumC10941fS0 = new EnumC10941fS0("NONE", 0);
        NONE = enumC10941fS0;
        EnumC10941fS0 enumC10941fS02 = new EnumC10941fS0("FATAL", 1);
        FATAL = enumC10941fS02;
        EnumC10941fS0 enumC10941fS03 = new EnumC10941fS0("ERROR", 2);
        ERROR = enumC10941fS03;
        EnumC10941fS0 enumC10941fS04 = new EnumC10941fS0("WARN", 3);
        WARN = enumC10941fS04;
        EnumC10941fS0 enumC10941fS05 = new EnumC10941fS0("INFO", 4);
        INFO = enumC10941fS05;
        EnumC10941fS0 enumC10941fS06 = new EnumC10941fS0("DEBUG", 5);
        DEBUG = enumC10941fS06;
        EnumC10941fS0 enumC10941fS07 = new EnumC10941fS0("VERBOSE", 6);
        VERBOSE = enumC10941fS07;
        EnumC10941fS0[] enumC10941fS0Arr = {enumC10941fS0, enumC10941fS02, enumC10941fS03, enumC10941fS04, enumC10941fS05, enumC10941fS06, enumC10941fS07};
        $VALUES = enumC10941fS0Arr;
        $ENTRIES = LV1.m4405s(enumC10941fS0Arr);
        Companion = new C6565a(null);
    }

    private EnumC10941fS0(String str, int i) {
    }

    public static EnumC10941fS0 valueOf(String str) {
        return (EnumC10941fS0) Enum.valueOf(EnumC10941fS0.class, str);
    }

    public static EnumC10941fS0[] values() {
        return (EnumC10941fS0[]) $VALUES.clone();
    }
}
