package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IH1 {

    /* renamed from: a */
    public static final IH1 f6270a;

    /* renamed from: b */
    public static final IH1 f6271b;

    /* renamed from: c */
    public static final /* synthetic */ IH1[] f6272c;

    static {
        IH1 ih1 = new IH1("Ltr", 0);
        f6270a = ih1;
        IH1 ih12 = new IH1("Rtl", 1);
        f6271b = ih12;
        IH1[] ih1Arr = {ih1, ih12};
        f6272c = ih1Arr;
        LV1.m4405s(ih1Arr);
    }

    public static IH1 valueOf(String str) {
        return (IH1) Enum.valueOf(IH1.class, str);
    }

    public static IH1[] values() {
        return (IH1[]) f6272c.clone();
    }
}
