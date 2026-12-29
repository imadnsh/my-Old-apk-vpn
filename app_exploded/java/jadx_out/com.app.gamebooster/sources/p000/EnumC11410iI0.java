package p000;

import java.util.LinkedHashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: iI0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC11410iI0 {

    /* renamed from: b */
    public static final C10381bz2 f47030b;

    /* renamed from: c */
    public static final LinkedHashMap f47031c;

    /* renamed from: d */
    public static final EnumC11410iI0 f47032d;

    /* renamed from: e */
    public static final EnumC11410iI0 f47033e;

    /* renamed from: f */
    public static final EnumC11410iI0 f47034f;

    /* renamed from: g */
    public static final EnumC11410iI0 f47035g;

    /* renamed from: h */
    public static final EnumC11410iI0 f47036h;

    /* renamed from: i */
    public static final EnumC11410iI0 f47037i;

    /* renamed from: j */
    public static final /* synthetic */ EnumC11410iI0[] f47038j;

    /* renamed from: a */
    public final int f47039a;

    static {
        EnumC11410iI0 enumC11410iI0 = new EnumC11410iI0("UNKNOWN", 0, 0);
        f47032d = enumC11410iI0;
        EnumC11410iI0 enumC11410iI02 = new EnumC11410iI0("CLASS", 1, 1);
        f47033e = enumC11410iI02;
        EnumC11410iI0 enumC11410iI03 = new EnumC11410iI0("FILE_FACADE", 2, 2);
        f47034f = enumC11410iI03;
        EnumC11410iI0 enumC11410iI04 = new EnumC11410iI0("SYNTHETIC_CLASS", 3, 3);
        f47035g = enumC11410iI04;
        EnumC11410iI0 enumC11410iI05 = new EnumC11410iI0("MULTIFILE_CLASS", 4, 4);
        f47036h = enumC11410iI05;
        EnumC11410iI0 enumC11410iI06 = new EnumC11410iI0("MULTIFILE_CLASS_PART", 5, 5);
        f47037i = enumC11410iI06;
        EnumC11410iI0[] enumC11410iI0Arr = {enumC11410iI0, enumC11410iI02, enumC11410iI03, enumC11410iI04, enumC11410iI05, enumC11410iI06};
        f47038j = enumC11410iI0Arr;
        LV1.m4405s(enumC11410iI0Arr);
        f47030b = new C10381bz2(26);
        EnumC11410iI0[] values = values();
        int m29786e0 = AbstractC11112gW0.m29786e0(values.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0 < 16 ? 16 : m29786e0);
        for (EnumC11410iI0 enumC11410iI07 : values) {
            linkedHashMap.put(Integer.valueOf(enumC11410iI07.f47039a), enumC11410iI07);
        }
        f47031c = linkedHashMap;
    }

    public EnumC11410iI0(String str, int i, int i2) {
        this.f47039a = i2;
    }

    public static EnumC11410iI0 valueOf(String str) {
        return (EnumC11410iI0) Enum.valueOf(EnumC11410iI0.class, str);
    }

    public static EnumC11410iI0[] values() {
        return (EnumC11410iI0[]) f47038j.clone();
    }
}
