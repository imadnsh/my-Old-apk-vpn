package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class Hc2 {

    /* renamed from: a */
    public static final Hc2 f5878a;

    /* renamed from: b */
    public static final Hc2 f5879b;

    /* renamed from: c */
    public static final /* synthetic */ Hc2[] f5880c;

    static {
        Hc2 hc2 = new Hc2("SELF", 0);
        f5878a = hc2;
        Hc2 hc22 = new Hc2("CHILD", 1);
        f5879b = hc22;
        Hc2[] hc2Arr = {hc2, hc22};
        f5880c = hc2Arr;
        LV1.m4405s(hc2Arr);
    }

    public static Hc2 valueOf(String str) {
        return (Hc2) Enum.valueOf(Hc2.class, str);
    }

    public static Hc2[] values() {
        return (Hc2[]) f5880c.clone();
    }
}
