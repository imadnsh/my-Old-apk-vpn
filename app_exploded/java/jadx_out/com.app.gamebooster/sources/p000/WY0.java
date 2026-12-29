package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class WY0 {

    /* renamed from: b */
    public static final /* synthetic */ WY0[] f17010b;

    /* renamed from: c */
    public static final /* synthetic */ C13486v10 f17011c;

    /* renamed from: a */
    public final C8343w2 f17012a;

    static {
        WY0[] wy0Arr = {new WY0("DECLARATION", 0, 0), new WY0("FAKE_OVERRIDE", 1, 1), new WY0("DELEGATION", 2, 2), new WY0("SYNTHESIZED", 3, 3)};
        f17010b = wy0Arr;
        f17011c = LV1.m4405s(wy0Arr);
    }

    public WY0(String str, int i, int i2) {
        R80 r80 = T80.f14480p;
        AbstractC10379bz0.m10864p(r80, "MEMBER_KIND");
        this.f17012a = new C8343w2(r80, i2);
    }

    public static WY0 valueOf(String str) {
        return (WY0) Enum.valueOf(WY0.class, str);
    }

    public static WY0[] values() {
        return (WY0[]) f17010b.clone();
    }
}
