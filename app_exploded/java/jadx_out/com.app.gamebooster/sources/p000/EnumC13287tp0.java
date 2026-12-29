package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: tp0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC13287tp0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC13287tp0[] $VALUES;
    public static final EnumC13287tp0 SUBSCRIPTION;
    public static final EnumC13287tp0 USER;

    static {
        EnumC13287tp0 enumC13287tp0 = new EnumC13287tp0("USER", 0);
        USER = enumC13287tp0;
        EnumC13287tp0 enumC13287tp02 = new EnumC13287tp0("SUBSCRIPTION", 1);
        SUBSCRIPTION = enumC13287tp02;
        EnumC13287tp0[] enumC13287tp0Arr = {enumC13287tp0, enumC13287tp02};
        $VALUES = enumC13287tp0Arr;
        $ENTRIES = LV1.m4405s(enumC13287tp0Arr);
    }

    private EnumC13287tp0(String str, int i) {
    }

    public static EnumC13287tp0 valueOf(String str) {
        return (EnumC13287tp0) Enum.valueOf(EnumC13287tp0.class, str);
    }

    public static EnumC13287tp0[] values() {
        return (EnumC13287tp0[]) $VALUES.clone();
    }
}
