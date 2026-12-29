package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SK1 {

    /* renamed from: a */
    public static final SK1 f13817a;

    /* renamed from: b */
    public static final SK1 f13818b;

    /* renamed from: c */
    public static final /* synthetic */ SK1[] f13819c;

    static {
        SK1 sk1 = new SK1("PADDING", 0);
        f13817a = sk1;
        SK1 sk12 = new SK1("MARGIN", 1);
        f13818b = sk12;
        SK1[] sk1Arr = {sk1, sk12};
        f13819c = sk1Arr;
        LV1.m4405s(sk1Arr);
    }

    public static SK1 valueOf(String str) {
        return (SK1) Enum.valueOf(SK1.class, str);
    }

    public static SK1[] values() {
        return (SK1[]) f13819c.clone();
    }
}
