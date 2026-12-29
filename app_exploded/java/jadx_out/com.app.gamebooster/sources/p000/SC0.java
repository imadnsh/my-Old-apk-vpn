package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class SC0 {

    /* renamed from: a */
    public static final SC0 f13736a;

    /* renamed from: b */
    public static final SC0 f13737b;

    /* renamed from: c */
    public static final SC0 f13738c;

    /* renamed from: d */
    public static final SC0 f13739d;

    /* renamed from: e */
    public static final SC0 f13740e;

    /* renamed from: f */
    public static final /* synthetic */ SC0[] f13741f;

    static {
        SC0 sc0 = new SC0("HIDDEN", 0);
        f13736a = sc0;
        SC0 sc02 = new SC0("VISIBLE", 1);
        f13737b = sc02;
        SC0 sc03 = new SC0("DEPRECATED_LIST_METHODS", 2);
        f13738c = sc03;
        SC0 sc04 = new SC0("NOT_CONSIDERED", 3);
        f13739d = sc04;
        SC0 sc05 = new SC0("DROP", 4);
        f13740e = sc05;
        SC0[] sc0Arr = {sc0, sc02, sc03, sc04, sc05};
        f13741f = sc0Arr;
        LV1.m4405s(sc0Arr);
    }

    public static SC0 valueOf(String str) {
        return (SC0) Enum.valueOf(SC0.class, str);
    }

    public static SC0[] values() {
        return (SC0[]) f13741f.clone();
    }
}
