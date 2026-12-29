package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class FM1 {

    /* renamed from: a */
    public static final FM1 f4182a;

    /* renamed from: b */
    public static final FM1 f4183b;

    /* renamed from: c */
    public static final FM1 f4184c;

    /* renamed from: d */
    public static final /* synthetic */ FM1[] f4185d;

    static {
        FM1 fm1 = new FM1("INITIALIZED", 0);
        f4182a = fm1;
        FM1 fm12 = new FM1("START_DISPATCHED", 1);
        f4183b = fm12;
        FM1 fm13 = new FM1("END_DISPATCHED", 2);
        f4184c = fm13;
        FM1[] fm1Arr = {fm1, fm12, fm13};
        f4185d = fm1Arr;
        LV1.m4405s(fm1Arr);
    }

    public static FM1 valueOf(String str) {
        return (FM1) Enum.valueOf(FM1.class, str);
    }

    public static FM1[] values() {
        return (FM1[]) f4185d.clone();
    }
}
