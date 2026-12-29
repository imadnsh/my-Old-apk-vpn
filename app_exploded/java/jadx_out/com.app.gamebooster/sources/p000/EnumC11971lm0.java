package p000;

import com.ironsource.C5126m4;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: lm0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class EnumC11971lm0 {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EnumC11971lm0[] $VALUES;
    public static final EnumC11971lm0 Android;
    public static final EnumC11971lm0 Fire;
    public static final EnumC11971lm0 Huawei;
    private final int value;

    static {
        EnumC11971lm0 enumC11971lm0 = new EnumC11971lm0("Fire", 0, 2);
        Fire = enumC11971lm0;
        EnumC11971lm0 enumC11971lm02 = new EnumC11971lm0(C5126m4.f35738d, 1, 1);
        Android = enumC11971lm02;
        EnumC11971lm0 enumC11971lm03 = new EnumC11971lm0("Huawei", 2, 13);
        Huawei = enumC11971lm03;
        EnumC11971lm0[] enumC11971lm0Arr = {enumC11971lm0, enumC11971lm02, enumC11971lm03};
        $VALUES = enumC11971lm0Arr;
        $ENTRIES = LV1.m4405s(enumC11971lm0Arr);
    }

    private EnumC11971lm0(String str, int i, int i2) {
        this.value = i2;
    }

    public static EnumC11971lm0 valueOf(String str) {
        return (EnumC11971lm0) Enum.valueOf(EnumC11971lm0.class, str);
    }

    public static EnumC11971lm0[] values() {
        return (EnumC11971lm0[]) $VALUES.clone();
    }

    /* renamed from: a */
    public final int m32318a() {
        return this.value;
    }
}
