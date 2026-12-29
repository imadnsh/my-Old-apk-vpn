package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mm0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC12134mm0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC12134mm0[] $VALUES;
    public static final EnumC12134mm0 MISSING;

    /* renamed from: OK */
    public static final EnumC12134mm0 f52728OK;
    public static final EnumC12134mm0 OUTDATED;

    static {
        EnumC12134mm0 enumC12134mm0 = new EnumC12134mm0("MISSING", 0);
        MISSING = enumC12134mm0;
        EnumC12134mm0 enumC12134mm02 = new EnumC12134mm0("OUTDATED", 1);
        OUTDATED = enumC12134mm02;
        EnumC12134mm0 enumC12134mm03 = new EnumC12134mm0("OK", 2);
        f52728OK = enumC12134mm03;
        EnumC12134mm0[] enumC12134mm0Arr = {enumC12134mm0, enumC12134mm02, enumC12134mm03};
        $VALUES = enumC12134mm0Arr;
        $ENTRIES = LV1.m4405s(enumC12134mm0Arr);
    }

    private EnumC12134mm0(String str, int i) {
    }

    public static EnumC12134mm0 valueOf(String str) {
        return (EnumC12134mm0) Enum.valueOf(EnumC12134mm0.class, str);
    }

    public static EnumC12134mm0[] values() {
        return (EnumC12134mm0[]) $VALUES.clone();
    }
}
