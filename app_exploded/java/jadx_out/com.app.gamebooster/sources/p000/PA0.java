package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PA0 {

    /* renamed from: a */
    public static final PA0 f11382a;

    /* renamed from: b */
    public static final PA0 f11383b;

    /* renamed from: c */
    public static final PA0 f11384c;

    /* renamed from: d */
    public static final /* synthetic */ PA0[] f11385d;

    static {
        PA0 pa0 = new PA0("INFLEXIBLE", 0);
        f11382a = pa0;
        PA0 pa02 = new PA0("FLEXIBLE_UPPER_BOUND", 1);
        f11383b = pa02;
        PA0 pa03 = new PA0("FLEXIBLE_LOWER_BOUND", 2);
        f11384c = pa03;
        PA0[] pa0Arr = {pa0, pa02, pa03};
        f11385d = pa0Arr;
        LV1.m4405s(pa0Arr);
    }

    public static PA0 valueOf(String str) {
        return (PA0) Enum.valueOf(PA0.class, str);
    }

    public static PA0[] values() {
        return (PA0[]) f11385d.clone();
    }
}
