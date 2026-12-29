package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class Rl2 {

    /* renamed from: c */
    public static final Rl2 f13333c;

    /* renamed from: d */
    public static final Rl2 f13334d;

    /* renamed from: e */
    public static final Rl2 f13335e;

    /* renamed from: f */
    public static final /* synthetic */ Rl2[] f13336f;

    /* renamed from: a */
    public final String f13337a;

    /* renamed from: b */
    public final boolean f13338b;

    static {
        Rl2 rl2 = new Rl2("INVARIANT", 0, "", true);
        f13333c = rl2;
        Rl2 rl22 = new Rl2("IN_VARIANCE", 1, "in", false);
        f13334d = rl22;
        Rl2 rl23 = new Rl2("OUT_VARIANCE", 2, "out", true);
        f13335e = rl23;
        Rl2[] rl2Arr = {rl2, rl22, rl23};
        f13336f = rl2Arr;
        LV1.m4405s(rl2Arr);
    }

    public Rl2(String str, int i, String str2, boolean z) {
        this.f13337a = str2;
        this.f13338b = z;
    }

    public static Rl2 valueOf(String str) {
        return (Rl2) Enum.valueOf(Rl2.class, str);
    }

    public static Rl2[] values() {
        return (Rl2[]) f13336f.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f13337a;
    }
}
