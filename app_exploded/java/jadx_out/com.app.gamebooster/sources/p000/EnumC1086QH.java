package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: QH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1086QH {

    /* renamed from: a */
    public static final EnumC1086QH f12381a;

    /* renamed from: b */
    public static final EnumC1086QH f12382b;

    /* renamed from: c */
    public static final /* synthetic */ EnumC1086QH[] f12383c;

    static {
        EnumC1086QH enumC1086QH = new EnumC1086QH("ENCRYPT", 0);
        f12381a = enumC1086QH;
        EnumC1086QH enumC1086QH2 = new EnumC1086QH("DECRYPT", 1);
        f12382b = enumC1086QH2;
        EnumC1086QH[] enumC1086QHArr = {enumC1086QH, enumC1086QH2};
        f12383c = enumC1086QHArr;
        LV1.m4405s(enumC1086QHArr);
    }

    public static EnumC1086QH valueOf(String str) {
        return (EnumC1086QH) Enum.valueOf(EnumC1086QH.class, str);
    }

    public static EnumC1086QH[] values() {
        return (EnumC1086QH[]) f12383c.clone();
    }
}
