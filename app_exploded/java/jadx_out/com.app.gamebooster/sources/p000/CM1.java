package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CM1 {

    /* renamed from: a */
    public static final CM1 f1818a;

    /* renamed from: b */
    public static final CM1 f1819b;

    /* renamed from: c */
    public static final CM1 f1820c;

    /* renamed from: d */
    public static final CM1 f1821d;

    /* renamed from: e */
    public static final /* synthetic */ CM1[] f1822e;

    static {
        CM1 cm1 = new CM1("ORIENTATION", 0);
        f1818a = cm1;
        CM1 cm12 = new CM1("STYLE", 1);
        f1819b = cm12;
        CM1 cm13 = new CM1("HIDDEN", 2);
        f1820c = cm13;
        CM1 cm14 = new CM1("ANIMATED", 3);
        CM1 cm15 = new CM1("NAVIGATION_BAR_HIDDEN", 4);
        f1821d = cm15;
        CM1[] cm1Arr = {cm1, cm12, cm13, cm14, cm15};
        f1822e = cm1Arr;
        LV1.m4405s(cm1Arr);
    }

    public static CM1 valueOf(String str) {
        return (CM1) Enum.valueOf(CM1.class, str);
    }

    public static CM1[] values() {
        return (CM1[]) f1822e.clone();
    }
}
