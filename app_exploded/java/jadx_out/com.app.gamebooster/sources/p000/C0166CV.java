package p000;

/* renamed from: CV */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C0166CV {

    /* renamed from: b */
    public static final C0166CV f1941b = new C0166CV(2);

    /* renamed from: c */
    public static final C0166CV f1942c = new C0166CV(0);

    /* renamed from: d */
    public static final C0166CV f1943d;

    /* renamed from: e */
    public static final C0166CV f1944e;

    /* renamed from: f */
    public static final C0166CV f1945f;

    /* renamed from: g */
    public static final C14075yg1 f1946g;

    /* renamed from: h */
    public static final boolean f1947h;

    /* renamed from: a */
    public final /* synthetic */ int f1948a;

    static {
        C0166CV c0166cv = new C0166CV(1);
        f1943d = c0166cv;
        f1944e = new C0166CV(3);
        f1945f = c0166cv;
        f1946g = C14075yg1.m36169a(c0166cv, "com.bumptech.glide.load.resource.bitmap.Downsampler.DownsampleStrategy");
        f1947h = true;
    }

    public /* synthetic */ C0166CV(int i) {
        this.f1948a = i;
    }

    /* renamed from: a */
    public final int m1212a(int i, int i2, int i3, int i4) {
        switch (this.f1948a) {
            case 0:
                if (m1213b(i, i2, i3, i4) != 1.0f) {
                    break;
                }
                break;
            case 2:
                if (f1947h) {
                }
                break;
        }
        return 2;
    }

    /* renamed from: b */
    public final float m1213b(int i, int i2, int i3, int i4) {
        switch (this.f1948a) {
            case 0:
                return Math.min(1.0f, f1941b.m1213b(i, i2, i3, i4));
            case 1:
                return Math.max(i3 / i, i4 / i2);
            case 2:
                if (f1947h) {
                    return Math.min(i3 / i, i4 / i2);
                }
                if (Math.max(i2 / i4, i / i3) == 0) {
                    return 1.0f;
                }
                return 1.0f / Integer.highestOneBit(r2);
            default:
                return 1.0f;
        }
    }
}
