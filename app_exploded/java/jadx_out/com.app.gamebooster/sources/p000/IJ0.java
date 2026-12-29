package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class IJ0 {

    /* renamed from: a */
    public static final IJ0 f6297a;

    /* renamed from: b */
    public static final /* synthetic */ IJ0[] f6298b;

    static {
        IJ0 ij0 = new IJ0("Horizontal", 0);
        f6297a = ij0;
        IJ0[] ij0Arr = {ij0, new IJ0("Vertical", 1)};
        f6298b = ij0Arr;
        LV1.m4405s(ij0Arr);
    }

    public static IJ0 valueOf(String str) {
        return (IJ0) Enum.valueOf(IJ0.class, str);
    }

    public static IJ0[] values() {
        return (IJ0[]) f6298b.clone();
    }
}
