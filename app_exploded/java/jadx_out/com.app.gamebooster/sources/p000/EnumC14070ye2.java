package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ye2, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC14070ye2 {

    /* renamed from: a */
    public static final EnumC14070ye2 f61311a;

    /* renamed from: b */
    public static final EnumC14070ye2 f61312b;

    /* renamed from: c */
    public static final EnumC14070ye2 f61313c;

    /* renamed from: d */
    public static final /* synthetic */ EnumC14070ye2[] f61314d;

    static {
        EnumC14070ye2 enumC14070ye2 = new EnumC14070ye2("ContinueTraversal", 0);
        f61311a = enumC14070ye2;
        EnumC14070ye2 enumC14070ye22 = new EnumC14070ye2("SkipSubtreeAndContinueTraversal", 1);
        f61312b = enumC14070ye22;
        EnumC14070ye2 enumC14070ye23 = new EnumC14070ye2("CancelTraversal", 2);
        f61313c = enumC14070ye23;
        EnumC14070ye2[] enumC14070ye2Arr = {enumC14070ye2, enumC14070ye22, enumC14070ye23};
        f61314d = enumC14070ye2Arr;
        LV1.m4405s(enumC14070ye2Arr);
    }

    public static EnumC14070ye2 valueOf(String str) {
        return (EnumC14070ye2) Enum.valueOf(EnumC14070ye2.class, str);
    }

    public static EnumC14070ye2[] values() {
        return (EnumC14070ye2[]) f61314d.clone();
    }
}
