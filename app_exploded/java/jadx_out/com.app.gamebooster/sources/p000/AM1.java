package p000;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class AM1 {

    /* renamed from: a */
    public static final AM1 f193a;

    /* renamed from: b */
    public static final AM1 f194b;

    /* renamed from: c */
    public static final AM1 f195c;

    /* renamed from: d */
    public static final AM1 f196d;

    /* renamed from: e */
    public static final AM1 f197e;

    /* renamed from: f */
    public static final AM1 f198f;

    /* renamed from: g */
    public static final AM1 f199g;

    /* renamed from: h */
    public static final AM1 f200h;

    /* renamed from: i */
    public static final AM1 f201i;

    /* renamed from: j */
    public static final /* synthetic */ AM1[] f202j;

    static {
        AM1 am1 = new AM1("DEFAULT", 0);
        f193a = am1;
        AM1 am12 = new AM1("NONE", 1);
        f194b = am12;
        AM1 am13 = new AM1("FADE", 2);
        f195c = am13;
        AM1 am14 = new AM1("SLIDE_FROM_BOTTOM", 3);
        f196d = am14;
        AM1 am15 = new AM1("SLIDE_FROM_RIGHT", 4);
        f197e = am15;
        AM1 am16 = new AM1("SLIDE_FROM_LEFT", 5);
        f198f = am16;
        AM1 am17 = new AM1("FADE_FROM_BOTTOM", 6);
        f199g = am17;
        AM1 am18 = new AM1("IOS_FROM_RIGHT", 7);
        f200h = am18;
        AM1 am19 = new AM1("IOS_FROM_LEFT", 8);
        f201i = am19;
        AM1[] am1Arr = {am1, am12, am13, am14, am15, am16, am17, am18, am19};
        f202j = am1Arr;
        LV1.m4405s(am1Arr);
    }

    public static AM1 valueOf(String str) {
        return (AM1) Enum.valueOf(AM1.class, str);
    }

    public static AM1[] values() {
        return (AM1[]) f202j.clone();
    }
}
