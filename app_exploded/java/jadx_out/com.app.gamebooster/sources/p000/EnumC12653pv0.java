package p000;

import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: pv0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC12653pv0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC12653pv0[] $VALUES;
    public static final C7925a Companion;
    public static final EnumC12653pv0 DIRECT;
    public static final EnumC12653pv0 DISABLED;
    public static final EnumC12653pv0 INDIRECT;
    public static final EnumC12653pv0 UNATTRIBUTED;

    /* renamed from: pv0$a */
    public static final class C7925a {
        public /* synthetic */ C7925a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public static EnumC12653pv0 m33445a(String str) {
            EnumC12653pv0 enumC12653pv0;
            if (str != null) {
                EnumC12653pv0[] values = EnumC12653pv0.values();
                int length = values.length - 1;
                if (length >= 0) {
                    while (true) {
                        int i = length - 1;
                        enumC12653pv0 = values[length];
                        if (E12.m1726m0(enumC12653pv0.name(), str, true)) {
                            break;
                        }
                        if (i < 0) {
                            break;
                        }
                        length = i;
                    }
                }
                enumC12653pv0 = null;
                if (enumC12653pv0 != null) {
                    return enumC12653pv0;
                }
            }
            return EnumC12653pv0.UNATTRIBUTED;
        }

        private C7925a() {
        }
    }

    static {
        EnumC12653pv0 enumC12653pv0 = new EnumC12653pv0("DIRECT", 0);
        DIRECT = enumC12653pv0;
        EnumC12653pv0 enumC12653pv02 = new EnumC12653pv0("INDIRECT", 1);
        INDIRECT = enumC12653pv02;
        EnumC12653pv0 enumC12653pv03 = new EnumC12653pv0("UNATTRIBUTED", 2);
        UNATTRIBUTED = enumC12653pv03;
        EnumC12653pv0 enumC12653pv04 = new EnumC12653pv0("DISABLED", 3);
        DISABLED = enumC12653pv04;
        EnumC12653pv0[] enumC12653pv0Arr = {enumC12653pv0, enumC12653pv02, enumC12653pv03, enumC12653pv04};
        $VALUES = enumC12653pv0Arr;
        $ENTRIES = LV1.m4405s(enumC12653pv0Arr);
        Companion = new C7925a(null);
    }

    private EnumC12653pv0(String str, int i) {
    }

    public static EnumC12653pv0 valueOf(String str) {
        return (EnumC12653pv0) Enum.valueOf(EnumC12653pv0.class, str);
    }

    public static EnumC12653pv0[] values() {
        return (EnumC12653pv0[]) $VALUES.clone();
    }
}
