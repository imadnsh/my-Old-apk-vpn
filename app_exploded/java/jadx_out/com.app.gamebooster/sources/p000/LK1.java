package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class LK1 {

    /* renamed from: a */
    public static final LK1 f8628a;

    /* renamed from: b */
    public static final LK1 f8629b;

    /* renamed from: c */
    public static final LK1 f8630c;

    /* renamed from: d */
    public static final /* synthetic */ LK1[] f8631d;

    static {
        LK1 lk1 = new LK1("OFF", 0);
        f8628a = lk1;
        LK1 lk12 = new LK1("ADDITIVE", 1);
        f8629b = lk12;
        LK1 lk13 = new LK1("MAXIMUM", 2);
        f8630c = lk13;
        LK1[] lk1Arr = {lk1, lk12, lk13};
        f8631d = lk1Arr;
        LV1.m4405s(lk1Arr);
    }

    public static LK1 valueOf(String str) {
        return (LK1) Enum.valueOf(LK1.class, str);
    }

    public static LK1[] values() {
        return (LK1[]) f8631d.clone();
    }
}
