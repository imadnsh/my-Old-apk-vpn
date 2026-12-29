package p000;

/* renamed from: Wi */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1506Wi {

    /* renamed from: a */
    public final /* synthetic */ int f17138a;

    /* renamed from: b */
    public int f17139b;

    public /* synthetic */ AbstractC1506Wi() {
        this.f17138a = 1;
    }

    /* renamed from: h */
    public static String m7983h(int i) {
        return "" + ((char) ((i >> 24) & 255)) + ((char) ((i >> 16) & 255)) + ((char) ((i >> 8) & 255)) + ((char) (i & 255));
    }

    /* renamed from: s */
    public static int m7984s(int i) {
        return (i >> 24) & 255;
    }

    /* renamed from: e */
    public void m7985e(int i) {
        this.f17139b = i | this.f17139b;
    }

    /* renamed from: f */
    public abstract void mo7986f(C10479ce0 c10479ce0);

    /* renamed from: g */
    public abstract void mo7987g(C10479ce0 c10479ce0);

    /* renamed from: i */
    public boolean m7988i(int i) {
        return (this.f17139b & i) == i;
    }

    /* renamed from: j */
    public abstract int mo4570j();

    /* renamed from: k */
    public abstract int mo4571k();

    /* renamed from: l */
    public abstract int mo4572l();

    /* renamed from: m */
    public abstract int mo4573m();

    /* renamed from: n */
    public abstract int mo4574n();

    /* renamed from: o */
    public abstract void mo7989o(C10479ce0 c10479ce0);

    /* renamed from: p */
    public abstract void mo7990p(C10479ce0 c10479ce0);

    /* renamed from: q */
    public abstract void mo7991q(C10479ce0 c10479ce0);

    /* renamed from: r */
    public abstract C13535vJ1 mo7992r(C10479ce0 c10479ce0);

    public String toString() {
        switch (this.f17138a) {
            case 0:
                return m7983h(this.f17139b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ AbstractC1506Wi(int i, int i2) {
        this.f17138a = i2;
        this.f17139b = i;
    }
}
