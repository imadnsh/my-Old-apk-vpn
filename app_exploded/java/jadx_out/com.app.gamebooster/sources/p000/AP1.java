package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AP1 {

    /* renamed from: a */
    public static final AP1 f212a;

    /* renamed from: b */
    public static final AP1 f213b;

    /* renamed from: c */
    public static final AP1 f214c;

    /* renamed from: d */
    public static final /* synthetic */ AP1[] f215d;

    static {
        AP1 ap1 = new AP1("Left", 0);
        f212a = ap1;
        AP1 ap12 = new AP1("Middle", 1);
        f213b = ap12;
        AP1 ap13 = new AP1("Right", 2);
        f214c = ap13;
        AP1[] ap1Arr = {ap1, ap12, ap13};
        f215d = ap1Arr;
        LV1.m4405s(ap1Arr);
    }

    public static AP1 valueOf(String str) {
        return (AP1) Enum.valueOf(AP1.class, str);
    }

    public static AP1[] values() {
        return (AP1[]) f215d.clone();
    }
}
