package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Mp2 {

    /* renamed from: b */
    public static final /* synthetic */ Mp2[] f9674b;

    /* renamed from: c */
    public static final /* synthetic */ C13486v10 f9675c;

    /* renamed from: a */
    public final C8343w2 f9676a;

    static {
        Mp2[] mp2Arr = {new Mp2("INTERNAL", 0, 0), new Mp2("PRIVATE", 1, 1), new Mp2("PROTECTED", 2, 2), new Mp2("PUBLIC", 3, 3), new Mp2("PRIVATE_TO_THIS", 4, 4), new Mp2("LOCAL", 5, 5)};
        f9674b = mp2Arr;
        f9675c = LV1.m4405s(mp2Arr);
    }

    public Mp2(String str, int i, int i2) {
        R80 r80 = T80.f14468d;
        AbstractC10379bz0.m10864p(r80, "VISIBILITY");
        this.f9676a = new C8343w2(r80, i2);
    }

    public static Mp2 valueOf(String str) {
        return (Mp2) Enum.valueOf(Mp2.class, str);
    }

    public static Mp2[] values() {
        return (Mp2[]) f9674b.clone();
    }
}
