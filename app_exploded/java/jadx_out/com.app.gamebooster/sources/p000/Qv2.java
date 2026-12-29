package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class Qv2 {

    /* renamed from: c */
    public static final Qv2 f12784c;

    /* renamed from: d */
    public static final Qv2 f12785d;

    /* renamed from: e */
    public static final Qv2 f12786e;

    /* renamed from: f */
    public static final Qv2 f12787f;

    /* renamed from: g */
    public static final /* synthetic */ Qv2[] f12788g;

    /* renamed from: h */
    public static final /* synthetic */ C13486v10 f12789h;

    /* renamed from: a */
    public final char f12790a;

    /* renamed from: b */
    public final char f12791b;

    static {
        Qv2 qv2 = new Qv2("OBJ", 0, '{', '}');
        f12784c = qv2;
        Qv2 qv22 = new Qv2("LIST", 1, '[', ']');
        f12785d = qv22;
        Qv2 qv23 = new Qv2("MAP", 2, '{', '}');
        f12786e = qv23;
        Qv2 qv24 = new Qv2("POLY_OBJ", 3, '[', ']');
        f12787f = qv24;
        Qv2[] qv2Arr = {qv2, qv22, qv23, qv24};
        f12788g = qv2Arr;
        f12789h = LV1.m4405s(qv2Arr);
    }

    public Qv2(String str, int i, char c, char c2) {
        this.f12790a = c;
        this.f12791b = c2;
    }

    public static Qv2 valueOf(String str) {
        return (Qv2) Enum.valueOf(Qv2.class, str);
    }

    public static Qv2[] values() {
        return (Qv2[]) f12788g.clone();
    }
}
