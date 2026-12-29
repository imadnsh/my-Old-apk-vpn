package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Ji0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC9156Ji0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC9156Ji0[] $VALUES;
    public static final EnumC9156Ji0 ALTER;
    public static final EnumC9156Ji0 CREATE;
    public static final EnumC9156Ji0 NONE;

    static {
        EnumC9156Ji0 enumC9156Ji0 = new EnumC9156Ji0("CREATE", 0);
        CREATE = enumC9156Ji0;
        EnumC9156Ji0 enumC9156Ji02 = new EnumC9156Ji0("ALTER", 1);
        ALTER = enumC9156Ji02;
        EnumC9156Ji0 enumC9156Ji03 = new EnumC9156Ji0("NONE", 2);
        NONE = enumC9156Ji03;
        EnumC9156Ji0[] enumC9156Ji0Arr = {enumC9156Ji0, enumC9156Ji02, enumC9156Ji03};
        $VALUES = enumC9156Ji0Arr;
        $ENTRIES = LV1.m4405s(enumC9156Ji0Arr);
    }

    private EnumC9156Ji0(String str, int i) {
    }

    public static EnumC9156Ji0 valueOf(String str) {
        return (EnumC9156Ji0) Enum.valueOf(EnumC9156Ji0.class, str);
    }

    public static EnumC9156Ji0[] values() {
        return (EnumC9156Ji0[]) $VALUES.clone();
    }
}
