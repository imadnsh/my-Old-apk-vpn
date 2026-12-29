package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class Wg2 {

    /* renamed from: b */
    public static final Wg2 f17115b;

    /* renamed from: c */
    public static final Wg2 f17116c;

    /* renamed from: d */
    public static final Wg2 f17117d;

    /* renamed from: e */
    public static final /* synthetic */ Wg2[] f17118e;

    /* renamed from: a */
    public final String f17119a;

    static {
        Wg2 wg2 = new Wg2("IN", 0, "in");
        f17115b = wg2;
        Wg2 wg22 = new Wg2("OUT", 1, "out");
        f17116c = wg22;
        Wg2 wg23 = new Wg2("INV", 2, "");
        f17117d = wg23;
        Wg2[] wg2Arr = {wg2, wg22, wg23};
        f17118e = wg2Arr;
        LV1.m4405s(wg2Arr);
    }

    public Wg2(String str, int i, String str2) {
        this.f17119a = str2;
    }

    public static Wg2 valueOf(String str) {
        return (Wg2) Enum.valueOf(Wg2.class, str);
    }

    public static Wg2[] values() {
        return (Wg2[]) f17118e.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f17119a;
    }
}
