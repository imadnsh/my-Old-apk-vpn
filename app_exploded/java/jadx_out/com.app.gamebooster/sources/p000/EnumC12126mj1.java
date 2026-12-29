package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mj1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class EnumC12126mj1 {

    /* renamed from: a */
    public static final EnumC12126mj1 f52655a;

    /* renamed from: b */
    public static final EnumC12126mj1 f52656b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC12126mj1[] f52657c;

    static {
        EnumC12126mj1 enumC12126mj1 = new EnumC12126mj1("START_ONLY", 0);
        f52655a = enumC12126mj1;
        EnumC12126mj1 enumC12126mj12 = new EnumC12126mj1("START_AND_END", 1);
        f52656b = enumC12126mj12;
        EnumC12126mj1[] enumC12126mj1Arr = {enumC12126mj1, enumC12126mj12};
        f52657c = enumC12126mj1Arr;
        LV1.m4405s(enumC12126mj1Arr);
    }

    public static EnumC12126mj1 valueOf(String str) {
        return (EnumC12126mj1) Enum.valueOf(EnumC12126mj1.class, str);
    }

    public static EnumC12126mj1[] values() {
        return (EnumC12126mj1[]) f52657c.clone();
    }
}
