package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class M01 {

    /* renamed from: b */
    public static final /* synthetic */ M01[] f9101b;

    /* renamed from: c */
    public static final /* synthetic */ C13486v10 f9102c;

    /* renamed from: a */
    public final C8343w2 f9103a;

    static {
        M01[] m01Arr = {new M01("FINAL", 0, 0), new M01("OPEN", 1, 1), new M01("ABSTRACT", 2, 2), new M01("SEALED", 3, 3)};
        f9101b = m01Arr;
        f9102c = LV1.m4405s(m01Arr);
    }

    public M01(String str, int i, int i2) {
        R80 r80 = T80.f14469e;
        AbstractC10379bz0.m10864p(r80, "MODALITY");
        this.f9103a = new C8343w2(r80, i2);
    }

    public static M01 valueOf(String str) {
        return (M01) Enum.valueOf(M01.class, str);
    }

    public static M01[] values() {
        return (M01[]) f9101b.clone();
    }
}
