package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class ZG1 {

    /* renamed from: a */
    public static final YG1 f19129a;

    /* renamed from: b */
    public static final XG1 f19130b;

    /* renamed from: c */
    public static final /* synthetic */ ZG1[] f19131c;

    static {
        YG1 yg1 = new YG1();
        f19129a = yg1;
        XG1 xg1 = new XG1();
        f19130b = xg1;
        ZG1[] zg1Arr = {yg1, xg1};
        f19131c = zg1Arr;
        LV1.m4405s(zg1Arr);
    }

    public static ZG1 valueOf(String str) {
        return (ZG1) Enum.valueOf(ZG1.class, str);
    }

    public static ZG1[] values() {
        return (ZG1[]) f19131c.clone();
    }

    /* renamed from: a */
    public abstract String mo8177a(String str);
}
