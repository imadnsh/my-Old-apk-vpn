package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C70 {

    /* renamed from: a */
    public static final C70 f1604a;

    /* renamed from: b */
    public static final C70 f1605b;

    /* renamed from: c */
    public static final /* synthetic */ C70[] f1606c;

    static {
        C70 c70 = new C70("TOP_DOWN", 0);
        f1604a = c70;
        C70 c702 = new C70("BOTTOM_UP", 1);
        f1605b = c702;
        C70[] c70Arr = {c70, c702};
        f1606c = c70Arr;
        LV1.m4405s(c70Arr);
    }

    public static C70 valueOf(String str) {
        return (C70) Enum.valueOf(C70.class, str);
    }

    public static C70[] values() {
        return (C70[]) f1606c.clone();
    }
}
