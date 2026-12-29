package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FN0 {

    /* renamed from: a */
    public static final FN0 f4188a;

    /* renamed from: b */
    public static final FN0 f4189b;

    /* renamed from: c */
    public static final FN0 f4190c;

    /* renamed from: d */
    public static final FN0 f4191d;

    /* renamed from: e */
    public static final FN0 f4192e;

    /* renamed from: f */
    public static final /* synthetic */ FN0[] f4193f;

    static {
        FN0 fn0 = new FN0("DESTROYED", 0);
        f4188a = fn0;
        FN0 fn02 = new FN0("INITIALIZED", 1);
        f4189b = fn02;
        FN0 fn03 = new FN0("CREATED", 2);
        f4190c = fn03;
        FN0 fn04 = new FN0("STARTED", 3);
        f4191d = fn04;
        FN0 fn05 = new FN0("RESUMED", 4);
        f4192e = fn05;
        FN0[] fn0Arr = {fn0, fn02, fn03, fn04, fn05};
        f4193f = fn0Arr;
        LV1.m4405s(fn0Arr);
    }

    public static FN0 valueOf(String str) {
        return (FN0) Enum.valueOf(FN0.class, str);
    }

    public static FN0[] values() {
        return (FN0[]) f4193f.clone();
    }

    /* renamed from: a */
    public final boolean m2258a(FN0 fn0) {
        return compareTo(fn0) >= 0;
    }
}
