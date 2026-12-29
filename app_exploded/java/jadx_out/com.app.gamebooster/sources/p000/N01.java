package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class N01 {

    /* renamed from: a */
    public static final Z81 f9824a;

    /* renamed from: b */
    public static final N01 f9825b;

    /* renamed from: c */
    public static final N01 f9826c;

    /* renamed from: d */
    public static final N01 f9827d;

    /* renamed from: e */
    public static final N01 f9828e;

    /* renamed from: f */
    public static final /* synthetic */ N01[] f9829f;

    static {
        N01 n01 = new N01("FINAL", 0);
        f9825b = n01;
        N01 n012 = new N01("SEALED", 1);
        f9826c = n012;
        N01 n013 = new N01("OPEN", 2);
        f9827d = n013;
        N01 n014 = new N01("ABSTRACT", 3);
        f9828e = n014;
        N01[] n01Arr = {n01, n012, n013, n014};
        f9829f = n01Arr;
        LV1.m4405s(n01Arr);
        f9824a = new Z81(28);
    }

    public static N01 valueOf(String str) {
        return (N01) Enum.valueOf(N01.class, str);
    }

    public static N01[] values() {
        return (N01[]) f9829f.clone();
    }
}
