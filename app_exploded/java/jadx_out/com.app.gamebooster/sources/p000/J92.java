package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class J92 {

    /* renamed from: a */
    public static final C10900f91 f6862a;

    /* renamed from: b */
    public static final J92 f6863b;

    /* renamed from: c */
    public static final J92 f6864c;

    /* renamed from: d */
    public static final J92 f6865d;

    /* renamed from: e */
    public static final J92 f6866e;

    /* renamed from: f */
    public static final J92 f6867f;

    /* renamed from: g */
    public static final /* synthetic */ J92[] f6868g;

    static {
        J92 j92 = new J92("NONE", 0);
        f6863b = j92;
        J92 j922 = new J92("UPPERCASE", 1);
        f6864c = j922;
        J92 j923 = new J92("LOWERCASE", 2);
        f6865d = j923;
        J92 j924 = new J92("CAPITALIZE", 3);
        f6866e = j924;
        J92 j925 = new J92("UNSET", 4);
        f6867f = j925;
        J92[] j92Arr = {j92, j922, j923, j924, j925};
        f6868g = j92Arr;
        LV1.m4405s(j92Arr);
        f6862a = new C10900f91();
    }

    public static J92 valueOf(String str) {
        return (J92) Enum.valueOf(J92.class, str);
    }

    public static J92[] values() {
        return (J92[]) f6868g.clone();
    }
}
