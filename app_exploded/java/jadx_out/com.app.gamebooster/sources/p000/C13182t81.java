package p000;

import com.ironsource.InterfaceC5284s1;
import kotlin.enums.EnumEntries;

/* renamed from: t81, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C13182t81 {

    /* renamed from: a */
    public static final C13182t81 f57574a = new C13182t81();

    /* renamed from: b */
    public static final int f57575b = 3;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* renamed from: t81$a */
    public static final class EnumC8152a {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EnumC8152a[] $VALUES;
        public static final EnumC8152a CONFLICT;
        public static final EnumC8152a INVALID;
        public static final EnumC8152a MISSING;
        public static final EnumC8152a RETRYABLE;
        public static final EnumC8152a UNAUTHORIZED;

        static {
            EnumC8152a enumC8152a = new EnumC8152a("INVALID", 0);
            INVALID = enumC8152a;
            EnumC8152a enumC8152a2 = new EnumC8152a("RETRYABLE", 1);
            RETRYABLE = enumC8152a2;
            EnumC8152a enumC8152a3 = new EnumC8152a("UNAUTHORIZED", 2);
            UNAUTHORIZED = enumC8152a3;
            EnumC8152a enumC8152a4 = new EnumC8152a("MISSING", 3);
            MISSING = enumC8152a4;
            EnumC8152a enumC8152a5 = new EnumC8152a("CONFLICT", 4);
            CONFLICT = enumC8152a5;
            EnumC8152a[] enumC8152aArr = {enumC8152a, enumC8152a2, enumC8152a3, enumC8152a4, enumC8152a5};
            $VALUES = enumC8152aArr;
            $ENTRIES = LV1.m4405s(enumC8152aArr);
        }

        private EnumC8152a(String str, int i) {
        }

        public static EnumC8152a valueOf(String str) {
            return (EnumC8152a) Enum.valueOf(EnumC8152a.class, str);
        }

        public static EnumC8152a[] values() {
            return (EnumC8152a[]) $VALUES.clone();
        }
    }

    private C13182t81() {
    }

    /* renamed from: a */
    public static EnumC8152a m34582a(int i) {
        if (i == 409) {
            return EnumC8152a.CONFLICT;
        }
        if (i != 410) {
            if (i == 429) {
                return EnumC8152a.RETRYABLE;
            }
            switch (i) {
                case 400:
                case 402:
                    return EnumC8152a.INVALID;
                case InterfaceC5284s1.a.b.f37197b /* 401 */:
                case InterfaceC5284s1.a.b.f37198c /* 403 */:
                    return EnumC8152a.UNAUTHORIZED;
                case InterfaceC5284s1.a.b.f37199d /* 404 */:
                    break;
                default:
                    return EnumC8152a.RETRYABLE;
            }
        }
        return EnumC8152a.MISSING;
    }
}
