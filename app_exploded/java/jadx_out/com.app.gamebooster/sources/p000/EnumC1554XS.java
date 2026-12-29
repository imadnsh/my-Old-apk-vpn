package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: XS */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class EnumC1554XS {

    /* renamed from: b */
    public static final EnumC1554XS f17676b;

    /* renamed from: c */
    public static final EnumC1554XS f17677c;

    /* renamed from: d */
    public static final EnumC1554XS f17678d;

    /* renamed from: e */
    public static final EnumC1554XS f17679e;

    /* renamed from: f */
    public static final /* synthetic */ EnumC1554XS[] f17680f;

    /* renamed from: a */
    public final int f17681a;

    static {
        EnumC1554XS enumC1554XS = new EnumC1554XS("UNKNOWN", 0, 0);
        f17676b = enumC1554XS;
        EnumC1554XS enumC1554XS2 = new EnumC1554XS("PHONE", 1, 1);
        f17677c = enumC1554XS2;
        EnumC1554XS enumC1554XS3 = new EnumC1554XS("TABLET", 2, 2);
        f17678d = enumC1554XS3;
        EnumC1554XS enumC1554XS4 = new EnumC1554XS("DESKTOP", 3, 3);
        EnumC1554XS enumC1554XS5 = new EnumC1554XS("TV", 4, 4);
        f17679e = enumC1554XS5;
        EnumC1554XS[] enumC1554XSArr = {enumC1554XS, enumC1554XS2, enumC1554XS3, enumC1554XS4, enumC1554XS5};
        f17680f = enumC1554XSArr;
        LV1.m4405s(enumC1554XSArr);
    }

    public EnumC1554XS(String str, int i, int i2) {
        this.f17681a = i2;
    }

    public static EnumC1554XS valueOf(String str) {
        return (EnumC1554XS) Enum.valueOf(EnumC1554XS.class, str);
    }

    public static EnumC1554XS[] values() {
        return (EnumC1554XS[]) f17680f.clone();
    }
}
