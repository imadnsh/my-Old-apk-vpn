package p000;

import com.unity3d.services.UnityAdsConstants;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class CS1 {

    /* renamed from: a */
    public Uv2 f1900a = new UJ1();

    /* renamed from: b */
    public Uv2 f1901b = new UJ1();

    /* renamed from: c */
    public Uv2 f1902c = new UJ1();

    /* renamed from: d */
    public Uv2 f1903d = new UJ1();

    /* renamed from: e */
    public InterfaceC0149CG f1904e = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: f */
    public InterfaceC0149CG f1905f = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: g */
    public InterfaceC0149CG f1906g = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: h */
    public InterfaceC0149CG f1907h = new C8340w(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);

    /* renamed from: i */
    public C6505eZ f1908i;

    /* renamed from: j */
    public C6505eZ f1909j;

    /* renamed from: k */
    public C6505eZ f1910k;

    /* renamed from: l */
    public C6505eZ f1911l;

    public CS1() {
        int i = 0;
        this.f1908i = new C6505eZ(i);
        this.f1909j = new C6505eZ(i);
        this.f1910k = new C6505eZ(i);
        this.f1911l = new C6505eZ(i);
    }

    /* renamed from: b */
    public static void m1189b(Uv2 uv2) {
        if (uv2 instanceof UJ1) {
            ((UJ1) uv2).getClass();
        } else if (uv2 instanceof C1410VI) {
            ((C1410VI) uv2).getClass();
        }
    }

    /* renamed from: a */
    public final DS1 m1190a() {
        DS1 ds1 = new DS1();
        ds1.f2678a = this.f1900a;
        ds1.f2679b = this.f1901b;
        ds1.f2680c = this.f1902c;
        ds1.f2681d = this.f1903d;
        ds1.f2682e = this.f1904e;
        ds1.f2683f = this.f1905f;
        ds1.f2684g = this.f1906g;
        ds1.f2685h = this.f1907h;
        ds1.f2686i = this.f1908i;
        ds1.f2687j = this.f1909j;
        ds1.f2688k = this.f1910k;
        ds1.f2689l = this.f1911l;
        return ds1;
    }
}
