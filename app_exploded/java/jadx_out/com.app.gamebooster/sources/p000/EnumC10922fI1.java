package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fI1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class EnumC10922fI1 {

    /* renamed from: b */
    public static final EnumC10922fI1 f44872b;

    /* renamed from: c */
    public static final EnumC10922fI1 f44873c;

    /* renamed from: d */
    public static final EnumC10922fI1 f44874d;

    /* renamed from: e */
    public static final EnumC10922fI1 f44875e;

    /* renamed from: f */
    public static final EnumC10922fI1 f44876f;

    /* renamed from: g */
    public static final EnumC10922fI1 f44877g;

    /* renamed from: h */
    public static final EnumC10922fI1 f44878h;

    /* renamed from: i */
    public static final /* synthetic */ EnumC10922fI1[] f44879i;

    /* renamed from: a */
    public final int f44880a;

    static {
        EnumC10922fI1 enumC10922fI1 = new EnumC10922fI1("INITIALIZED", 0, 0);
        f44872b = enumC10922fI1;
        EnumC10922fI1 enumC10922fI12 = new EnumC10922fI1("STARTED", 1, 1);
        f44873c = enumC10922fI12;
        EnumC10922fI1 enumC10922fI13 = new EnumC10922fI1("RESPONSE_RECEIVED", 2, 2);
        f44874d = enumC10922fI13;
        EnumC10922fI1 enumC10922fI14 = new EnumC10922fI1("BODY_COMPLETED", 3, 3);
        f44875e = enumC10922fI14;
        EnumC10922fI1 enumC10922fI15 = new EnumC10922fI1("BODY_STREAMING_STARTED", 4, 4);
        f44876f = enumC10922fI15;
        EnumC10922fI1 enumC10922fI16 = new EnumC10922fI1("BODY_STREAMING_CANCELED", 5, 5);
        f44877g = enumC10922fI16;
        EnumC10922fI1 enumC10922fI17 = new EnumC10922fI1("ERROR_RECEIVED", 6, 6);
        f44878h = enumC10922fI17;
        EnumC10922fI1[] enumC10922fI1Arr = {enumC10922fI1, enumC10922fI12, enumC10922fI13, enumC10922fI14, enumC10922fI15, enumC10922fI16, enumC10922fI17};
        f44879i = enumC10922fI1Arr;
        LV1.m4405s(enumC10922fI1Arr);
    }

    public EnumC10922fI1(String str, int i, int i2) {
        this.f44880a = i2;
    }

    public static EnumC10922fI1 valueOf(String str) {
        return (EnumC10922fI1) Enum.valueOf(EnumC10922fI1.class, str);
    }

    public static EnumC10922fI1[] values() {
        return (EnumC10922fI1[]) f44879i.clone();
    }
}
