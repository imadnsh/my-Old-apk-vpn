package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class HG0 {

    /* renamed from: b */
    public static final HG0 f5592b;

    /* renamed from: c */
    public static final HG0 f5593c;

    /* renamed from: d */
    public static final HG0 f5594d;

    /* renamed from: e */
    public static final HG0 f5595e;

    /* renamed from: f */
    public static final /* synthetic */ HG0[] f5596f;

    /* renamed from: a */
    public final String f5597a;

    static {
        HG0 hg0 = new HG0("Move", 0, "topKeyboardMove");
        f5592b = hg0;
        HG0 hg02 = new HG0("Start", 1, "topKeyboardMoveStart");
        f5593c = hg02;
        HG0 hg03 = new HG0("End", 2, "topKeyboardMoveEnd");
        f5594d = hg03;
        HG0 hg04 = new HG0("Interactive", 3, "topKeyboardMoveInteractive");
        f5595e = hg04;
        HG0[] hg0Arr = {hg0, hg02, hg03, hg04};
        f5596f = hg0Arr;
        LV1.m4405s(hg0Arr);
    }

    public HG0(String str, int i, String str2) {
        this.f5597a = str2;
    }

    public static HG0 valueOf(String str) {
        return (HG0) Enum.valueOf(HG0.class, str);
    }

    public static HG0[] values() {
        return (HG0[]) f5596f.clone();
    }
}
