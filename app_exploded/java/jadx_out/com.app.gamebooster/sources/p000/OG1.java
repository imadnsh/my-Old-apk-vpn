package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class OG1 {

    /* renamed from: a */
    public static final OG1 f10782a;

    /* renamed from: b */
    public static final OG1 f10783b;

    /* renamed from: c */
    public static final OG1 f10784c;

    /* renamed from: d */
    public static final /* synthetic */ OG1[] f10785d;

    static {
        OG1 og1 = new OG1("AUTOMATIC", 0);
        f10782a = og1;
        OG1 og12 = new OG1("HARDWARE", 1);
        f10783b = og12;
        OG1 og13 = new OG1("SOFTWARE", 2);
        f10784c = og13;
        f10785d = new OG1[]{og1, og12, og13};
    }

    public static OG1 valueOf(String str) {
        return (OG1) Enum.valueOf(OG1.class, str);
    }

    public static OG1[] values() {
        return (OG1[]) f10785d.clone();
    }
}
