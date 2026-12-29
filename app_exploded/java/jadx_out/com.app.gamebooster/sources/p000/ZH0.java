package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class ZH0 {

    /* renamed from: a */
    public static final ZH0 f19132a;

    /* renamed from: b */
    public static final ZH0 f19133b;

    /* renamed from: c */
    public static final ZH0 f19134c;

    /* renamed from: d */
    public static final /* synthetic */ ZH0[] f19135d;

    static {
        ZH0 zh0 = new ZH0("WARNING", 0);
        f19132a = zh0;
        ZH0 zh02 = new ZH0("ERROR", 1);
        f19133b = zh02;
        ZH0 zh03 = new ZH0("HIDDEN", 2);
        f19134c = zh03;
        ZH0[] zh0Arr = {zh0, zh02, zh03};
        f19135d = zh0Arr;
        LV1.m4405s(zh0Arr);
    }

    public static ZH0 valueOf(String str) {
        return (ZH0) Enum.valueOf(ZH0.class, str);
    }

    public static ZH0[] values() {
        return (ZH0[]) f19135d.clone();
    }
}
