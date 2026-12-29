package p000;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Vo */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1445Vo {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC1445Vo[] $VALUES;
    public static final EnumC1445Vo BACKGROUND_WARNING;
    public static final EnumC1445Vo FOREGROUND_ANR;
    public static final EnumC1445Vo FROZEN_PROCESS;
    public static final EnumC1445Vo RESPONSIVE;

    static {
        EnumC1445Vo enumC1445Vo = new EnumC1445Vo("RESPONSIVE", 0);
        RESPONSIVE = enumC1445Vo;
        EnumC1445Vo enumC1445Vo2 = new EnumC1445Vo("FROZEN_PROCESS", 1);
        FROZEN_PROCESS = enumC1445Vo2;
        EnumC1445Vo enumC1445Vo3 = new EnumC1445Vo("FOREGROUND_ANR", 2);
        FOREGROUND_ANR = enumC1445Vo3;
        EnumC1445Vo enumC1445Vo4 = new EnumC1445Vo("BACKGROUND_WARNING", 3);
        BACKGROUND_WARNING = enumC1445Vo4;
        EnumC1445Vo[] enumC1445VoArr = {enumC1445Vo, enumC1445Vo2, enumC1445Vo3, enumC1445Vo4};
        $VALUES = enumC1445VoArr;
        $ENTRIES = LV1.m4405s(enumC1445VoArr);
    }

    private EnumC1445Vo(String str, int i) {
    }

    public static EnumC1445Vo valueOf(String str) {
        return (EnumC1445Vo) Enum.valueOf(EnumC1445Vo.class, str);
    }

    public static EnumC1445Vo[] values() {
        return (EnumC1445Vo[]) $VALUES.clone();
    }
}
