package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class I92 {

    /* renamed from: a */
    public static final /* synthetic */ I92[] f6218a;

    static {
        I92[] i92Arr = {new I92("Shown", 0), new I92("Hidden", 1)};
        f6218a = i92Arr;
        LV1.m4405s(i92Arr);
    }

    public static I92 valueOf(String str) {
        return (I92) Enum.valueOf(I92.class, str);
    }

    public static I92[] values() {
        return (I92[]) f6218a.clone();
    }
}
