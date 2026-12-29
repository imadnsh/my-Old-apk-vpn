package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class BM1 {

    /* renamed from: a */
    public static final BM1 f1005a;

    /* renamed from: b */
    public static final BM1 f1006b;

    /* renamed from: c */
    public static final BM1 f1007c;

    /* renamed from: d */
    public static final BM1 f1008d;

    /* renamed from: e */
    public static final /* synthetic */ BM1[] f1009e;

    static {
        BM1 bm1 = new BM1("PUSH", 0);
        f1005a = bm1;
        BM1 bm12 = new BM1("MODAL", 1);
        f1006b = bm12;
        BM1 bm13 = new BM1("TRANSPARENT_MODAL", 2);
        f1007c = bm13;
        BM1 bm14 = new BM1("FORM_SHEET", 3);
        f1008d = bm14;
        BM1[] bm1Arr = {bm1, bm12, bm13, bm14};
        f1009e = bm1Arr;
        LV1.m4405s(bm1Arr);
    }

    public static BM1 valueOf(String str) {
        return (BM1) Enum.valueOf(BM1.class, str);
    }

    public static BM1[] values() {
        return (BM1[]) f1009e.clone();
    }
}
