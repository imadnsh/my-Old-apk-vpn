package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TO1 {

    /* renamed from: a */
    public static final TO1 f14683a;

    /* renamed from: b */
    public static final TO1 f14684b;

    /* renamed from: c */
    public static final TO1 f14685c;

    /* renamed from: d */
    public static final /* synthetic */ TO1[] f14686d;

    static {
        TO1 to1 = new TO1("ANY", 0);
        f14683a = to1;
        TO1 to12 = new TO1("SECURE_SOFTWARE", 1);
        f14684b = to12;
        TO1 to13 = new TO1("SECURE_HARDWARE", 2);
        f14685c = to13;
        TO1[] to1Arr = {to1, to12, to13};
        f14686d = to1Arr;
        LV1.m4405s(to1Arr);
    }

    public static TO1 valueOf(String str) {
        return (TO1) Enum.valueOf(TO1.class, str);
    }

    public static TO1[] values() {
        return (TO1[]) f14686d.clone();
    }

    /* renamed from: a */
    public final boolean m6996a(TO1 to1) {
        AbstractC10379bz0.m10865q(to1, "threshold");
        return compareTo(to1) >= 0;
    }
}
