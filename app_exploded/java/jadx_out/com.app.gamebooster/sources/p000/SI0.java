package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SI0 {

    /* renamed from: a */
    public static final C8364wN f13774a;

    /* renamed from: b */
    public static final SI0 f13775b;

    /* renamed from: c */
    public static final SI0 f13776c;

    /* renamed from: d */
    public static final SI0 f13777d;

    /* renamed from: e */
    public static final /* synthetic */ SI0[] f13778e;

    static {
        SI0 si0 = new SI0("CREATE", 0);
        f13775b = si0;
        SI0 si02 = new SI0("UPDATE", 1);
        f13776c = si02;
        SI0 si03 = new SI0("DELETE", 2);
        f13777d = si03;
        SI0[] si0Arr = {si0, si02, si03};
        f13778e = si0Arr;
        LV1.m4405s(si0Arr);
        f13774a = new C8364wN(27);
        YM0[] ym0Arr = YM0.f18507a;
    }

    public static SI0 valueOf(String str) {
        return (SI0) Enum.valueOf(SI0.class, str);
    }

    public static SI0[] values() {
        return (SI0[]) f13778e.clone();
    }
}
