package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Gc2 {

    /* renamed from: b */
    public static final C13750wg1 f5136b;

    /* renamed from: c */
    public static final Gc2 f5137c;

    /* renamed from: d */
    public static final Gc2 f5138d;

    /* renamed from: e */
    public static final Gc2 f5139e;

    /* renamed from: f */
    public static final Gc2 f5140f;

    /* renamed from: g */
    public static final /* synthetic */ Gc2[] f5141g;

    /* renamed from: a */
    public final String f5142a;

    static {
        Gc2 gc2 = new Gc2("START", 0, "topTouchStart");
        f5137c = gc2;
        Gc2 gc22 = new Gc2("END", 1, "topTouchEnd");
        f5138d = gc22;
        Gc2 gc23 = new Gc2("MOVE", 2, "topTouchMove");
        f5139e = gc23;
        Gc2 gc24 = new Gc2("CANCEL", 3, "topTouchCancel");
        f5140f = gc24;
        Gc2[] gc2Arr = {gc2, gc22, gc23, gc24};
        f5141g = gc2Arr;
        LV1.m4405s(gc2Arr);
        f5136b = new C13750wg1();
    }

    public Gc2(String str, int i, String str2) {
        this.f5142a = str2;
    }

    public static Gc2 valueOf(String str) {
        return (Gc2) Enum.valueOf(Gc2.class, str);
    }

    public static Gc2[] values() {
        return (Gc2[]) f5141g.clone();
    }
}
