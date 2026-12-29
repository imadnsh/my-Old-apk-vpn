package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class A20 {

    /* renamed from: a */
    public static final A20 f14a;

    /* renamed from: b */
    public static final A20 f15b;

    /* renamed from: c */
    public static final A20 f16c;

    /* renamed from: d */
    public static final A20 f17d;

    /* renamed from: e */
    public static final A20 f18e;

    /* renamed from: f */
    public static final A20 f19f;

    /* renamed from: g */
    public static final A20 f20g;

    /* renamed from: h */
    public static final A20 f21h;

    /* renamed from: i */
    public static final /* synthetic */ A20[] f22i;

    static {
        A20 a20 = new A20("MODULE_CREATE", 0);
        f14a = a20;
        A20 a202 = new A20("MODULE_DESTROY", 1);
        f15b = a202;
        A20 a203 = new A20("ACTIVITY_ENTERS_FOREGROUND", 2);
        f16c = a203;
        A20 a204 = new A20("ACTIVITY_ENTERS_BACKGROUND", 3);
        f17d = a204;
        A20 a205 = new A20("ACTIVITY_DESTROYS", 4);
        f18e = a205;
        A20 a206 = new A20("ON_NEW_INTENT", 5);
        f19f = a206;
        A20 a207 = new A20("ON_ACTIVITY_RESULT", 6);
        f20g = a207;
        A20 a208 = new A20("ON_USER_LEAVES_ACTIVITY", 7);
        f21h = a208;
        A20[] a20Arr = {a20, a202, a203, a204, a205, a206, a207, a208};
        f22i = a20Arr;
        LV1.m4405s(a20Arr);
    }

    public static A20 valueOf(String str) {
        return (A20) Enum.valueOf(A20.class, str);
    }

    public static A20[] values() {
        return (A20[]) f22i.clone();
    }
}
